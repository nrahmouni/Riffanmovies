import test from 'node:test';
import assert from 'node:assert/strict';
import {parseProviderConfig,publicProviders,collectProviderCards,mergeProviderCards,resolvePrimaryProviders,resolvePrimarySeries} from '../providers.mjs';
import {makeServer} from '../server.mjs';

const origin='https://catalog.example',images='https://artwork.example',media='https://video.example';
const json=data=>new Response(JSON.stringify(data),{headers:{'content-type':'application/json'}});
const entry={id:'42',title:'Película de prueba',mediaType:'movie',year:'2026',tmdbId:42};
const config={gnula:{origin,search:'/search',catalog:'/catalog',series:'/series',play:'/play',imageOrigins:[images],mediaOrigins:[media],apiKey:'private-provider-key'}};

test('JSON cards preserve real poster, backdrop, synopsis and genres and never expose the authorization header',async()=>{
 const p=parseProviderConfig(config);
 const result=await collectProviderCards(p,{q:'prueba',fetcher:async(url,options)=>{
   assert.equal(url.searchParams.get('q'),'prueba');assert.equal(options.headers.authorization,'Bearer private-provider-key');assert.equal(options.redirect,'error');
   return json({results:[{...entry,img:images+'/poster.webp',background:images+'/backdrop.jpg',synopsis:'Sinopsis &amp; detalles',genres:['Drama','Acción'],rating:8.2},{...entry,id:'43',poster:'https://unapproved.example/poster.jpg'}]});
 }});
 assert.equal(result[0].poster,images+'/poster.webp');assert.equal(result[0].backdrop,images+'/backdrop.jpg');
 assert.equal(result[0].description,'Sinopsis & detalles');assert.equal(result[0].genre,'Drama, Acción');assert.equal(result[0].rating,'8.2');
 assert.equal(result[1].poster,'');assert.ok(!JSON.stringify(result).includes('private-provider-key'));
 assert.deepEqual(publicProviders(p),[{id:'gnula',name:'GnulaHD',playback:true,search:true,catalog:true}]);
});

test('parses authorized HTML cards, lazy-loaded art, relative URLs and series metadata',async()=>{
 const p=parseProviderConfig({movidy:{...config.gnula,searchFormat:'movidy-html'},seriesmetro:{origin:'https://series.example',search:'/search',searchFormat:'seriesmetro-html'}});
 const result=await collectProviderCards(p,{q:'título',fetcher:async url=>{
   if(url.origin===origin)return new Response('<a href="/ver/titulo/" data-backdrop="/fondos/titulo.jpg" data-genre="Acción"><img src="/placeholder.png" data-lazy-src="//artwork.example/cover.webp"><h3>Título &amp; más</h3><span>2025</span><p class="synopsis">Texto real</p></a>');
   return new Response('<article><a href="/serie/serie-uno/"><img srcset="/small.jpg 120w, /big.jpg 600w" alt="Serie uno"><h2>Serie uno</h2><span>2024</span></a></article>');
 }});
 assert.equal(result[0].poster,images+'/cover.webp');assert.equal(result[0].backdrop,origin+'/fondos/titulo.jpg');assert.equal(result[0].genre,'Acción');assert.equal(result[0].description,'Texto real');
 assert.equal(result[1].kind,'series');assert.equal(result[1].poster,'https://series.example/big.jpg');
});

test('merges missing artwork into established title without changing its ID or fallback information',()=>{
 const old={id:'riffantv:movie:42',kind:'movie',title:'Película de prueba',year:'2026',poster:'',description:'Original',remote:{provider:'riffantv',tmdbId:42,canPlay:true}};
 const enriched={id:'provider:gnula:42',kind:'movie',title:'Película de prueba',year:'2026',poster:images+'/cover.jpg',description:'Otra descripción',backdrop:images+'/wide.jpg',remote:{provider:'providers',tmdbId:42,canPlay:true}};
 const merged=mergeProviderCards([old],[enriched]);
 assert.equal(merged.length,1);assert.equal(merged[0].id,old.id);assert.equal(merged[0].remote.provider,'riffantv');
 assert.equal(merged[0].poster,enriched.poster);assert.equal(merged[0].backdrop,enriched.backdrop);assert.equal(merged[0].description,old.description);
});

test('rejects unauthorized media origins, embeds, DRM, language mismatches and invalid configuration',async()=>{
 const p=parseProviderConfig(config);
 const item={kind:'movie',title:entry.title,remote:{tmdbId:42}};
 for(const track of [{url:'https://other.example/movie.mp4'},{url:media+'/movie.mp4',drm:true},{url:media+'/movie.mp4',kind:'embed'},{url:media+'/movie.mp4',language:'EN'}]){
   await assert.rejects(resolvePrimaryProviders({providers:p,item,fetcher:async()=>json({tracks:[track]})}));
 }
 assert.throws(()=>parseProviderConfig({gnula:{origin,play:'https://other.example/play'}}));
 assert.throws(()=>parseProviderConfig({gnula:{origin:'http://catalog.example',play:'/play'}}));
});

test('parallel providers respect explicit selection and retry skip; series queries use selected season',async()=>{
 const providers=parseProviderConfig({...config,bingetrix:{origin:'https://second.example',play:'/play',series:'/series'}});
 const item={kind:'series',title:'Serie',year:'2026',remote:{tmdbId:42}};
 const calls=[];
 const fetcher=async url=>{
   calls.push(url.origin);assert.equal(url.searchParams.get('season'),'2');
   if(url.pathname==='/series')return json({seasons:[{number:2}],activeSeason:2,episodes:[{number:3,season:2,title:'Tres'}]});
   assert.equal(url.searchParams.get('episode'),'3');
   return json({url:url.origin+'/movie.m3u8',kind:'hls',language:'ES'});
 };
 const first=await resolvePrimaryProviders({providers,item,season:2,episode:3,skip:['gnula'],fetcher});
 assert.equal(first.provider,'bingetrix');assert.deepEqual(calls,['https://second.example']);
 const explicit=await resolvePrimaryProviders({providers,item,season:2,episode:3,prefer:'gnula',fetcher});assert.equal(explicit.provider,'gnula');
 const series=await resolvePrimarySeries({providers,item,season:2,fetcher});assert.equal(series.episodes[0].id,'s2e3');
});

test('server keeps RiffanTV as fallback, filters provider selection and searches independent catalog',async()=>{
 let fail=false,fallbackCalls=0;
 const remote='https://own.example';
 const server=makeServer({providerConfig:config,riffanTvUrl:remote+'/api/channel/get_list',mediaRoot:'/tmp/riffanmovies-no-media',catalogPath:'/tmp/riffanmovies-no-catalog.json',
   providerFetch:async url=>{
     if(url.pathname==='/catalog')return json({items:[{...entry,poster:images+'/cover.jpg'}]});
     if(url.pathname==='/search')return json({items:[{...entry,id:'new',title:'Nuevo título',tmdbId:999,poster:images+'/another.jpg'}]});
     return fail?json({success:false}):json({url:media+'/film.mp4',language:'ES'});
   },
   riffanTvFetch:async(url,options)=>{
     const u=new URL(url);
     if(u.pathname==='/api/channel/get_list'){
       const type=new URLSearchParams(options.body).get('type');
       return json({[type]:type==='movies'?[{...entry,id:'42',extractUrl:'/api/extract/stream?tmdbId=42'}]:[],pagination:{[type]:{hasMore:false}}});
     }
     fallbackCalls++;return json({success:true,mode:'direct',streamUrl:'/public/fallback.mp4'});
   }
 });
 await new Promise(resolve=>server.listen(0,'127.0.0.1',resolve));
 const base='http://127.0.0.1:'+server.address().port+'/riffanmovies/';
 try{
   const catalog=await (await fetch(base+'api/catalog')).json();
   assert.equal(catalog.items.length,1);assert.equal(catalog.items[0].poster,images+'/cover.jpg');
   const path=base+'api/play?'+new URLSearchParams({id:catalog.items[0].id});
   const primary=await (await fetch(path)).json();assert.equal(primary.provider,'gnula');assert.equal(fallbackCalls,0);
   fail=true;
   const fallback=await (await fetch(path)).json();assert.equal(fallback.provider,'riffantv');assert.equal(fallbackCalls,1);
   assert.equal((await fetch(path+'&provider=gnula')).status,502);assert.equal(fallbackCalls,1);
   const found=await (await fetch(base+'api/search?q=Nuevo')).json();assert.equal(found.items[0].poster,images+'/another.jpg');
   assert.equal((await fetch(base+'api/search?q=x')).status,400);
   fail=false;assert.equal((await (await fetch(base+'api/play?'+new URLSearchParams({id:found.items[0].id}))).json()).provider,'gnula');
 }finally{await new Promise(resolve=>server.close(resolve));}
});
