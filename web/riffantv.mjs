// Adapter for the operator-owned RiffanTV external catalog API.
// Only its documented public endpoints are used; provider URLs and credentials are not exported.
const str = v => typeof v === 'string' || typeof v === 'number' ? String(v).trim() : '';
const array = v => Array.isArray(v) ? v : [];
const positive = (v,max=10000) => {const n=Number(v);return Number.isSafeInteger(n)&&n>=1&&n<=max?n:null;};
export function getRiffanTvOrigin(url) {
  const u=new URL(url);
  if(u.protocol!=='https:'||u.username||u.password||!['/api/channel/get_list','/api/catalog/get_list'].includes(u.pathname))throw Error('Invalid RiffanTV catalog URL');
  return u.origin;
}
function ownUrl(value,origin,expectedPath) {
  if(typeof value!=='string'||!value.trim())return '';
  try {
    const u=new URL(value,origin);
    return u.protocol==='https:'&&u.origin===origin&&!u.username&&!u.password&&(!expectedPath||u.pathname===expectedPath)?u.href:'';
  }catch{return '';}
}
function artwork(value,origin) {
  if(typeof value!=='string'||!value.trim())return '';
  try{const u=new URL(value,origin);return u.protocol==='https:'&&!u.username&&!u.password?u.href:'';}catch{return '';}
}
async function requestJson(fetcher,url,opts={},timeout=15000) {
  const response=await fetcher(url,{...opts,headers:{accept:'application/json',...opts.headers},signal:AbortSignal.timeout(timeout),redirect:'error'});
  if(response.status===401||response.status===403)throw Error('AUTHORIZATION');
  if(response.status===429)throw Error('RATE_LIMIT');
  if(!response.ok)throw Error('HTTP_'+response.status);
  const data=await response.json();
  if(!data||typeof data!=='object'||data.success===false||data.ok===false)throw Error('INVALID_RESPONSE');
  return data;
}
export function normalizeRiffanTvItem(raw,origin,expectedType) {
  if(!raw||typeof raw!=='object'||raw.mediaType!==expectedType||!str(raw.title)||!str(raw.id))return null;
  const tmdbId=positive(raw.tmdbId,9999999999)||0;
  const extractUrl=ownUrl(raw.extractUrl,origin,'/api/extract/stream');
  return {
    id:'riffantv:'+expectedType+':'+str(raw.id),title:str(raw.title),kind:expectedType==='tv'?'series':'movie',
    year:str(raw.year),genre:array(raw.genres).map(str).filter(Boolean).join(', '),description:str(raw.overview),
    poster:artwork(raw.posterUrl,origin),backdrop:artwork(raw.backdropUrl,origin),rating:str(raw.rating),
    featured:false,sources:[],episodes:[],
    remote:{provider:'riffantv',mediaType:expectedType,tmdbId,originalTitle:str(raw.originalTitle),canPlay:!!extractUrl,extractUrl}
  };
}
export async function fetchRiffanTvCatalog({url,apiKey='',maxPages=20,fetcher=fetch}) {
  const origin=getRiffanTvOrigin(url),pageLimit=Math.min(40,Math.max(1,Number(maxPages)||20));
  const headers={'content-type':'application/x-www-form-urlencoded'};
  if(apiKey)headers['x-api-key']=apiKey;
  async function collect(type,mediaType) {
    const items=new Map();let total=0,partial=false;
    for(let page=1;page<=pageLimit;page++){
      const data=await requestJson(fetcher,url,{method:'POST',headers,body:new URLSearchParams({type,page:String(page),limit:'500',includeTracksCount:'false'}).toString()});
      if(!Array.isArray(data[type]))throw Error('INVALID_CATALOG_SCHEMA');
      const p=data.pagination?.[type];total=Number(p?.total??data.counts?.[type]??data[type].length)||0;
      let added=0;
      for(const row of data[type]){
        const item=normalizeRiffanTvItem(row,origin,mediaType);
        if(item&&!items.has(item.id)){items.set(item.id,item);added++;}
      }
      const more=typeof p?.hasMore==='boolean'?p.hasMore:page*500<total;
      if(!more)break;
      if(!added){partial=true;break;}
      if(page>=pageLimit)partial=true;
    }
    return {items:[...items.values()],total,partial};
  }
  const [movies,series]=await Promise.all([collect('movies','movie'),collect('series','tv')]);
  return {items:[...movies.items,...series.items],counts:{movies:movies.items.length,series:series.items.length},partial:movies.partial||series.partial};
}
export async function fetchRiffanTvSeries({item,origin,season=1,fetcher=fetch}) {
  if(item?.remote?.provider!=='riffantv'||item.kind!=='series')throw Error('UNKNOWN_SERIES');
  const requested=positive(season,1000);if(!requested)throw Error('INVALID_SEASON');
  const id=positive(item.remote.tmdbId,9999999999)||0;
  const endpoint=new URL('/api/catalog/tv/'+id,origin);
  endpoint.searchParams.set('season',String(requested));endpoint.searchParams.set('lang','es');endpoint.searchParams.set('title',item.title);
  if(item.remote.originalTitle)endpoint.searchParams.set('origTitle',item.remote.originalTitle);
  if(/^\d{4}$/.test(item.year))endpoint.searchParams.set('year',item.year);
  const data=await requestJson(fetcher,endpoint,{},20000);
  const details=data.details;
  if(!details||typeof details!=='object')throw Error('INVALID_SERIES_DETAILS');
  const activeSeason=positive(details.activeSeason,1000)||requested;
  const seasons=array(details.seasons).map(s=>({number:positive(s.seasonNumber,1000),name:str(s.name),episodeCount:Number(s.episodeCount)||0})).filter(s=>s.number);
  const episodes=array(details.episodes).map(e=>{
    const number=positive(e.episodeNumber,10000),seasonNumber=positive(e.seasonNumber,1000)||activeSeason;
    return number?{id:'s'+seasonNumber+'e'+number,title:str(e.title)||'Episodio '+number,season:seasonNumber,number,sources:[]}:null;
  }).filter(Boolean);
  return {seasons:seasons.length?seasons:[{number:activeSeason,name:'Temporada '+activeSeason,episodeCount:episodes.length}],activeSeason,episodes};
}
export async function resolveRiffanTvPlayback({item,origin,season,episode,language='ES',force=false,fetcher=fetch}) {
  if(item?.remote?.provider!=='riffantv')throw Error('UNKNOWN_TITLE');
  const allowed=ownUrl(item.remote.extractUrl,origin,'/api/extract/stream');
  if(!allowed)throw Error('UNAVAILABLE_SOURCE');
  const target=new URL(allowed);
  // Only the owner's documented catalog resolver; never accept an arbitrary URL from a browser.
  target.searchParams.delete('url');target.searchParams.set('directOnly','1');if(force)target.searchParams.set('force','1');
  target.searchParams.set('mediaType',item.remote.mediaType);
  target.searchParams.set('preferLang',['ES','LAT','EN','VOSE'].includes(language)?language:'ES');
  if(item.kind==='series'){
    const s=positive(season,1000),e=positive(episode,10000);
    if(!s||!e)throw Error('INVALID_EPISODE');
    target.searchParams.set('season',String(s));target.searchParams.set('episode',String(e));
  }
  const data=await requestJson(fetcher,target,{},45000);
  if(!data.success||['embed','cloud'].includes(data.mode))throw Error('UNAVAILABLE_SOURCE');
  // Do not expose private provider URLs. The RiffanTV gateway should return its own HTTPS playback URL.
  const url=ownUrl(data.streamUrl,origin);
  if(!url)throw Error('NO_PUBLIC_STREAM');
  const hls=data.mode==='hls'||/\.m3u8(?:$|[?#])/i.test(url);
  return {url,mime:hls?'application/vnd.apple.mpegurl':'',name:'RiffanTV'};
}
