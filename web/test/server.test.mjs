import test from 'node:test';
import assert from 'node:assert/strict';
import {mkdtemp, mkdir, writeFile, rm, symlink} from 'node:fs/promises';
import {tmpdir} from 'node:os';
import path from 'node:path';
import {makeServer,parseRange} from '../server.mjs';
import {normalize,extractEntries} from '../catalog.mjs';

test('normalizes Android catalog entries, retaining original metadata',()=>{
 const raw={data:{hotVideos:[{videoId:7,vod_name:'Película original',vod_pic:'https://example.com/poster.jpg',vod_year:'2025',vod_blurb:'Sinopsis original',vod_collection:[{vod_url:'https://example.com/video.mp4',title:'Español'}]}]}};
 const [item]=extractEntries(raw).map(i=>normalize(i,'/riffanmovies/'));
 assert.equal(item.id,'7');assert.equal(item.title,'Película original');assert.equal(item.description,'Sinopsis original');assert.equal(item.sources[0].url,'https://example.com/video.mp4');assert.equal(item.poster,'https://example.com/poster.jpg');
});
test('normalizes series episodes',()=>{
 const i=normalize({vod_name:'Serie original',moduleName:'Series',vod_collection:[{episodeNum:1,vod_url:'https://example.com/1.mp4'},{episodeNum:2,vod_url:'https://example.com/2.mp4'}]},'/riffanmovies/');
 assert.equal(i.kind,'series');assert.equal(i.episodes.length,2);
});
test('handles and rejects ranges',()=>{
 assert.deepEqual(parseRange('bytes=1-3',8),{start:1,end:3});assert.deepEqual(parseRange('bytes=-3',8),{start:5,end:7});assert.equal(parseRange('bytes=10-',8),false);assert.equal(parseRange('bytes=1-0',8),false);
});
test('subpath, original JSON, streaming, traversal and authentication',async()=>{
 const root=await mkdtemp(path.join(tmpdir(),'riffanmovies-test-'));
 const media=path.join(root,'media');await mkdir(media);await writeFile(path.join(media,'demo.mp4'),'0123456789');await writeFile(path.join(root,'secret.mp4'),'secret');
 await symlink(path.join(root,'secret.mp4'),path.join(media,'linked.mp4'));
 const config=path.join(root,'catalog.json');await writeFile(config,JSON.stringify({list:[{id:17,vod_name:'Original',vod_pic:'https://example.com/img.png',vod_collection:[{file:'demo.mp4'}]}]}));
 const server=makeServer({mediaRoot:media,catalogPath:config,user:'me',password:'secret'});
 await new Promise(resolve=>server.listen(0,'127.0.0.1',resolve));const base='http://127.0.0.1:'+server.address().port;
 const headers={Authorization:'Basic '+Buffer.from('me:secret').toString('base64')};
 try{
  assert.equal((await fetch(base+'/riffanmovies/healthz')).status,200);
  assert.equal((await fetch(base+'/riffanmovies/')).status,401);
  assert.equal((await fetch(base+'/riffanmovies',{redirect:'manual'})).status,308);
  assert.equal((await fetch(base+'/riffanmovies/',{headers})).status,200);
  const c=await (await fetch(base+'/riffanmovies/api/catalog',{headers})).json();assert.equal(c.items.length,1);assert.equal(c.items[0].title,'Original');
  const r=await fetch(base+c.items[0].sources[0].url,{headers:{...headers,Range:'bytes=2-5'}});assert.equal(r.status,206);assert.equal(r.headers.get('content-range'),'bytes 2-5/10');assert.equal(await r.text(),'2345');
  assert.equal((await fetch(base+'/riffanmovies/media/linked.mp4',{headers})).status,404);
  assert.equal((await fetch(base+'/riffanmovies/media/%2e%2e%2fsecret.mp4',{headers})).status,404);
  assert.equal((await fetch(base+'/riffanmovies/media/demo.mp4',{headers:{...headers,Range:'bytes=99-'}})).status,416);
 } finally {await new Promise(resolve=>server.close(resolve));await rm(root,{recursive:true,force:true});}
});

test('recognizes original nested channel modules and VOD lists',()=>{
 const raw={code:200,result:[{module_name:'Estrenos',block_list:[{vod_info:{id:123,vod_name:'Primera'}},{vod_list:[{id:124,vod_name:'Segunda'}]}]}]};
 assert.deepEqual(extractEntries(raw).map(v=>v.vod_name),['Primera','Segunda']);
});

test('authorized POST catalog adapter uses pagination and never exposes headers',async()=>{
 const {fetchOriginal}=await import('../catalog.mjs');
 let calls=0;
 const result=await fetchOriginal({url:'https://example.com/catalog',method:'POST',format:'form',body:'channel_id=42',headersJson:'{"Authorization":"Bearer test-only"}',pageParam:'pn',maxPages:3,fetcher:async(url,options)=>{
   calls++;assert.equal(options.method,'POST');assert.equal(options.headers.get('authorization'),'Bearer test-only');
   const body=new URLSearchParams(options.body);assert.equal(body.get('channel_id'),'42');assert.equal(body.get('pn'),String(calls));
   return new Response(JSON.stringify({result:{list:[{id:calls,vod_name:'Título '+calls}],isHasNextPage:calls<2}}));
 }});
 assert.equal(calls,2);assert.equal(result.length,2);
 await assert.rejects(fetchOriginal({url:'https://example.com/catalog',fetcher:async()=>new Response('',{status:403})}),/AUTHORIZATION/);
});

test('serves both /moviesapk/ and /riffanmovies/ with paginated api/catalog',async()=>{
 const root=await mkdtemp(path.join(tmpdir(),'riffanmovies-dual-'));
 const media=path.join(root,'media');await mkdir(media);
 const config=path.join(root,'catalog.json');
 await writeFile(config,JSON.stringify({items:[
   {id:'m1',title:'Película Uno',kind:'movie',year:'2025',sources:[{url:'https://example.com/1.mp4'}]},
   {id:'m2',title:'Película Dos',kind:'movie',year:'2025',sources:[{url:'https://example.com/2.mp4'}]},
   {id:'s1',title:'Serie Uno',kind:'series',year:'2025',episodes:[{id:'e1',season:1,number:1,title:'E1',sources:[{url:'https://example.com/e1.mp4'}]}]}
 ]}));
 const server=makeServer({mediaRoot:media,catalogPath:config,bases:['/moviesapk/','/riffanmovies/']});
 await new Promise(resolve=>server.listen(0,'127.0.0.1',resolve));
 const base='http://127.0.0.1:'+server.address().port;
 try{
  assert.equal((await fetch(base+'/moviesapk',{redirect:'manual'})).status,308);
  assert.equal((await fetch(base+'/moviesapk/')).status,200);
  assert.equal((await fetch(base+'/moviesapk/healthz')).status,200);
  assert.equal((await fetch(base+'/riffanmovies/healthz')).status,200);
  const p1=await (await fetch(base+'/moviesapk/api/catalog?page=1&limit=1&kind=movie')).json();
  assert.equal(p1.items.length,1);
  assert.equal(p1.pagination.total,2);
  assert.equal(p1.pagination.hasMore,true);
  const p2=await (await fetch(base+'/moviesapk/api/catalog?page=2&limit=1&kind=movie')).json();
  assert.equal(p2.items.length,1);
  assert.equal(p2.pagination.hasMore,false);
 } finally {
  await new Promise(resolve=>server.close(resolve));
  await rm(root,{recursive:true,force:true});
 }
});
