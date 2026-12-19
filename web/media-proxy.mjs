// Same-origin delivery for operator-authorized catalog artwork and direct HLS.
// Only server-issued capabilities are accepted. No browser-supplied upstream headers.
import {createHmac,randomBytes,timingSafeEqual} from 'node:crypto';
import {lookup} from 'node:dns/promises';
import https from 'node:https';
import {isIPv4} from 'node:net';

const IMAGE_TYPES=new Set(['image/jpeg','image/png','image/webp','image/gif','image/avif']);
const SEGMENT_TYPES=new Set(['video/mp2t','video/mp4','audio/mp4','audio/aac','audio/mpeg','video/iso.segment','application/octet-stream','binary/octet-stream','text/vtt']);
const paths={image:'api/img-proxy',hls:'api/hls-proxy/stream.m3u8',segment:'api/ts-proxy/segment.ts'};
const kinds=Object.keys(paths);
const limits={image:8*1024*1024,hls:2*1024*1024,segment:32*1024*1024};
const lifetime={image:48*3600_000,hls:8*3600_000,segment:8*3600_000};
const allowedUrl=(raw,allowed)=>{
  const u=new URL(raw);
  if(u.protocol!=='https:'||u.port||u.username||u.password||!allowed.has(u.origin)||u.href.length>8192)throw Error('UNAUTHORIZED_ORIGIN');
  return u;
};
// IPv4-only, with DNS results pinned to the connection to prevent DNS rebinding.
export function isPublicIp(ip){
  if(!isIPv4(ip))return false;
  const [a,b,c]=ip.split('.').map(Number);
  return !(a===0||a===10||a===127||a>=224||a===100&&b>=64&&b<=127||
    a===169&&b===254||a===172&&b>=16&&b<=31||a===192&&(b===168||b===0||b===2)||
    a===198&&(b===18||b===19||b===51&&c===100)||a===203&&b===0&&c===113);
}
async function fetchBounded(u,{kind,range,signal}){
  const addresses=await lookup(u.hostname,{family:4,all:true});
  if(!addresses.length||addresses.some(a=>!isPublicIp(a.address)))throw Error('NONPUBLIC_ADDRESS');
  const address=addresses[0].address;
  const headers={Accept:kind==='image'?'image/*':kind==='hls'?'application/vnd.apple.mpegurl,*/*;q=0.5':'*/*','Accept-Encoding':'identity'};
  if(range)headers.Range=range;
  return new Promise((resolve,reject)=>{
    const req=https.get(u,{headers,signal,agent:false,lookup:(_host,options,cb)=>options.all?cb(null,[{address,family:4}]):cb(null,address,4)},res=>{
      if(![200,206].includes(res.statusCode)){res.destroy();return reject(Error('UPSTREAM_STATUS'));}
      if(res.headers['content-encoding']&&res.headers['content-encoding']!=='identity'){res.destroy();return reject(Error('UNSUPPORTED_ENCODING'));}
      if(Number(res.headers['content-length'])>limits[kind]){res.destroy();return reject(Error('TOO_LARGE'));}
      const chunks=[];let size=0;
      res.on('data',chunk=>{size+=chunk.length;if(size>limits[kind]){res.destroy(Error('TOO_LARGE'));return;}chunks.push(chunk);});
      res.on('error',reject);res.on('end',()=>resolve({status:res.statusCode,headers:res.headers,body:Buffer.concat(chunks,size)}));
    });
    req.on('error',reject);
  });
}
export function rewriteManifest(manifest,baseUrl,makeLink){
  if(!/^\s*#EXTM3U(?:\r?\n|$)/.test(manifest))throw Error('INVALID_HLS');
  let variant=false;
  const link=(raw,kind)=>makeLink(new URL(raw,baseUrl).href,kind);
  return manifest.split(/\r?\n/).map(line=>{
    const clean=line.trim();
    if(!clean)return line;
    if(/^#EXT-X-(?:SESSION-)?KEY:/i.test(clean)&&!/(?:^|[:,])METHOD=(?:NONE|AES-128)(?:,|$)/i.test(clean))throw Error('UNSUPPORTED_ENCRYPTION');
    if(/^#EXT-X-(?:SESSION-)?KEY:/i.test(clean)&&/KEYFORMAT=(?!"identity"(?:,|$))/i.test(clean))throw Error('UNSUPPORTED_KEYFORMAT');
    if(clean.startsWith('#')){
      if(clean.startsWith('#EXT-X-STREAM-INF:'))variant=true;
      const playlistTag=/^#EXT-X-(MEDIA|I-FRAME-STREAM-INF|RENDITION-REPORT):/.test(clean);
      return line.replace(/\bURI="([^"]+)"/gi,(_,uri)=>'URI="'+link(uri,playlistTag||/\.m3u8(?:[?#]|$)/i.test(uri)?'hls':'segment')+'"');
    }
    const kind=variant||/\.m3u8(?:[?#]|$)/i.test(clean)?'hls':'segment';variant=false;
    return link(clean,kind);
  }).join('\n');
}
export function createMediaProxy({base,providers,fetcher=fetchBounded,now=Date.now}){
  const key=randomBytes(32);
  const mac=value=>createHmac('sha256',key).update(value).digest('base64url');
  function issue(providerId,kind,raw,expires=now()+lifetime[kind]){
    const p=providers.find(p=>p.id===providerId);
    if(!p||!kinds.includes(kind)||!(kind==='image'?p.proxyImages:p.proxyMedia))throw Error('PROXY_DISABLED');
    const target=allowedUrl(raw,kind==='image'?p.imageAllowed:p.allowed);
    const payload=Buffer.from(JSON.stringify([providerId,kind,target.href,expires])).toString('base64url');
    return base+paths[kind]+'?ticket='+payload+'.'+mac(payload);
  }
  function parse(ticket,kind){
    if(typeof ticket!=='string'||ticket.length>16000)throw Error('BAD_TICKET');
    const [payload,signature,...rest]=ticket.split('.');
    if(!payload||!signature||rest.length)throw Error('BAD_TICKET');
    const sig=Buffer.from(signature),expected=Buffer.from(mac(payload));
    if(sig.length!==expected.length||!timingSafeEqual(sig,expected))throw Error('BAD_TICKET');
    const [id,k,url,expires]=JSON.parse(Buffer.from(payload,'base64url').toString('utf8'));
    if(k!==kind||!Number.isFinite(expires)||expires<=now())throw Error('EXPIRED_TICKET');
    const p=providers.find(p=>p.id===id);
    if(!p||!(kind==='image'?p.proxyImages:p.proxyMedia))throw Error('PROXY_DISABLED');
    return {id,url:allowedUrl(url,kind==='image'?p.imageAllowed:p.allowed),expires};
  }
  function artwork(item){
    const p=providers.find(p=>p.id===item.remote?.providerId);
    if(!p?.proxyImages)return item;
    const result={...item};
    for(const field of ['poster','backdrop'])if(result[field])try{result[field]=issue(p.id,'image',result[field]);}catch{result[field]='';}
    return result;
  }
  function playback(result){
    const p=providers.find(p=>p.id===result.provider);
    return p?.proxyMedia&&/mpegurl/i.test(result.mime)?{...result,url:issue(p.id,'hls',result.url)}:result;
  }
  let active=0;
  async function handle(route,url,req,res){
    const kind=kinds.find(k=>paths[k]===route);
    if(!kind)return false;
    const send=(status,body='')=>{res.writeHead(status,{'Content-Type':'text/plain; charset=utf-8','Cache-Control':'no-store'});res.end(req.method==='HEAD'?undefined:body);};
    let claim;
    try{claim=parse(url.searchParams.get('ticket'),kind);}catch{send(403,'Invalid or expired media ticket');return true;}
    if(active>=12){send(503,'Media proxy busy');return true;}
    const range=kind==='segment'&&/^bytes=\d+-\d*$/.test(req.headers.range||'')?req.headers.range:undefined;
    const ctrl=new AbortController(),timeout=AbortSignal.timeout(kind==='segment'?25000:10000);
    const onClose=()=>ctrl.abort();res.once('close',onClose);active++;
    try{
      const data=await fetcher(claim.url,{kind,range,signal:AbortSignal.any([ctrl.signal,timeout])});
      const getHeader=name=>data.headers?.[name]||'';
      const mime=String(getHeader('content-type')).split(';')[0].trim().toLowerCase();
      if(![200,206].includes(data.status)||!Buffer.isBuffer(data.body)||data.body.length>limits[kind])throw Error('INVALID_UPSTREAM');
      let body=data.body,type=mime,status=data.status;
      if(kind==='hls'){
        body=Buffer.from(rewriteManifest(body.toString('utf8'),claim.url.href,(target,k)=>issue(claim.id,k,target,claim.expires)));
        type='application/vnd.apple.mpegurl';status=200;
      }else if(kind==='image'){
        if(!IMAGE_TYPES.has(mime))throw Error('UNSUPPORTED_IMAGE');
      }else if(!SEGMENT_TYPES.has(mime))throw Error('UNSUPPORTED_SEGMENT');
      const headers={'Content-Type':type,'Content-Length':body.length,'Cache-Control':kind==='image'?'private, max-age=3600':'private, no-store','Content-Security-Policy':"default-src 'none'; sandbox"};
      if(kind==='segment'&&status===206&&getHeader('content-range'))headers['Content-Range']=getHeader('content-range');
      res.writeHead(status,headers);res.end(req.method==='HEAD'?undefined:body);
    }catch{if(!res.headersSent&&!res.destroyed)send(502,'Authorized media unavailable');else if(!res.writableEnded)res.destroy();}
    finally{active--;res.off('close',onClose);}
    return true;
  }
  return {artwork,playback,handle};
}
