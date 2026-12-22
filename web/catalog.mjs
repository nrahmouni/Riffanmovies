import {fetchChannels} from './movie-channels.mjs';
import {normalizeMovieMetadata, normalizeMovieHome, normalizeMovieSeries} from './movie-catalog-model.mjs';
import {createHash,randomUUID} from 'node:crypto';
import {readdir, realpath, readFile, stat, writeFile, rename, unlink} from 'node:fs/promises';
import path from 'node:path';

export const VIDEO_EXT = new Set(['.mp4','.webm','.m4v','.ogv','.mov','.m3u8','.ts','.m4s']);
export const IMAGE_EXT = new Set(['.jpg','.jpeg','.png','.webp','.avif']);
const hash = (s) => createHash('sha256').update(s).digest('hex').slice(0,20);
const str = (v) => typeof v === 'string' || typeof v === 'number' ? String(v).trim() : '';
const first = (...values) => values.map(str).find(Boolean) || '';
const arr = (v) => Array.isArray(v) ? v : [];
function safeHttps(v) { try { const u = new URL(v); return u.protocol === 'https:' && !u.username && !u.password ? u.href : ''; } catch { return ''; } }
export function safeRelative(file) {
  return typeof file === 'string' && file.length > 0 && !file.includes('\\') && !file.includes('\0') &&
    !file.startsWith('/') && file.split('/').every(p => p && p !== '.' && p !== '..' && !p.startsWith('.'));
}
export async function resolveMedia(root, rel, extensions = new Set([...VIDEO_EXT,...IMAGE_EXT])) {
  if (!safeRelative(rel) || !extensions.has(path.extname(rel).toLowerCase())) return null;
  try {
    const base=await realpath(root), candidate=await realpath(path.join(base,rel));
    if (!candidate.startsWith(base+path.sep)) return null;
    const s=await stat(candidate);
    return s.isFile() ? {file:candidate,stat:s} : null;
  } catch { return null; }
}
const mediaUrl = (base, rel) => safeRelative(rel) ? base+'media/'+rel.split('/').map(encodeURIComponent).join('/') : '';
const extMime = (v) => /\.m3u8(?:$|[?#])/i.test(v) ? 'application/vnd.apple.mpegurl' : /\.webm(?:$|[?#])/i.test(v) ? 'video/webm' : '';
function source(raw, base) {
  if (typeof raw === 'string') raw={url:raw};
  if (!raw || typeof raw!=='object') return null;
  // Accept ordinary, authorized media URLs and local files. Do not resolve proprietary schemes or encrypted payloads.
  const url=raw.file ? mediaUrl(base,raw.file) : safeHttps(first(raw.url,raw.play_url,raw.vod_url,raw.orginal_url));
  if (!url) return null;
  return {url, name:first(raw.name,raw.label,raw.title,'Reproducir'), language:first(raw.language,raw.audio_language_tag),mime:first(raw.mime,extMime(url))};
}
function artwork(v, base) { if (!v) return ''; return safeHttps(v) || (IMAGE_EXT.has(path.extname(v).toLowerCase()) ? mediaUrl(base,v) : ''); }
function dedupeSources(s) { return [...new Map(s.filter(Boolean).map(x=>[x.url,x])).values()]; }
function episodes(raw,base) {
  const entries = arr(raw.episodes).length ? raw.episodes : arr(raw.vod_collection);
  const ids=new Set();
  return entries.filter(e=>e && typeof e==='object').map((e,i)=>{
    const ss=dedupeSources([...(arr(e.sources).map(v=>source(v,base))),source(e,base)]);
    const season=Number(e.season)||1, number=Number(e.number||e.episodeNum)||i+1;
    const key=first(e.id,e.vod_id,'ep-'+season+'-'+number);
    let id=key;
    if(ids.has(id)) id=key+'-'+season+'-'+number;
    while(ids.has(id)) id+='-dup';
    ids.add(id);
    return {id,title:first(e.title,e.name,'Episodio '+(i+1)),season,number,sources:ss};
  });
}
export function normalize(raw,base) {
  if (!raw || typeof raw!=='object') return null;
  const title=first(raw.title,raw.vod_name,raw.name);
  if (!title) return null;
  const metadata=normalizeMovieMetadata(raw);
  const items=episodes(raw,base);
  const externalId=first(raw.id,raw.videoId,raw.vod_id);
  const kindText=first(raw.kind,raw.type,raw.moduleName,raw.videoType);
  const explicitMovie=/movie|pel[ií]cula|cine|film/i.test(kindText);
  const series=/series|serie|tv|televisi/i.test(kindText)||(!explicitMovie&&(items.length>1||arr(raw.series_info).length>0||arr(raw.episodes).length>0));
  const sources=dedupeSources([...arr(raw.sources).map(v=>source(v,base)),source(raw,base),...(!series ? items.flatMap(e=>e.sources) : [])]);
  return {id:externalId || hash(title+'|'+first(raw.year,raw.vod_year)), title, kind: series?'series':'movie',
    year:first(raw.year,raw.vod_year), genre:first(raw.genre,raw.vod_tag,raw.tag,raw.category), description:first(raw.description,raw.vod_blurb,raw.simpleDesc,raw.videoDesc),
    poster:artwork(first(raw.poster,raw.vod_pic,raw.coverUrl,raw.cover),base), backdrop:artwork(first(raw.backdrop,raw.banner),base),
    rating:first(raw.rating,raw.vod_douban_score), actors:metadata?.actors||'', director:metadata?.director||'', region:metadata?.region||'', language:metadata?.language||'', totalEpisodes:metadata?.totalEpisodes||'', serial:metadata?.serial||'', completionStatus:metadata?.completionStatus||'', updateStatus:metadata?.updateStatus||'', featured:raw.featured===true, sources, episodes:series?items:[],
    ...(series&&arr(raw.series_info).length?{seasonLinks:normalizeMovieSeries(raw.series_info)}:{})};
}
// Recognize JSON exports of the Android data-model containers, as well as native web format.
export function extractEntries(raw) {
  if (Array.isArray(raw)) return raw.flatMap(extractEntries);
  if (!raw || typeof raw!=='object') return [];
  if (first(raw.title,raw.vod_name,raw.name) && (raw.sources||raw.file||raw.url||raw.vod_name||raw.coverUrl||raw.videoId||raw.kind||raw.play_url||raw.episodes||raw.vod_id||raw.series_info)) return [raw];
  return ['items','list','hotVideos','recommandVideos','recommendVideos','data','result','videos','movies','series','results','block_list','vod_info','vod_list','videoList'].flatMap(key=>extractEntries(raw[key]));
}
async function scan(root,dir=root,base,depth=0) {
  if (depth>8) return [];
  let entries; try { entries=await readdir(dir,{withFileTypes:true}); } catch(e) { if(e.code==='ENOENT') return []; throw e; }
  const films=[];
  for(const entry of entries.sort((a,b)=>a.name.localeCompare(b.name))) {
    if(entry.name.startsWith('.')||entry.isSymbolicLink()) continue;
    const p=path.join(dir,entry.name);
    if(entry.isDirectory()) { films.push(...await scan(root,p,base,depth+1)); continue; }
    if(!entry.isFile()||!['.mp4','.webm','.m4v','.ogv','.mov'].includes(path.extname(p).toLowerCase())) continue;
    const rel=path.relative(root,p).split(path.sep).join('/');
    const title=path.basename(p,path.extname(p)).replace(/[._]/g,' ').replace(/\s+/g,' ').trim();
    films.push(normalize({id:'local-'+hash(rel),title,file:rel,kind:'movie'},base));
  }
  return films;
}
// Operator-configured endpoint and official credentials; never synthesize app signatures.
export async function fetchOriginal({url,mode='direct',method='GET',format='form',body='',headersJson='',pageParam='',maxPages=1,fetcher}) {
  if(!safeHttps(url)) throw new Error('HTTPS required');
  method=method.toUpperCase();
  if(!['GET','POST'].includes(method)||!['form','json'].includes(format))throw new Error('Invalid method or body format');
  const headers=new Headers({accept:'application/json'});
  if(headersJson){
    const configured=JSON.parse(headersJson);
    if(!configured||Array.isArray(configured)||typeof configured!=='object')throw new Error('Invalid headers');
    for(const [name,value] of Object.entries(configured)){
      if(typeof value!=='string'||/^(host|connection|content-length|transfer-encoding|cookie)$/i.test(name))throw new Error('Unsupported header');
      headers.set(name,value);
    }
  }
  let pages=Number(maxPages);
  if(!Number.isInteger(pages)||pages<1||pages>100)throw new Error('Invalid page limit');
  if(mode==='movie-v3')return fetchChannels({url,headers,body,pages,fetcher});
  if(mode!=='direct')throw Error('Invalid catalog mode');
  fetcher??=fetch;
  if(!pageParam)pages=1;
  let result=[];
  const seen=new Set();
  for(let page=1;page<=pages;page++){
    const target=new URL(url),opts={method,headers,signal:AbortSignal.timeout(10000),redirect:'error'};
    if(method==='POST'){
      if(format==='json'){
        const data=body?JSON.parse(body):{};
        if(pageParam)data[pageParam]=page;
        opts.body=JSON.stringify(data);headers.set('content-type','application/json');
      }else{
        const data=new URLSearchParams(body);
        if(pageParam)data.set(pageParam,String(page));
        opts.body=data.toString();headers.set('content-type','application/x-www-form-urlencoded');
      }
    }else if(pageParam)target.searchParams.set(pageParam,String(page));
    const response=await fetcher(target,opts);
    if(response.status===401||response.status===403)throw new Error('AUTHORIZATION');
    if(!response.ok)throw new Error('UPSTREAM_HTTP_'+response.status);
    const content=await response.text();
    if(content.length>20_000_000)throw new Error('Response too large');
    const data=JSON.parse(content);
    if([401,403].includes(Number(data?.code)))throw new Error('AUTHORIZATION');
    const entries=extractEntries(data);
    // Keep original records (including playback metadata); use home adapter only as a metadata fallback.
    if (!entries.length) for (const section of normalizeMovieHome(data?.result??data?.data??data)) for (const item of section.items) entries.push(item);
    let added=0;
    for(const entry of entries){
      const fingerprint=first(entry.id,entry.videoId,entry.vod_id)||hash(first(entry.vod_name,entry.name,entry.title)+'|'+first(entry.vod_year,entry.year));
      if(!seen.has(fingerprint)){seen.add(fingerprint);result.push(entry);added++;}
    }
    const meta=data.result??data.data??data;
    if(!entries.length||!added||meta.isHasNextPage===false||meta.hasNextPage===false)break;
  }
  return result;
}
// Only V3's allowlisted, metadata-only projection may be persisted.
// A direct feed could include short-lived playback URLs or private fields.
async function saveMetadata(file,key,time,entries){
  const temp=file+'.'+randomUUID();
  try{
    await writeFile(temp,JSON.stringify({key,time,entries}),{flag:'wx',mode:0o600});
    await rename(temp,file);
  }finally{await unlink(temp).catch(()=>{});}
}
export async function loadCatalog({base,mediaRoot,catalogPath,originalUrl,originalOptions={},snapshot={},cacheDir}) {
  const warnings=[]; let raw=[];
  let upstream={state:'disabled',count:0};
  try { raw=extractEntries(JSON.parse(await readFile(catalogPath,'utf8'))); }
  catch(e) { if(e.code!=='ENOENT') warnings.push('No se pudo leer el catálogo configurado.'); }
  if(originalUrl) {
    const file=cacheDir&&originalOptions.mode==='movie-v3'?path.join(cacheDir,'movie-v3.json'):null;
    const key=hash(JSON.stringify([originalUrl,originalOptions.mode,originalOptions.body,originalOptions.headersJson,originalOptions.maxPages]));
    const discard=async()=>{
      if(file)await unlink(file).catch(e=>{if(e.code!=='ENOENT')warnings.push('No se pudo borrar la copia de disco.');});
    };
    try {
      const sourceEntries=await fetchOriginal({url:originalUrl,...originalOptions});
      const valid=sourceEntries.filter(item=>normalize(item,base));
      if(!valid.length) throw Error('EMPTY');
      snapshot.key=key;
      snapshot.entries=valid;
      snapshot.time=Date.now();
      if(file)await saveMetadata(file,key,snapshot.time,valid).catch(async()=>{
        await discard();
        warnings.push('No se pudo guardar la copia de disco.');
      });
      raw.push(...valid);
      upstream={state:'fresh',count:valid.length,updatedAt:new Date(snapshot.time).toISOString()};
    } catch(e) {
      const denied=e.message==='AUTHORIZATION';
      if(denied){
        delete snapshot.entries;
        await discard();
      }else if(file&&!snapshot.entries){
        try{
          const saved=JSON.parse(await readFile(file,'utf8'));
          if(saved.key===key&&Number.isSafeInteger(saved.time)&&saved.time<=Date.now()&&
              Date.now()-saved.time<3600000&&Array.isArray(saved.entries)&&saved.entries.length){
            Object.assign(snapshot,{key,time:saved.time,entries:saved.entries});
          }else await discard();
        }catch(error){if(error.code!=='ENOENT')await discard();}
      }
      upstream={state:denied?'unauthorized':e.message==='EMPTY'?'empty':'failed',count:0};
      warnings.push(denied?'La API original requiere autorización válida.':
        e.message==='EMPTY'?'El catálogo original no devolvió títulos reconocibles.':'No se pudo conectar al catálogo original configurado.');
      if(!denied && snapshot.key===key && snapshot.entries && Date.now()-snapshot.time<3600000){
        raw.push(...snapshot.entries);
        upstream={...upstream,stale:true,count:snapshot.entries.length,updatedAt:new Date(snapshot.time).toISOString()};
        warnings.push('Se muestra la última copia disponible del catálogo.');
      }
    }
  }
  const configured=raw.map(x=>normalize(x,base)).filter(Boolean);
  const seen=new Set(configured.flatMap(i=>[...i.sources,...i.episodes.flatMap(e=>e.sources)].map(s=>s.url)));
  let local=[];
  try { local=(await scan(mediaRoot,mediaRoot,base)).filter(i=>!i.sources.some(s=>seen.has(s.url))); } catch { warnings.push('No se pudo explorar la carpeta multimedia.'); }
  const items=[...new Map([...configured,...local].map(i=>[i.id,i])).values()];
  return {items,warnings,upstream,source:upstream.count?'original-url':configured.length?'catalog-file':'local-media'};
}
