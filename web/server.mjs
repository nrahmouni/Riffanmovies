import http from 'node:http';
import path from 'node:path';
import {fileURLToPath,pathToFileURL} from 'node:url';
import {readFile} from 'node:fs/promises';
import {createReadStream} from 'node:fs';
import {timingSafeEqual} from 'node:crypto';
import {loadCatalog,resolveMedia} from './catalog.mjs';
import {createMediaProxy} from './media-proxy.mjs';
import {PROVIDERS,parseProviderConfig,publicProviders,collectProviderCards,mergeProviderCards,sameTitle,resolvePrimaryProviders,resolvePrimarySeries} from './providers.mjs';

const here=path.dirname(fileURLToPath(import.meta.url));
const types={'.html':'text/html; charset=utf-8','.css':'text/css; charset=utf-8','.js':'text/javascript; charset=utf-8','.mp4':'video/mp4','.m4v':'video/mp4','.webm':'video/webm','.ogv':'video/ogg','.mov':'video/quicktime','.m3u8':'application/vnd.apple.mpegurl','.ts':'video/mp2t','.m4s':'video/iso.segment','.jpg':'image/jpeg','.jpeg':'image/jpeg','.png':'image/png','.webp':'image/webp','.avif':'image/avif'};
const send=(res,status,body,type='text/plain; charset=utf-8')=>{res.writeHead(status,{'Content-Type':type});res.end(body);};
const same=(a,b)=>{const A=Buffer.from(a),B=Buffer.from(b);return A.length===B.length&&timingSafeEqual(A,B);};
export function parseRange(value,size) {
  if(!value) return null;
  const m=/^bytes=(\d*)-(\d*)$/.exec(value);
  if(!m||(!m[1]&&!m[2])||size===0) return false;
  let start,end;
  if(!m[1]) {const n=Number(m[2]);if(!Number.isSafeInteger(n)||n<=0)return false;start=Math.max(0,size-n);end=size-1;}
  else {start=Number(m[1]);end=m[2]?Math.min(Number(m[2]),size-1):size-1;}
  return Number.isSafeInteger(start)&&Number.isSafeInteger(end)&&start>=0&&start<=end&&start<size?{start,end}:false;
}
export function makeServer(opts={}) {
  const base=(opts.base||process.env.BASE_PATH||'/riffanmovies/').replace(/\/?$/,'/');
  if(!/^\/(?:[A-Za-z0-9_-]+\/)*$/.test(base)) throw Error('BASE_PATH inválida');
  const mediaRoot=opts.mediaRoot||process.env.MEDIA_ROOT||path.resolve(here,'../media');
  const catalogPath=opts.catalogPath||process.env.CATALOG_FILE||path.resolve(here,'../deploy/catalog.json');
  const providers=parseProviderConfig(opts.providerConfig??process.env.RIFFANMOVIES_PROVIDERS_JSON??'');
  const providerFetch=opts.providerFetch??fetch;
  const proxy=createMediaProxy({base,providers,fetcher:opts.mediaProxyFetch});
  const providerHealth=new Map();
  const report=({id,...status})=>providerHealth.set(id,status);
  const providerStatus=()=>Object.entries(PROVIDERS).map(([id,name])=>{
    const p=providers.find(p=>p.id===id);
    return {id,name,configured:!!p,catalog:!!p?.paths.catalog,search:!!p?.paths.search,playback:!!p?.paths.play,...(providerHealth.get(id)||{state:p?'not_checked':'not_configured',items:0})};
  });
  const primaryCards=options=>collectProviderCards(providers,{...options,fetcher:providerFetch}).then(items=>items.map(proxy.artwork));
  const discovered=new Map();
  const user=opts.user??process.env.RIFFANMOVIES_USER??'', password=opts.password??process.env.RIFFANMOVIES_PASSWORD??'';
  if(Boolean(user)!==Boolean(password)) throw Error('Configura usuario y contraseña juntos.');
  const snapshot={};
  const ttl=Number(opts.catalogTtl??process.env.MOVIE_CATALOG_TTL_SECONDS??300);
  const refreshMs=Number.isInteger(ttl)&&ttl>=30&&ttl<=3600?ttl*1000:300000;
  let cache=null, expires=0, pending=null;
  const catalog=async()=>{
    if(cache&&Date.now()<expires)return cache;
    if(!pending)pending=(async()=>{
      const directCatalog=primaryCards({onStatus:report});
      const primary=await loadCatalog({snapshot,cacheDir:opts.cacheDir??process.env.MOVIE_CATALOG_CACHE_DIR,base,mediaRoot,catalogPath,originalUrl:opts.originalUrl??process.env.MOVIE_CATALOG_URL,originalOptions:opts.originalOptions??{
        mode:process.env.MOVIE_CATALOG_MODE||'direct',
        method:process.env.MOVIE_CATALOG_METHOD||'GET',
        format:process.env.MOVIE_CATALOG_FORMAT||'json',
        body:process.env.MOVIE_CATALOG_BODY||'',
        headersJson:process.env.MOVIE_CATALOG_HEADERS_JSON||'',
        pageParam:process.env.MOVIE_CATALOG_PAGE_PARAM||'',
        maxPages:process.env.MOVIE_CATALOG_MAX_PAGES||1
      }});
      primary.items=mergeProviderCards(primary.items,await directCatalog);
      primary.counts={movies:primary.items.filter(i=>i.kind==='movie').length,series:primary.items.filter(i=>i.kind==='series').length};
      primary.source=providers.length?'providers':primary.source;
      if(!providers.length&&primary.upstream.state==='disabled')primary.warnings.push('No hay proveedores independientes configurados.');
      else if(providerStatus().some(p=>p.state==='unavailable'||p.state==='partial'))primary.warnings.push('Algún proveedor no pudo completar su catálogo.');
      primary.providers=publicProviders(providers);
      primary.providerStatus=providerStatus();
      const wait=primary.upstream.state==='disabled'?(providers.length?300000:15000):refreshMs;
      cache=primary;
      expires=Date.now()+wait;
      if(primary.upstream.stale)expires=Math.min(expires,snapshot.time+3600000);
      return primary;
    })().finally(()=>{pending=null;});
    return pending;
  };
  return http.createServer(async(req,res)=>{
    res.setHeader('X-Content-Type-Options','nosniff');
    res.setHeader('Referrer-Policy','no-referrer');
    res.setHeader('X-Frame-Options','DENY');
    res.setHeader('Content-Security-Policy',"default-src 'self'; script-src 'self'; style-src 'self'; img-src 'self' https:; media-src 'self' https: blob:; connect-src 'self' https:; object-src 'none'; frame-ancestors 'none'; base-uri 'self'; form-action 'self'");
    if(req.method!=='GET'&&req.method!=='HEAD') {res.setHeader('Allow','GET, HEAD');return send(res,405,'Método no permitido');}
    try {
      const url=new URL(req.url,'http://localhost'), pathname=url.pathname;
      if(pathname===base+'healthz') return send(res,200,JSON.stringify({status:'ok'}),'application/json');
      if(base!=='/'&&pathname===base.slice(0,-1)){res.writeHead(308,{Location:base});return res.end();}
      if(!pathname.startsWith(base))return send(res,404,'No encontrado');
      if(user) {
        const supplied=req.headers.authorization||'', expected='Basic '+Buffer.from(user+':'+password).toString('base64');
        if(!same(supplied,expected)){res.setHeader('WWW-Authenticate','Basic realm="RiffanMovies", charset="UTF-8"');return send(res,401,'Acceso restringido');}
      }
      const route=pathname.slice(base.length);
      if(await proxy.handle(route,url,req,res))return;
      if(route==='api/providers'){
        res.setHeader('Cache-Control','no-store');
        return send(res,200,JSON.stringify({providers:providerStatus(),source:'independent-providers'}),'application/json; charset=utf-8');
      }
      if(route==='api/catalog'){res.setHeader('Cache-Control','no-store');return send(res,200,JSON.stringify(await catalog()),'application/json; charset=utf-8');}
      if(route==='api/search'){
        res.setHeader('Cache-Control','no-store');
        const q=(url.searchParams.get('q')||'').trim();
        if(q.length<2||q.length>120)return send(res,400,JSON.stringify({error:'Búsqueda inválida'}),'application/json');
        const hits=await primaryCards({q});
        const list=(await catalog()).items;
        const fold=v=>String(v).normalize('NFD').replace(/[\u0300-\u036f]/g,'').toLowerCase();
        const term=fold(q);
        const matches=list.filter(i=>fold([i.title,i.genre,i.description].join(' ')).includes(term)).slice(0,100);
        const mapped=mergeProviderCards(matches,hits.map(hit=>{const match=list.find(i=>i.id===hit.id||sameTitle(i,hit));return match?mergeProviderCards([match],[hit])[0]:hit;}));
        for(const hit of mapped){if(hit.remote?.provider==='providers'){discovered.set(hit.id,{item:hit,expires:Date.now()+600000});}}
        for(const [id,value] of discovered)if(value.expires<Date.now()||discovered.size>500)discovered.delete(id);
        return send(res,200,JSON.stringify({items:mapped}),'application/json; charset=utf-8');
      }
      if(route==='api/series'||route==='api/play'){
        res.setHeader('Cache-Control','no-store');
        const id=url.searchParams.get('id')||'';
        if(!id||id.length>512)return send(res,400,JSON.stringify({error:'Petición inválida'}),'application/json');
        const saved=discovered.get(id),item=(await catalog()).items.find(i=>i.id===id&&i.remote?.provider==='providers')||(saved?.expires>Date.now()?saved.item:null);
        if(!item)return send(res,404,JSON.stringify({error:'Título no disponible'}),'application/json');
        const season=url.searchParams.get('season')||1,episode=url.searchParams.get('episode'),language=url.searchParams.get('language')||'ES';
        const prefer=url.searchParams.get('provider')||'auto',skip=(url.searchParams.get('skip')||'').split(',').filter(k=>Object.hasOwn(PROVIDERS,k)).slice(0,4);
        if(!['auto',...Object.keys(PROVIDERS)].includes(prefer)||!['ES','LAT','EN','VOSE'].includes(language))return send(res,400,JSON.stringify({error:'Proveedor o idioma inválido'}),'application/json');
        try {
          const result=route==='api/series'
            ?await resolvePrimarySeries({providers,item,season,fetcher:providerFetch})
            :proxy.playback(await resolvePrimaryProviders({providers,item,season,episode,language,prefer,skip,fetcher:providerFetch}));
          return send(res,200,JSON.stringify(result),'application/json; charset=utf-8');
        }catch(e){
          const error=prefer!=='auto'?'Ese proveedor no tiene una señal directa disponible; prueba Automático.':'No hay una señal disponible ahora mismo.';
          return send(res,502,JSON.stringify({error}),'application/json; charset=utf-8');
        }
      }
      if(route.startsWith('media/')){
        let rel;try{rel=decodeURIComponent(route.slice(6));}catch{return send(res,400,'Ruta inválida');}
        const media=await resolveMedia(mediaRoot,rel);
        if(!media)return send(res,404,'Archivo no encontrado');
        const size=media.stat.size, range=parseRange(req.headers.range,size);
        res.setHeader('Accept-Ranges','bytes');
        res.setHeader('Content-Type',types[path.extname(media.file).toLowerCase()]||'application/octet-stream');
        res.setHeader('Cache-Control','private, max-age=60');
        if(range===false){res.writeHead(416,{'Content-Range':'bytes */'+size});return res.end();}
        const streamOptions=range||undefined;
        const headers=range?{'Content-Range':`bytes ${range.start}-${range.end}/${size}`,'Content-Length':range.end-range.start+1}:{'Content-Length':size};
        res.writeHead(range?206:200,headers);
        if(req.method==='HEAD'||size===0)return res.end();
        const stream=createReadStream(media.file,streamOptions);stream.on('error',()=>res.destroy());res.on('close',()=>stream.destroy());return stream.pipe(res);
      }
      const file=route===''||route==='index.html'?'index.html':route;
      if(!['index.html','app.js','style.css','vendor/hls.min.js'].includes(file))return send(res,404,'No encontrado');
      const body=await readFile(file==='vendor/hls.min.js'?path.join(here,'node_modules','hls.js','dist','hls.min.js'):path.join(here,'public',file));
      res.setHeader('Cache-Control','no-cache');
      res.writeHead(200,{'Content-Type':types[path.extname(file)],'Content-Length':body.length});res.end(req.method==='HEAD'?undefined:body);
    }catch(error){console.error('Request error:',error.message);if(!res.headersSent)send(res,500,'Error interno');else res.destroy();}
  });
}
if(process.argv[1]&&import.meta.url===pathToFileURL(path.resolve(process.argv[1])).href){
  const port=Number(process.env.PORT||8080);makeServer().listen(port,'0.0.0.0',()=>console.log('RiffanMovies listening on '+port));
}
