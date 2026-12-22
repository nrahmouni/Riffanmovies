// Standalone metadata adapter; no network access or credentials.
const text = v => typeof v === 'string' || typeof v === 'number' ? String(v).trim() : '';
const first = (...v) => v.map(text).find(Boolean) || '';
const list = v => Array.isArray(v) ? v : [];
export function normalizeMovieMetadata(raw) {
  if (!raw || typeof raw !== 'object') return null;
  const title = first(raw.vod_name, raw.title);
  const id = first(raw.videoId, raw.vod_id, raw.id);
  if (!title || !id) return null;
  return {id, title, year:first(raw.vod_year,raw.year), poster:first(raw.vod_pic,raw.poster),
    description:first(raw.videoDesc,raw.vod_blurb,raw.description),
    actors:first(raw.vod_actor), director:first(raw.vod_director), region:first(raw.vod_area),
    rating:first(raw.vod_douban_score), language:first(raw.vod_lang),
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
