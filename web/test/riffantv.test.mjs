import test from 'node:test';
import assert from 'node:assert/strict';
import {makeServer} from '../server.mjs';
import {fetchRiffanTvCatalog,fetchRiffanTvSeries,resolveRiffanTvPlayback} from '../riffantv.mjs';
const origin='https://owner.example.com',catalogUrl=origin+'/api/channel/get_list';
const row=(mediaType,id)=>({
 id:String(id),mediaType,tmdbId:123,title:mediaType==='tv'?'Serie de prueba':'Película '+id,
 year:'2026',rating:'7.5',overview:'Descripción',posterUrl:origin+'/poster.jpg',genres:['Drama','Acción'],sources:['master_catalog'],
 extractUrl:origin+'/api/extract/stream?mediaType='+mediaType+'&tmdbId=123',detailsUrl:origin+'/api/catalog/details/'+mediaType+'/123'
});
const json=data=>new Response(JSON.stringify(data),{headers:{'content-type':'application/json'}});
test('fetches all pages of movie and series independently, without channels or sports',async()=>{
 const calls=[];
 const result=await fetchRiffanTvCatalog({url:catalogUrl,apiKey:'private-test-only',fetcher:async(url,options)=>{
   assert.equal(url,catalogUrl);assert.equal(options.method,'POST');assert.equal(options.headers['x-api-key'],'private-test-only');
   const body=new URLSearchParams(options.body),type=body.get('type'),page=Number(body.get('page'));calls.push(type+':'+page);
   const more=type==='movies'&&page===1;
   return json({ok:true,success:true,[type]:[row(type==='movies'?'movie':'tv',page)],channels:[{id:'bad-channel'}],sports:[{id:'bad-sport'}],pagination:{[type]:{total:type==='movies'?2:1,hasMore:more}}});
 }});
 assert.deepEqual(calls.sort(),['movies:1','movies:2','series:1']);
 assert.equal(result.items.length,3);assert.equal(result.items[0].genre,'Drama, Acción');
 assert.equal(result.items[2].kind,'series');assert.equal(result.items[2].id,'riffantv:tv:1');
 assert.equal(result.items[0].poster,origin+'/poster.jpg');
 assert.deepEqual(result.items[0].sources,[]);
});
test('fetches real selected season and episode from the public owned API',async()=>{
 const upstream=await fetchRiffanTvCatalog({url:catalogUrl,fetcher:async(url,options)=>{
   const type=new URLSearchParams(options.body).get('type');
   return json({success:true,[type]:[row(type==='movies'?'movie':'tv',1)],pagination:{[type]:{hasMore:false,total:1}}});
 }});
 const item=upstream.items.find(i=>i.kind==='series');
 const d=await fetchRiffanTvSeries({item,origin,season:2,fetcher:async(url,options)=>{
   assert.equal(url.pathname,'/api/catalog/tv/123');assert.equal(url.searchParams.get('season'),'2');
   assert.equal(options.headers['x-api-key'],undefined);
   return json({success:true,details:{activeSeason:2,seasons:[{seasonNumber:1,name:'T1'},{seasonNumber:2,name:'T2'}],episodes:[{episodeNumber:3,seasonNumber:2,title:'Capítulo 3'}]}});
 }});
 assert.equal(d.episodes[0].id,'s2e3');
 const stream=await resolveRiffanTvPlayback({item,origin,season:2,episode:3,language:'LAT',fetcher:async(url,options)=>{
   assert.equal(url.pathname,'/api/extract/stream');assert.equal(url.searchParams.get('season'),'2');assert.equal(url.searchParams.get('episode'),'3');
   assert.equal(url.searchParams.get('preferLang'),'LAT');assert.equal(options.headers['x-api-key'],undefined);
   return json({success:true,mode:'hls',streamUrl:'/api/hls-proxy/example.m3u8'});
 }});
 assert.equal(stream.url,origin+'/api/hls-proxy/example.m3u8');assert.equal(stream.mime,'application/vnd.apple.mpegurl');
 await assert.rejects(resolveRiffanTvPlayback({item,origin,season:2,episode:3,fetcher:async()=>json({success:true,streamUrl:'https://private-provider.example/video.mp4?token=private'})}),/NO_PUBLIC_STREAM/);
});
test('server exposes catalog and public RiffanTV playback without exposing catalog API key',async()=>{
 const server=makeServer({riffanTvUrl:catalogUrl,riffanTvKey:'private-test-only',mediaRoot:'/tmp/riffanmovies-test-missing',catalogPath:'/tmp/riffanmovies-test-missing.json',riffanTvFetch:async(url,options)=>{
   const u=new URL(url);
   if(u.pathname==='/api/channel/get_list'){
     const type=new URLSearchParams(options.body).get('type');
     return json({success:true,[type]:[row(type==='movies'?'movie':'tv',1)],pagination:{[type]:{hasMore:false,total:1}}});
   }
   if(u.pathname.startsWith('/api/catalog/tv/'))return json({success:true,details:{activeSeason:1,seasons:[{seasonNumber:1}],episodes:[{episodeNumber:1,seasonNumber:1,title:'Uno'}]}});
   return json({success:true,mode:'direct',streamUrl:'/public/movie.mp4'});
 }});
 await new Promise(resolve=>server.listen(0,'127.0.0.1',resolve));const base='http://127.0.0.1:'+server.address().port+'/riffanmovies/';
 try{
   const r=await fetch(base+'api/catalog');const payload=await r.text();assert.ok(!payload.includes('private-test-only'));
   const catalog=JSON.parse(payload);assert.equal(catalog.source,'riffantv');assert.equal(catalog.counts.series,1);
   const movie=catalog.items.find(i=>i.kind==='movie');
   const playback=await (await fetch(base+'api/play?'+new URLSearchParams({id:movie.id}))).json();assert.equal(playback.url,origin+'/public/movie.mp4');
   const tv=catalog.items.find(i=>i.kind==='series');const episodes=await (await fetch(base+'api/series?'+new URLSearchParams({id:tv.id,season:'1'}))).json();
   assert.equal(episodes.episodes[0].title,'Uno');
   assert.equal((await fetch(base+'api/play?id=not-found')).status,404);
 }finally{await new Promise(resolve=>server.close(resolve));}
});
