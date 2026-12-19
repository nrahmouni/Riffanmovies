import test from 'node:test';
import assert from 'node:assert/strict';
import {isPublicIp,rewriteManifest} from '../media-proxy.mjs';
import {parseProviderConfig,collectProviderCards,normalizePlayback} from '../providers.mjs';
import {makeServer} from '../server.mjs';

const origin='https://catalog.example',images='https://artwork.example',media='https://video.example';
const conf={gnula:{origin,search:'/search',catalog:'/catalog',play:'/play',imageOrigins:[images],mediaOrigins:[media],proxyImages:true,proxyMedia:true}};
const sample={title:'Película de prueba',id:'test',year:'2025',mediaType:'movie',poster:images+'/poster.webp',languages:['Castellano']};
const json=data=>new Response(JSON.stringify(data));
test('Cinemax card and track contracts support pagination, alternate search parameter, raw HLS and explicit language',async()=>{
  const providers=parseProviderConfig({gnula:{...conf.gnula,catalogPages:3,searchParam:'s',pageParam:'pn'}});
  const calls=[],states=[];
  const fetcher=async url=>{
    calls.push(url);
    if(url.pathname==='/search'){assert.equal(url.searchParams.get('s'),'prueba');return json({items:[sample]});}
    if(url.searchParams.get('pn')==='2')throw Error('temporarily offline');
    return json({items:[sample,{...sample,id:url.searchParams.get('pn'),title:'Otro '+url.searchParams.get('pn')}]});
  };
  const cards=await collectProviderCards(providers,{fetcher,onStatus:s=>states.push(s)});
  assert.equal(cards.length,3);assert.equal(calls.length,3);assert.equal(states[0].state,'partial');
  assert.deepEqual(cards[0].languages,['Castellano']);
  assert.equal((await collectProviderCards(providers,{q:'prueba',fetcher})).length,1);
  const result=normalizePlayback({tracks:[{lang:'EN',kind:'hls',rawM3u8:media+'/other.m3u8'},{lang:'ES',kind:'hls',rawM3u8:media+'/movie.m3u8',quality:'1080p'}]},providers[0],'ES');
  assert.equal(result.url,media+'/movie.m3u8');assert.equal(result.quality,'1080p');
});
test('manifest routing distinguishes master variants/audio, segments, initialization and authorized AES keys',()=>{
  const m='#EXTM3U\n#EXT-X-MEDIA:TYPE=AUDIO,URI="audio"\n#EXT-X-STREAM-INF:BANDWIDTH=2000000\nvariant\n#EXT-X-MAP:URI="init.mp4"\n#EXT-X-KEY:METHOD=AES-128,URI="key"\n#EXTINF:4,\nsegment.ts\n';
  const lines=rewriteManifest(m,media+'/dir/index.m3u8',(u,k)=>k+':'+u);
  assert.match(lines,/URI="hls:https:\/\/video\.example\/dir\/audio"/);
  assert.match(lines,/hls:https:\/\/video\.example\/dir\/variant/);
  assert.match(lines,/URI="segment:https:\/\/video\.example\/dir\/init\.mp4"/);
  assert.match(lines,/URI="segment:https:\/\/video\.example\/dir\/key"/);
  assert.match(lines,/segment:https:\/\/video\.example\/dir\/segment\.ts/);
  assert.throws(()=>rewriteManifest('<html>error</html>',media,()=>''),/INVALID_HLS/);
  assert.throws(()=>rewriteManifest('#EXTM3U\n#EXT-X-KEY:METHOD=SAMPLE-AES,URI="key"',media,()=>''),/UNSUPPORTED_ENCRYPTION/);
});
test('public-IP checks reject local, reserved and mapped addresses',()=>{
  for(const ip of ['127.0.0.1','10.0.0.1','192.168.1.1','169.254.169.254','100.64.1.1','172.31.0.1','198.18.0.1','224.1.2.3','::ffff:127.0.0.1'])assert.equal(isPublicIp(ip),false,ip);
  assert.equal(isPublicIp('8.8.8.8'),true);
});
test('provider health, signed image and HLS proxy work beneath /riffanmovies/ with no arbitrary URL relay',async()=>{
  let outside=false;const fetched=[];
  const s=makeServer({providerConfig:conf,mediaRoot:'/tmp/riffanmovies-no-media',catalogPath:'/tmp/riffanmovies-no-catalog.json',
    providerFetch:async url=>url.pathname==='/catalog'?json({items:[sample]}):json({tracks:[{lang:'ES',kind:'hls',rawM3u8:media+'/index.m3u8'}]}),
    mediaProxyFetch:async (url,{kind,range})=>{
      fetched.push(url.href);
      if(kind==='image')return {status:200,headers:{'content-type':'image/webp'},body:Buffer.from('image')};
      if(kind==='hls')return {status:200,headers:{'content-type':'application/vnd.apple.mpegurl'},body:Buffer.from('#EXTM3U\n#EXTINF:4,\n'+(outside?'https://other.example/segment.ts':'video.ts')+'\n')};
      assert.equal(range,'bytes=0-3');return {status:206,headers:{'content-type':'video/mp2t','content-range':'bytes 0-3/8'},body:Buffer.from('1234')};
    }
  });
  await new Promise(resolve=>s.listen(0,'127.0.0.1',resolve));
  const root='http://127.0.0.1:'+s.address().port,base=root+'/riffanmovies/';
  try{
    const before=await (await fetch(base+'api/providers')).json();assert.equal(before.providers[0].state,'not_checked');assert.equal(before.providers[1].state,'not_configured');
    const cat=await (await fetch(base+'api/catalog')).json();assert.equal(cat.providerStatus[0].state,'ok');
    const card=cat.items[0];assert.match(card.poster,/^\/riffanmovies\/api\/img-proxy\?ticket=/);
    const image=await fetch(root+card.poster);assert.equal(image.status,200);assert.equal(image.headers.get('content-type'),'image/webp');
    const play=await (await fetch(base+'api/play?'+new URLSearchParams({id:card.id}))).json();
    assert.match(play.url,/^\/riffanmovies\/api\/hls-proxy\/stream\.m3u8\?ticket=/);
    const hls=await fetch(root+play.url),manifest=await hls.text();assert.equal(hls.status,200);
    const segment=manifest.split('\n').find(l=>l.startsWith('/riffanmovies/api/ts-proxy/'));
    const bytes=await fetch(root+segment,{headers:{Range:'bytes=0-3'}});assert.equal(bytes.status,206);assert.equal(await bytes.text(),'1234');
    const count=fetched.length;
    assert.equal((await fetch(base+'api/img-proxy?url=https://other.example/logo.png')).status,403);
    assert.equal((await fetch(root+play.url+'x')).status,403);
    assert.equal(fetched.length,count);
    outside=true;assert.equal((await fetch(root+play.url)).status,502);
  }finally{await new Promise(resolve=>s.close(resolve));}
});

test('HLS.js is served locally, including when there are no configured providers',async()=>{
  const server=makeServer({providerConfig:{},mediaRoot:'/tmp/riffanmovies-no-media',catalogPath:'/tmp/riffanmovies-no-catalog.json'});
  await new Promise(resolve=>server.listen(0,'127.0.0.1',resolve));
  const base='http://127.0.0.1:'+server.address().port+'/riffanmovies/';
  try{
    const reply=await fetch(base+'vendor/hls.min.js');assert.equal(reply.status,200);
    assert.match(reply.headers.get('content-type'),/javascript/);assert.ok((await reply.text()).length>10000);
    const status=await (await fetch(base+'api/providers')).json();
    assert.equal(status.source,'independent-providers');assert.ok(status.providers.every(p=>!p.configured));
    const cat=await (await fetch(base+'api/catalog')).json();assert.equal(cat.items.length,0);assert.ok(cat.warnings.some(w=>w.includes('No hay proveedores')));
  }finally{await new Promise(resolve=>server.close(resolve));}
});
