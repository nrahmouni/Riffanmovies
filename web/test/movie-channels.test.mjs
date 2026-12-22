import test from 'node:test';
import assert from 'node:assert/strict';
import {fetchOriginal,loadCatalog} from '../catalog.mjs';
import {makeServer} from '../server.mjs';

// Synthetic V3 fixtures. No external service, session or media is used.
const url='https://catalog.example/api/channel/get_list';
const options={mode:'movie-v3',maxPages:2,headersJson:JSON.stringify({'X-Example':'private-test-value'})};
const channels=[{id:1,channel_name:'Películas'},{id:2,channel_name:'Series'},{id:2,channel_name:'Series'},{id:'invalid',channel_name:'Bad'}];
const metadata={id:0,videoId:123,vod_name:'Película de prueba',vod_pic:'https://art.example/1.jpg',
  vod_tag:'Drama',vod_url:'https://media.example/private-test-value',token:'private-test-value'};
const series={id:124,vod_name:'Serie de prueba',vod_total:'12',series_info:[{vod_id:124,series:'Temporada 1',default:true}],
  vod_collection:[{vod_id:124,title:'Inicio',episodeNum:1,vod_url:'https://media.example/private-test-value'},
    {vod_id:124,title:'Anuncio',is_ad:1},{vod_id:124,title:'Final',episodeNum:2}]};
const response=result=>Response.json({code:10000,result});
const modules=block=>[{module_name:'Prueba',block_list:[block]}];
const paths={catalogPath:'/tmp/no-such-v3-catalog.json',mediaRoot:'/tmp/no-such-v3-media',base:'/riffanmovies/'};

test('V3 metadata flows through the web catalog and search with no session, ad or playback fields',async t=>{
  const calls=[];
  const fetcher=async(target,opts)=>{
    assert.equal(opts.method,'POST');
    assert.equal(opts.headers.get('x-example'),'private-test-value');
    assert.equal(opts.headers.get('content-type'),'application/x-www-form-urlencoded');
    assert.equal(opts.redirect,'error');
    assert.equal(target.origin,'https://catalog.example');
    const form=Object.fromEntries(new URLSearchParams(opts.body));
    calls.push(form);
    if(target.href===url)return response(channels);
    assert.equal(target.pathname,'/api/channel/get_info');
    if(form.channel_id==='1')return response(modules({vod_info:metadata,banner_pic:'https://art.example/bg.jpg',
      jump_url:'https://not-allowed.example',vod_list:[{...metadata,vod_blurb:'Texto adicional'},null]}));
    return response(form.pn==='1'?modules({vod_list:[series]}):[]);
  };
  const server=makeServer({...paths,providerConfig:{},originalUrl:url,originalOptions:{...options,fetcher,body:'list_only=yes'}});
  await new Promise(resolve=>server.listen(0,'127.0.0.1',resolve));
  t.after(()=>new Promise(resolve=>server.close(resolve)));
  const base='http://127.0.0.1:'+server.address().port+paths.base;
  const get=async path=>(await fetch(base+'api/'+path)).json();
  const [data,again]=await Promise.all([get('catalog'),get('catalog')]);
  assert.deepEqual(data.counts,{movies:1,series:1});
  assert.equal(again.upstream.updatedAt,data.upstream.updatedAt);
  assert.equal(data.source,'original-url');
  assert.equal(data.upstream.state,'fresh');
  assert.deepEqual(data.warnings,[]);
  assert.doesNotMatch(JSON.stringify(data),/private-test-value|Anuncio|not-allowed|list_only/);
  const [film,show]=data.items;
  assert.equal(film.id,'123');
  assert.equal(film.description,'Texto adicional');
  assert.equal(film.poster,metadata.vod_pic);
  assert.equal(film.backdrop,'https://art.example/bg.jpg');
  assert.deepEqual(film.sources,[]);
  assert.equal(show.seasonLinks[0].title,'Temporada 1');
  assert.deepEqual(show.episodes.map(e=>e.number),[1,2]);
  assert.deepEqual(show.episodes[0].sources,[]);
  assert.equal((await get('search?q=pelicula')).items[0].title,film.title);
  assert.deepEqual(calls,[{list_only:'yes'},...['1','2'].flatMap(channel_id=>['1','2'].map(pn=>({channel_id,psize:'100',pn})))]);
});

test('V3 ignores duplicate pages but keeps additional cards from another channel',async()=>{
  let calls=0;
  const entries=await fetchOriginal({url,...options,maxPages:10,fetcher:async(target,opts)=>{
    calls++;
    if(target.href===url)return response(channels);
    const form=new URLSearchParams(opts.body);
    const row=form.get('channel_id')==='1'?metadata:{id:123,vod_name:metadata.vod_name,vod_blurb:'Otro campo'};
    return response(modules({vod_list:form.get('pn')==='1'?[row]:[row,series]}));
  }});
  assert.equal(calls,7);
  assert.equal(entries.length,2);
  assert.equal(entries[0].vod_blurb,'Otro campo');
});

test('V3 blocks invalid URLs before dispatch and refuses an unknown envelope',async()=>{
  let count=0;
  const fetcher=async()=>{count++;return Response.json({data:[]});};
  for(const bad of ['http://catalog.example','https://127.0.0.1','https://user@catalog.example',
    'https://[::1]','https://catalog.example:444','https://service.local']){
    await assert.rejects(fetchOriginal({url:bad+'/api/channel/get_list',...options,fetcher}));
  }
  await assert.rejects(fetchOriginal({url:url+'?redirect=1',...options,fetcher}));
  assert.equal(count,0);
  await assert.rejects(fetchOriginal({url,...options,fetcher}),/CHANNEL_FORMAT/);
});

test('V3 keeps only a complete refresh and drops it when a later channel denies access',async()=>{
  const snapshot={};
  let code=200;
  const read=()=>loadCatalog({...paths,snapshot,originalUrl:url,originalOptions:{...options,maxPages:1,fetcher:async(target,opts)=>{
    if(target.href===url)return response(channels);
    if(new URLSearchParams(opts.body).get('channel_id')==='1')return response(modules({vod_info:metadata}));
    if(code===429)return new Response('',{status:429});
    if(code===403)return Response.json({code:'403'});
    return response(modules({vod_list:[series]}));
  }}});
  assert.equal((await read()).items.length,2);
  code=429;
  const stale=await read();
  assert.equal(stale.upstream.stale,true);
  assert.equal(stale.items.length,2);
  code=403;
  const denied=await read();
  assert.equal(denied.upstream.state,'unauthorized');
  assert.equal(denied.items.length,0);
  assert.equal(snapshot.entries,undefined);
});

test('V3 restart restores a recent metadata snapshot only for the same configuration',async t=>{
  const fs=await import('node:fs/promises');
  const dir=await fs.mkdtemp('/tmp/riffan-cache-');
  t.after(()=>fs.rm(dir,{recursive:true,force:true}));
  const read=(fetcher,headersJson=options.headersJson)=>loadCatalog({...paths,cacheDir:dir,originalUrl:url,
    originalOptions:{...options,maxPages:1,fetcher,headersJson}});
  const ok=target=>target.href===url?response(channels):response(modules({vod_info:metadata}));
  const offline=async()=>{throw Error('offline');};
  const file=dir+'/movie-v3.json';
  assert.equal((await read(ok)).upstream.state,'fresh');
  assert.equal((await fs.stat(file)).mode&0o777,0o600);
  assert.doesNotMatch(await fs.readFile(file,'utf8'),/private-test-value|https:\/\/catalog\.example/);
  const fallback=await read(offline);
  assert.equal(fallback.upstream.stale,true);
  assert.equal(fallback.items[0].title,metadata.vod_name);
  assert.equal((await read(offline,'{}')).items.length,0);
  await read(ok);
  const expired=JSON.parse(await fs.readFile(file,'utf8'));
  expired.time-=3600001;
  await fs.writeFile(file,JSON.stringify(expired));
  assert.equal((await read(offline)).items.length,0);
  await read(ok);
  assert.equal((await read(async()=>new Response('',{status:401}))).items.length,0);
  await assert.rejects(fs.stat(file),{code:'ENOENT'});
  assert.equal((await read(offline)).items.length,0);
});

test('V3 requires the application success code even for HTTP 200 on either step',async()=>{
  for(const code of [200,0,10001,'500',false]){
    let calls=0;
    await assert.rejects(fetchOriginal({url,...options,fetcher:async()=>{
      calls++;
      return Response.json({code,result:channels});
    }}),/CHANNEL_STATUS/);
    assert.equal(calls,1);
  }
  await assert.rejects(fetchOriginal({url,...options,fetcher:async target=>target.href===url
    ?Response.json({code:'10000',result:channels})
    :Response.json({code:10002,result:modules({vod_info:metadata})})}),/CHANNEL_STATUS/);
  await assert.rejects(fetchOriginal({url,...options,fetcher:async()=>Response.json({result:channels})}),/CHANNEL_FORMAT/);
});
