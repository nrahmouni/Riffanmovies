import http from 'node:http';
import path from 'node:path';
import {fileURLToPath,pathToFileURL} from 'node:url';
import {readFile} from 'node:fs/promises';
import {createReadStream} from 'node:fs';
import {timingSafeEqual} from 'node:crypto';
import {loadCatalog,resolveMedia} from './catalog.mjs';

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
  const originalUrl=opts.originalUrl??process.env.ORIGINAL_CATALOG_URL??'';
  const originalOptions=opts.originalOptions??{
    method:process.env.ORIGINAL_CATALOG_METHOD||'GET',
    format:process.env.ORIGINAL_CATALOG_FORMAT||'form',
    body:process.env.ORIGINAL_CATALOG_BODY||'',
    headersJson:process.env.ORIGINAL_CATALOG_HEADERS_JSON||'',
    pageParam:process.env.ORIGINAL_CATALOG_PAGE_PARAM||'',
    maxPages:process.env.ORIGINAL_CATALOG_MAX_PAGES||'1'
  };
  const user=opts.user??process.env.RIFFANMOVIES_USER??'', password=opts.password??process.env.RIFFANMOVIES_PASSWORD??'';
  if(Boolean(user)!==Boolean(password)) throw Error('Configura usuario y contraseña juntos.');
  let cache=null, expires=0, pending=null;
  const catalog=async()=>{if(cache&&Date.now()<expires)return cache;if(!pending)pending=loadCatalog({base,mediaRoot,catalogPath,originalUrl,originalOptions}).then(v=>{cache=v;expires=Date.now()+(originalUrl?300000:15000);return v;}).finally(()=>{pending=null;});return pending;};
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
      if(route==='api/catalog'){res.setHeader('Cache-Control','no-store');return send(res,200,JSON.stringify(await catalog()),'application/json; charset=utf-8');}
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
      if(!['index.html','app.js','style.css'].includes(file))return send(res,404,'No encontrado');
      const body=await readFile(path.join(here,'public',file));
      res.setHeader('Cache-Control','no-cache');
      res.writeHead(200,{'Content-Type':types[path.extname(file)],'Content-Length':body.length});res.end(req.method==='HEAD'?undefined:body);
    }catch(error){console.error('Request error:',error.message);if(!res.headersSent)send(res,500,'Error interno');else res.destroy();}
  });
}
if(process.argv[1]&&import.meta.url===pathToFileURL(path.resolve(process.argv[1])).href){
  const port=Number(process.env.PORT||8080);makeServer().listen(port,'0.0.0.0',()=>console.log('RiffanMovies listening on '+port));
}
