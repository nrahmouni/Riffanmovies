// Standalone metadata adapter; no network access or credentials.
const text = v => typeof v === 'string' || typeof v === 'number' ? String(v).trim() : '';
const first = (...v) => v.map(text).find(Boolean) || '';
const list = v => Array.isArray(v) ? v : [];
export function normalizeMovieMetadata(raw) {
  if (!raw || typeof raw !== 'object') return null;
  const title = first(raw.vod_name, raw.title, raw.name);
  const id = first(raw.videoId, raw.vod_id, raw.id);
  if (!title || !id) return null;
  return {id, title, year:first(raw.vod_year,raw.year), poster:first(raw.vod_pic,raw.poster,raw.coverUrl),
    description:first(raw.videoDesc,raw.vod_blurb,raw.description,raw.simpleDesc),
    actors:first(raw.vod_actor,raw.actor), director:first(raw.vod_director,raw.director), region:first(raw.vod_area,raw.area),
    rating:first(raw.vod_douban_score), language:first(raw.vod_lang,raw.audio_language_tag),
    totalEpisodes:first(raw.vod_total), serial:first(raw.vod_serial),
    completionStatus:first(raw.vod_isend), updateStatus:first(raw.vod_is_update),
    videoType:first(raw.videoType), seriesInfo:list(raw.series_info),
    audioOptions:list(raw.audio_type_option)};
}
export function normalizeMoviePage(raw) {
  if (!raw || typeof raw !== 'object' || !Array.isArray(raw.list)) throw new TypeError('Expected catalog page with list');
  const items = [...new Map(raw.list.map(normalizeMovieMetadata).filter(Boolean).map(x=>[x.id,x])).values()];
  const integer = v => Number.isSafeInteger(Number(v)) && Number(v)>=0 && v!==null && v!=='' ? Number(v) : null;
  return {items,page:integer(raw.pageNum),total:integer(raw.total),hasNext:typeof raw.isHasNextPage==='boolean'?raw.isHasNextPage:null};
}

 // Home structures observed in Movie 4.0.0 metadata models.
export function normalizeMovieHome(raw) {
  const sections = [];
  const add = (id,title,records) => {
    const items = [...new Map(list(records).map(normalizeMovieMetadata).filter(Boolean).map(x=>[x.id,x])).values()];
    if (items.length) sections.push({id:String(id),title,items});
  };
  if (!raw || typeof raw !== 'object') return sections;
  add('hot','Popular',raw.hotVideos);
  add('recommended','Recomendaciones',raw.recommandVideos);
  for (const [i,module] of (Array.isArray(raw)?raw:[raw]).entries()) {
    if (!module || typeof module !== 'object') continue;
    const id=first(module.moduleId,module.module_id,i);
    const title=first(module.moduleName,module.module_name,'Colección');
    add(id,title,module.videoList);
    for (const [j,block] of list(module.block_list).entries()) {
      if (!block || typeof block !== 'object') continue;
      add(id+':'+j,first(block.block_name,title),[...list(block.vod_list),block.vod_info]);
    }
  }
  return sections;
}

export function normalizeMovieCategories(raw) {
  return list(raw).filter(x=>x && typeof x==='object').map(x=>({
    id:first(x.id), name:first(x.name,x.typeName),
    tags:list(x.tagList).filter(x=>typeof x==='string')
  })).filter(x=>x.name);
}
export function normalizeMovieSeries(raw) {
  return list(raw).filter(x=>x && typeof x==='object').map(x=>({
    id:first(x.vod_id), title:first(x.series), selected:x.default===true
  })).filter(x=>x.id && x.title);
}
