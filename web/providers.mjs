// Independent provider adapters for operator-authorized catalog/search/playback APIs.
// No browser tokens, encrypted-player decoding, CAPTCHA handling or arbitrary URL relay.
import {createHash} from 'node:crypto';

export const PROVIDERS=Object.freeze({gnula:'GnulaHD',movidy:'Movidy',bingetrix:'BingeTrix',seriesmetro:'SeriesMetro'});
const text=(v,max=512)=>typeof v==='string'||typeof v==='number'?String(v).trim().slice(0,max):'';
const arr=v=>Array.isArray(v)?v:[];
const number=(v,max=10000000000)=>{const n=Number(v);return Number.isSafeInteger(n)&&n>0&&n<=max?n:0;};
const lang=v=>['ES','LAT','EN','VOSE'].includes(v)?v:'ES';
const hash=v=>createHash('sha256').update(v).digest('hex').slice(0,24);
const cleanTitle=v=>text(v).normalize('NFD').replace(/[\u0300-\u036f]/g,'').toLowerCase().replace(/[^\p{L}\p{N}]+/gu,' ').trim();
function httpsUrl(value,base,allowed){
  if(typeof value!=='string'||!value.trim()||value.length>8192)return '';
  try{const u=new URL(value,base);return u.protocol==='https:'&&!u.username&&!u.password&&(!allowed||allowed.has(u.origin))?u.href:'';}catch{return '';}
}
function origin(value){
  const u=new URL(value);if(u.protocol!=='https:'||u.username||u.password||u.pathname!=='/'||u.search||u.hash)throw Error('Provider origin must be HTTPS without credentials or path');return u.origin;
}
function endpoint(value,base){
  if(!value)return '';
  if(typeof value!=='string'||!value.startsWith('/')||value.startsWith('//'))throw Error('Provider endpoint must be a relative absolute path');
  const url=httpsUrl(value,base,new Set([base]));if(!url)throw Error('Invalid provider endpoint');return url;
}
export function parseProviderConfig(raw=''){
  if(!raw)return [];
  const data=typeof raw==='string'?JSON.parse(raw):raw;
  if(!data||typeof data!=='object'||Array.isArray(data))throw Error('RIFFANMOVIES_PROVIDERS_JSON must be an object');
  const result=[];
  for(const [id,conf] of Object.entries(data)){
    if(!Object.hasOwn(PROVIDERS,id)||!conf||typeof conf!=='object'||Array.isArray(conf))throw Error('Unknown provider');
    if(conf.enabled===false)continue;
    const base=origin(conf.origin),allowed=new Set([base,...arr(conf.mediaOrigins).map(origin)]);
    const paths=Object.fromEntries(['catalog','search','series','play'].map(k=>[k,endpoint(conf[k],base)]));
    if(!paths.play&&!paths.catalog&&!paths.search)throw Error('Provider has no configured endpoint');
    const format=conf.searchFormat||'json',catalogFormat=conf.catalogFormat||'json';
    if(![format,catalogFormat].every(f=>['json','gnula-json','gnula-html','movidy-html','seriesmetro-html'].includes(f)))throw Error('Unknown provider format');
    const imageAllowed=new Set([...allowed,...arr(conf.imageOrigins).map(origin)]);
    result.push({id,name:PROVIDERS[id],origin:base,allowed,imageAllowed,paths,searchFormat:format,catalogFormat,apiKey:text(conf.apiKey,4096)});
  }
  return result.sort((a,b)=>Object.keys(PROVIDERS).indexOf(a.id)-Object.keys(PROVIDERS).indexOf(b.id));
}
export const publicProviders=providers=>providers.map(p=>({id:p.id,name:p.name,playback:!!p.paths.play,search:!!p.paths.search,catalog:!!p.paths.catalog}));

function decodeHtml(input){
  return text(input,1500).replace(/&amp;/g,'&').replace(/&quot;/g,'"').replace(/&#0?39;/g,"'").replace(/&lt;/g,'<').replace(/&gt;/g,'>').replace(/&#(\d{1,7});/g,(_,n)=>{const x=Number(n);return x<=0x10ffff?String.fromCodePoint(x):'';}).replace(/<[^>]*>/g,' ').replace(/\s+/g,' ').trim();
}
function attr(block,name){
  const match=block.match(new RegExp('(?:^|\\s)'+name+'\\s*=\\s*["\']([^"\']+)["\']','i'));
  return match?.[1]||'';
}
function imageFrom(block){
  const img=block.match(/<img\b[^>]*>/i)?.[0]||'';
  const srcset=attr(img,'data-srcset')||attr(img,'srcset');
  return attr(img,'data-lazy-src')||attr(img,'data-original')||attr(img,'data-src')||srcset.split(',').pop()?.trim().split(/\s+/)[0]||attr(img,'src')||'';
}
function parserCards(html,p,format){
  const parts=format==='seriesmetro-html'?[...html.matchAll(/<article\b[^>]*>([\s\S]*?)<\/article>/gi)].map(m=>m[1]):[...html.matchAll(/<a\b[^>]*href=["'][^"']*\/ver\/[^"']+["'][^>]*>[\s\S]{0,1800}?<\/a>/gi)].map(m=>m[0]);
  const cards=[];
  for(const block of parts.slice(0,150)){
    const href=block.match(/href=["']([^"']+)["']/i)?.[1];
    if(!href||!httpsUrl(href,p.origin,new Set([p.origin])))continue;
    const u=new URL(href,p.origin),path=u.pathname;
    if(format==='seriesmetro-html'?!/^\/series?\/[^/]+\/?$/.test(path):!/^\/ver\/[^/]+\/?$/.test(path))continue;
    const title=decodeHtml(block.match(/<h[234][^>]*>([\s\S]*?)<\/h[234]>/i)?.[1]||block.match(/<span[^>]*class=["'][^"']*title[^"']*["'][^>]*>([\s\S]*?)<\/span>/i)?.[1]||block.match(/<img[^>]+alt=["']([^"']+)["']/i)?.[1]||attr(block,'title')||path.split('/').filter(Boolean).at(-1)?.replace(/-/g,' '));
    if(!title)continue;
    const poster=imageFrom(block);
    const backdrop=attr(block,'data-backdrop')||attr(block,'data-background');
    const description=decodeHtml(block.match(/<p[^>]*class=["'][^"']*(?:description|synopsis|overview)[^"']*["'][^>]*>([\s\S]*?)<\/p>/i)?.[1]||'');
    const year=block.match(/\b((?:19|20)\d{2})\b/)?.[1]||'';
    const genre=decodeHtml(attr(block,'data-genre')||block.match(/<span[^>]*class=["'][^"']*(?:genre|genero)[^"']*["'][^>]*>([\s\S]*?)<\/span>/i)?.[1]||'');
    const rating=attr(block,'data-rating')||'';
    cards.push({id:path,title,poster,backdrop,description,year,genre,rating,mediaType:format==='seriesmetro-html'||/\bserie[s]?\b|\btemporada\b/i.test(block)?'tv':'movie'});
  }
  return cards;
}
export function normalizeProviderCard(raw,p){
  if(!raw||typeof raw!=='object')return null;
  const title=decodeHtml(raw.title??raw.name);if(!title)return null;
  const mediaType=/series?|tv|anime/i.test(text(raw.mediaType??raw.kind??raw.type))?'tv':'movie';
  const tmdbId=number(raw.tmdbId),year=text(raw.year,4),providerId=text(raw.id,200);
  const id='provider:'+p.id+':'+hash(mediaType+'|'+(providerId||tmdbId||cleanTitle(title)+'|'+year));
  return {id,title,kind:mediaType==='tv'?'series':'movie',year:/^\d{4}$/.test(year)?year:'',genre:arr(raw.genres).map(x=>text(x,60)).join(', ')||text(raw.genre,200),
    description:decodeHtml(raw.description||raw.overview||raw.synopsis),poster:httpsUrl(raw.poster||raw.posterUrl||raw.img||raw.thumbnail||raw.images?.poster,p.origin,p.imageAllowed||p.allowed),backdrop:httpsUrl(raw.backdrop||raw.backdropUrl||raw.background||raw.images?.backdrop,p.origin,p.imageAllowed||p.allowed),rating:text(raw.rating,12),featured:false,sources:[],episodes:[],
    remote:{provider:'providers',providerId:p.id,mediaType,tmdbId,originalTitle:text(raw.originalTitle),canPlay:!!p.paths.play&&(mediaType==='movie'||!!p.paths.series)}};
}
function rows(data){return Array.isArray(data)?data:arr(data?.items??data?.results??data?.data);}
async function request(p,url,params,fetcher,signal,format='json'){
  const target=new URL(url);for(const [k,v] of Object.entries(params))if(v!==''&&v!==undefined)target.searchParams.set(k,String(v));
  const timeout=AbortSignal.timeout(6000),combined=signal?AbortSignal.any([signal,timeout]):timeout;
  const headers={accept:format.endsWith('html')?'text/html':'application/json'};
  if(p.apiKey)headers.authorization='Bearer '+p.apiKey;
  const response=await fetcher(target,{headers,signal:combined,redirect:'error'});
  if(!response.ok)throw Error('PROVIDER_HTTP_'+response.status);
  if(Number(response.headers?.get('content-length'))>4_000_000)throw Error('PROVIDER_RESPONSE_TOO_LARGE');
  const reader=response.body?.getReader();
  if(!reader)throw Error('PROVIDER_EMPTY_RESPONSE');
  let size=0;const buffers=[];
  try{while(true){const {done,value}=await reader.read();if(done)break;size+=value.byteLength;if(size>4_000_000){await reader.cancel();throw Error('PROVIDER_RESPONSE_TOO_LARGE');}buffers.push(Buffer.from(value));}}finally{reader.releaseLock();}
  const body=Buffer.concat(buffers,size).toString('utf8');
  return format.endsWith('html')?body:JSON.parse(body);
}
export async function collectProviderCards(providers,{q='',fetcher=fetch}={}){
  const configured=providers.filter(p=>q?p.paths.search:p.paths.catalog);
  const results=await Promise.allSettled(configured.map(async p=>{
    const format=q?p.searchFormat:p.catalogFormat;
    const data=await request(p,q?p.paths.search:p.paths.catalog,q?{q}:{limit:500},fetcher,null,format);
    const list=format.endsWith('html')?parserCards(data,p,format):rows(data);
    return list.slice(0,1000).map(x=>normalizeProviderCard(x,p)).filter(Boolean);
  }));
  return results.flatMap(r=>r.status==='fulfilled'?r.value:[]);
}
export function sameTitle(a,b){
  if(a.kind!==b.kind)return false;
  const x=a.remote?.tmdbId,y=b.remote?.tmdbId;if(x&&y)return x===y;
  return Boolean(a.year&&b.year&&a.year===b.year&&cleanTitle(a.title)===cleanTitle(b.title));
}
export function mergeProviderCards(base,extra){
  // Existing IDs remain intact so favorites and history survive a provider refresh.
  const result=[...base],ids=new Map(result.map((i,n)=>[i.id,n]));
  for(const item of extra){
    const index=ids.get(item.id)??result.findIndex(i=>sameTitle(i,item));
    if(index>=0){
      const current=result[index], merged={...current};
      for(const field of ['poster','backdrop','description','genre','year','rating']){
        if(!merged[field]&&item[field])merged[field]=item[field];
      }
      if(current.remote&&item.remote?.canPlay&&!current.remote.canPlay)merged.remote={...current.remote,canPlay:true};
      result[index]=merged;
    }else{ids.set(item.id,result.length);result.push(item);}
  }
  return result;
}
function titleParams(item,season,episode,language){
  const tv=item.kind==='series',s=number(season,1000),e=number(episode,10000);
  return {title:text(item.title),tmdbId:number(item.remote?.tmdbId)||'',mediaType:tv?'tv':'movie',year:text(item.year,4),language:lang(language),...(tv?{season:s||1,episode:e||''}:{})};
}
export function normalizePlayback(data,p,language){
  const list=arr(data?.tracks).length?data.tracks:[data];
  for(const track of list){
    if(!track||track.success===false||track.drm||track.encrypted||['embed','cloud'].includes(track.kind)||['embed','cloud'].includes(track.mode))continue;
    if(track.language&&String(track.language).toUpperCase()!==lang(language))continue;
    const url=httpsUrl(track.url??track.streamUrl,p.origin,p.allowed);if(!url)continue;
    const mime=text(track.mime,80),kind=text(track.kind??track.mode,20);
    const hls=kind==='hls'||/mpegurl/i.test(mime)||/\.m3u8(?:[?#]|$)/i.test(url);
    const video=/^video\/(mp4|webm|quicktime)$/i.test(mime)||/\.(mp4|m4v|webm|mov)(?:[?#]|$)/i.test(url);
    if(!hls&&!video)continue;
    return {url,mime:hls?'application/vnd.apple.mpegurl':mime||(/\.webm(?:[?#]|$)/i.test(url)?'video/webm':'video/mp4'),name:p.name,provider:p.id};
  }
  throw Error('NO_AUTHORIZED_DIRECT_STREAM');
}
export async function resolvePrimaryProviders({providers,item,season,episode,language='ES',prefer='auto',skip=[],fetcher=fetch}){
  if(item.kind==='series'&&(!number(season,1000)||!number(episode,10000)))throw Error('INVALID_EPISODE');
  const candidates=providers.filter(p=>p.paths.play&&(prefer==='auto'||prefer===p.id)&&!skip.includes(p.id));
  if(!candidates.length)throw Error('NO_PRIMARY_PROVIDER');
  const abort=new AbortController();
  try{return await Promise.any(candidates.map(async p=>normalizePlayback(await request(p,p.paths.play,titleParams(item,season,episode,language),fetcher,abort.signal),p,language)));}
  finally{abort.abort();}
}
export async function resolvePrimarySeries({providers,item,season,fetcher=fetch}){
  const requested=number(season,1000);if(!requested)throw Error('INVALID_SEASON');
  const candidates=providers.filter(p=>p.paths.series);
  if(!candidates.length)throw Error('NO_PRIMARY_SERIES');
  const abort=new AbortController();
  try{return await Promise.any(candidates.map(async p=>{
    const data=await request(p,p.paths.series,titleParams(item,requested,null,'ES'),fetcher,abort.signal);
    const info=data.details??data;
    const activeSeason=number(info.activeSeason,1000)||requested;
    const episodes=arr(info.episodes).map(e=>{const n=number(e.number??e.episodeNumber,10000),s=number(e.season??e.seasonNumber,1000)||activeSeason;return n?{id:'s'+s+'e'+n,title:text(e.title)||'Episodio '+n,season:s,number:n,sources:[]}:null;}).filter(Boolean);
    if(!episodes.length)throw Error('NO_EPISODES');
    const seasons=arr(info.seasons).map(v=>({number:number(v.number??v.seasonNumber,1000),name:text(v.name),episodeCount:number(v.episodeCount)})).filter(s=>s.number);
    return {activeSeason,seasons:seasons.length?seasons:[{number:activeSeason,name:'Temporada '+activeSeason,episodeCount:episodes.length}],episodes};
  }));}finally{abort.abort();}
}
