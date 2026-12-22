const $ = id=>document.getElementById(id);
const read = (key, fallback)=>{try{return JSON.parse(localStorage.getItem('riffanmovies:'+key))??fallback;}catch{return fallback;}};
const save = (key,value)=>{try{localStorage.setItem('riffanmovies:'+key,JSON.stringify(value));}catch{}};
let items=[],view='home',favoriteIds=new Set(read('favorites',[])),history=read('history',{}),selected=null,episodeIndex=0,sourceIndex=0,lastSave=0,limit=60,selectedSeason=1,detailSeq=0,playSeq=0,hls=null,hlsLoader=null,playing=false,playAbort=null,detailAbort=null;
const video=$('player'),detail=$('detail'),watch=$('watch'),stage=$('watch-stage');
let watchActive=false,controlsTimer=null,scrubbing=false,seasonLoading=false,watchPointer=false;
const allSources=()=>selected?.episodes?.length?selected.episodes[episodeIndex]?.sources||[]:selected?.sources||[];
const key=()=>selected?selected.id+':'+(selected.episodes[episodeIndex]?.id||'main'):'';
const meta=i=>[i.kind==='series'?'Serie':'Película',year(i),i.genre,score(i)>0&&'★ '+i.rating].filter(Boolean).join(' · ');
function text(id,value){$(id).textContent=value||'';}
function picture(el,url){if(el.getAttribute('src')===url&&!el.hidden)return;el.hidden=!url;el.removeAttribute('src');if(url){el.onerror=()=>el.hidden=true;el.src=url;}}
let heroItems=[],heroIndex=0,loading=true,loadFailed=false;
let providers=[],externalResults=[],externalQuery='',searchSeq=0,searchAbort=null,searchTimer=null,failedProviders=[],activeProvider='';
const normalized=v=>String(v||'').normalize('NFD').replace(/[\u0300-\u036f]/g,'').toLocaleLowerCase('es');
const genresOf=i=>String(i.genre||'').split(/[,/|]/).map(g=>g.trim()).filter(Boolean);
const playable=i=>Boolean(i.remote?.canPlay||i.sources?.length||i.episodes?.length);
const score=i=>Number.parseFloat(String(i.rating||'').replace(',','.'))||0;
const year=i=>{const n=Number.parseInt(i.year,10);return n>=1888&&n<=new Date().getFullYear()+1?n:0;};
const newest=(a,b)=>year(b)-year(a)||score(b)-score(a);
const rated=(a,b)=>score(b)-score(a)||year(b)-year(a);
function favoriteButton(b,id,label=false){
  const saved=favoriteIds.has(id);
  b.classList.toggle('is-saved',saved);b.setAttribute('aria-pressed',String(saved));
  b.title=saved?'Quitar de mi lista':'Añadir a mi lista';b.setAttribute('aria-label',b.title);
  b.textContent=label?(saved?'✓ En mi lista':'+ Mi lista'):(saved?'✓':'+');
}
function updateFavorites(){
  document.querySelectorAll('[data-favorite-id]').forEach(b=>favoriteButton(b,b.dataset.favoriteId));
  if(heroItems[heroIndex])favoriteButton($('hero-favorite'),heroItems[heroIndex].id);
  if(selected)favoriteButton($('favorite'),selected.id,true);
}
function toggleFavorite(i){
  if(!i)return;
  favoriteIds.has(i.id)?favoriteIds.delete(i.id):favoriteIds.add(i.id);
  save('favorites',[...favoriteIds]);updateFavorites();
  if(view==='favorites')render();
}
function card(i,progress,wide=false){
  const a=document.createElement('article');a.className='card'+(wide?' landscape':'');
  const b=document.createElement('button');b.className='card-main';b.setAttribute('aria-label',(progress?'Continuar ':'Abrir ')+i.title);
  const p=document.createElement('div');p.className='poster';
  const f=document.createElement('span');f.className='poster-fallback';f.textContent=i.title;p.append(f);
  const artwork=(wide&&i.backdrop)||i.poster||i.backdrop;
  if(wide&&!i.backdrop&&i.poster)p.className+=' poster-only';
  if(artwork){const img=document.createElement('img');img.src=artwork;img.alt='';img.loading='lazy';img.decoding='async';img.onerror=()=>img.remove();p.append(img);}
  if(progress&&progress.duration>0){const t=document.createElement('div');t.className='progress-track';const v=document.createElement('progress');v.className='progress-value';v.max=progress.duration;v.value=progress.time;v.setAttribute('aria-label','Progreso de reproducción');t.append(v);p.append(t);}
  const title=document.createElement('span');title.className='card-title';title.textContent=i.title;
  const m=document.createElement('span');m.className='card-meta';m.textContent=[year(i),i.kind==='series'?'Serie':'Película',score(i)>0?'★ '+i.rating:''].filter(Boolean).join(' · ');
  b.append(p,title,m);b.onclick=()=>open(i,progress,Boolean(progress));
  const fav=document.createElement('button');fav.className='card-save';fav.dataset.favoriteId=i.id;favoriteButton(fav,i.id);fav.onclick=()=>toggleFavorite(i);
  a.append(b,fav);
  if(playable(i)){
    const playButton=document.createElement('button');playButton.className='card-play';playButton.setAttribute('aria-label',(progress?'Continuar ':'Reproducir ')+i.title);
    const triangle=document.createElement('span');triangle.className='play-icon';triangle.setAttribute('aria-hidden','true');playButton.append(triangle);
    playButton.onclick=()=>open(i,progress||latest(i),true);a.append(playButton);
  }
  return a;
}
function latest(i){return Object.values(history).filter(h=>h.id===i.id&&h.time>5&&(!h.duration||h.time<h.duration-15)).sort((a,b)=>b.updated-a.updated)[0];}
function selectHero(){
  const pool=items.filter(i=>i.backdrop&&playable(i)).sort((a,b)=>Number(b.featured)-Number(a.featured)||Number(Boolean(year(b)))-Number(Boolean(year(a)))||Number(b.backdrop!==b.poster)-Number(a.backdrop!==a.poster)||newest(a,b));
  const movies=pool.filter(i=>i.kind==='movie'),series=pool.filter(i=>i.kind==='series');
  heroItems=[];const titles=new Set();
  const add=i=>{if(!i||heroItems.length>=5)return;const title=normalized(i.title).trim();if(titles.has(title))return;titles.add(title);heroItems.push(i);};
  const queues=[movies,series];const offsets=[0,0];
  while(heroItems.length<5&&queues.some((q,n)=>offsets[n]<q.length)){
    for(let n=0;n<queues.length;n++){const q=queues[n];while(offsets[n]<q.length&&titles.has(normalized(q[offsets[n]].title).trim()))offsets[n]++;if(offsets[n]<q.length)add(q[offsets[n]++]);}
  }
  if(!heroItems.length)for(const i of items.filter(i=>i.poster&&playable(i)))add(i);
  if(!heroItems.length)add(items[0]);
  heroIndex=0;
}
function showHero(){
  const i=heroItems[heroIndex];$('hero').hidden=!i;if(!i)return;
  text('hero-collection','Selección destacada');text('hero-title',i.title);text('hero-meta',meta(i));text('hero-description',i.description);
  $('hero-description').hidden=!i.description;picture($('hero-image'),i.backdrop||i.poster);
  $('hero-play').disabled=!playable(i);$('hero-play').onclick=()=>open(i,latest(i),true);$('hero-info').onclick=()=>open(i,latest(i));
  $('hero-favorite').onclick=()=>toggleFavorite(i);favoriteButton($('hero-favorite'),i.id);
  $('hero-picker').hidden=heroItems.length<2;
  $('hero-dots').replaceChildren(...heroItems.map((item,n)=>{
    const b=document.createElement('button');b.className='hero-dot'+(n===heroIndex?' active':'');b.setAttribute('aria-label','Ver '+item.title);b.setAttribute('aria-pressed',String(n===heroIndex));
    const thumbnail=document.createElement('span');thumbnail.className='hero-thumb';
    if(item.backdrop||item.poster){const img=document.createElement('img');img.src=item.backdrop||item.poster;img.alt='';img.loading='lazy';img.onerror=()=>img.remove();thumbnail.append(img);}
    const label=document.createElement('span');label.className='hero-thumb-label';label.textContent=item.title;
    b.append(thumbnail,label);b.onclick=()=>{heroIndex=n;showHero();$('hero-dots').children[n]?.focus();};return b;
  }));
}
function changeHero(delta){if(!heroItems.length)return;heroIndex=(heroIndex+delta+heroItems.length)%heroItems.length;showHero();}
function wireRailKeyboard(rail){
  rail.addEventListener('keydown',e=>{
    if(e.key!=='ArrowLeft'&&e.key!=='ArrowRight')return;
    const current=e.target.closest?.('.card');if(!current||!rail.contains(current))return;
    const next=e.key==='ArrowRight'?current.nextElementSibling:current.previousElementSibling;
    if(!next)return;
    const button=next.querySelector('.card-main');if(button){e.preventDefault();button.focus();}
  });
}
function updateRail(id){const rail=$(id);document.querySelectorAll('[data-rail]').forEach(b=>{if(b.dataset.rail===id)b.disabled=b.classList.contains('rail-back')?rail.scrollLeft<=3:rail.scrollLeft+rail.clientWidth>=rail.scrollWidth-3;});}
function shelf(section,id,list){
  $(section).hidden=!list.length;const rail=$(id);
  const left=rail.scrollLeft;rail.replaceChildren(...list.map(i=>Array.isArray(i)?card(i[0],i[1],true):card(i,null,true)));rail.scrollLeft=left;
  if(list.length)requestAnimationFrame(()=>updateRail(id));
}
// Build editorial collections from the real catalog, not static categories or sample titles.
function genreCollections(list){
  const byGenre=new Map();
  for(const item of list){if(!playable(item))continue;for(const genre of new Set(genresOf(item))){if(!byGenre.has(genre))byGenre.set(genre,[]);byGenre.get(genre).push(item);}}
  const groups=[...byGenre].filter(([,entries])=>entries.length>=6).sort((a,b)=>b[1].length-a[1].length||a[0].localeCompare(b[0],'es')).slice(0,6);
  const used=new Set();
  return groups.map(([genre,entries])=>{
    const ordered=entries.slice().sort((a,b)=>Number(Boolean(b.backdrop))-Number(Boolean(a.backdrop))||rated(a,b));
    const fresh=ordered.filter(i=>!used.has(i.id));
    const chosen=(fresh.length>=6?fresh:ordered).slice(0,14);chosen.forEach(i=>used.add(i.id));
    return {genre,items:chosen};
  });
}
let genreRenderedFor=null;
function browseGenre(genre){
  view='home';limit=60;cancelSearch();$('search').value='';$('genre').value=genre;$('sort').value='default';render();window.scrollTo({top:0,behavior:'instant'});
}
function renderGenres(){
  if(genreRenderedFor===items)return;
  genreRenderedFor=items;
  const sections=genreCollections(items).map(({genre,items:group})=>{
    const section=document.createElement('section');section.className='shelf';
    const head=document.createElement('div');head.className='section-head';
    const heading=document.createElement('h2');heading.textContent=genre;
    const actions=document.createElement('div');actions.className='section-actions';
    const more=document.createElement('button');more.className='see-all';more.textContent='Ver todos ›';more.setAttribute('aria-label','Ver todos los títulos de '+genre);more.onclick=()=>browseGenre(genre);
    const rail=document.createElement('div');rail.className='rail';rail.tabIndex=0;rail.setAttribute('aria-label',genre);
    const controls=document.createElement('div');controls.className='rail-controls';
    const back=document.createElement('button'),next=document.createElement('button');
    for(const [b,d] of [[back,-1],[next,1]]){b.className='arrow';b.textContent=d<0?'‹':'›';b.setAttribute('aria-label',(d<0?'Ver anteriores de ':'Ver siguientes de ')+genre);b.onclick=()=>rail.scrollBy({left:rail.clientWidth*.85*d,behavior:window.matchMedia('(prefers-reduced-motion: reduce)').matches?'instant':'smooth'});}
    const sync=()=>{back.disabled=rail.scrollLeft<=3;next.disabled=rail.scrollLeft+rail.clientWidth>=rail.scrollWidth-3;};
    rail.addEventListener('scroll',sync,{passive:true});wireRailKeyboard(rail);requestAnimationFrame(sync);
    controls.append(back,next);actions.append(more,controls);head.append(heading,actions);rail.append(...group.map(i=>card(i,null,true)));section.append(head,rail);return section;
  });
  $('genre-shelves').replaceChildren(...sections);
}
function relatedTitles(item){
  const genres=new Set(genresOf(item));
  if(!genres.size)return [];
  return items.filter(i=>i.id!==item.id&&genresOf(i).some(g=>genres.has(g))).map(i=>({item:i,weight:genresOf(i).filter(g=>genres.has(g)).length+(i.kind===item.kind?0.5:0)})).sort((a,b)=>b.weight-a.weight||rated(a.item,b.item)).slice(0,10).map(x=>x.item);
}
function render(){
  const q=normalized($('search').value.trim()),genre=$('genre').value,sort=$('sort').value;
  document.querySelectorAll('.nav').forEach(b=>{const active=b.dataset.view===view;b.classList.toggle('active',active);if(active)b.setAttribute('aria-current','page');else b.removeAttribute('aria-current');});
  const source=q&&q===externalQuery?[...new Map([...items,...externalResults].map(i=>[i.id,i])).values()]:items;
  const filtered=source.filter(i=>(view==='home'||(view==='favorites'?favoriteIds.has(i.id):i.kind===view))&&(!q||normalized([i.title,i.description,i.genre].join(' ')).includes(q))&&(!genre||genresOf(i).includes(genre)));
  if(sort==='recent')filtered.sort(newest);else if(sort==='rating')filtered.sort(rated);else if(sort==='title')filtered.sort((a,b)=>a.title.localeCompare(b.title,'es',{sensitivity:'base'}));
  const home=!loading&&filtered.length>0&&view==='home'&&!q&&!genre&&sort==='default';
  $('loading').hidden=!loading;$('hero').hidden=true;$('continue-section').hidden=true;$('home-shelves').hidden=!home;$('catalog-section').hidden=loading||(!source.length);$('empty').hidden=loading||Boolean(filtered.length);
  if(loading)return;
  if(!filtered.length){
    text('empty-title',loadFailed&&!source.length?'No se pudo cargar el catálogo':!source.length?'Tu catálogo todavía no está conectado':view==='favorites'&&!q&&!genre?'Tu lista está vacía':'Sin resultados');
    text('empty-description',!source.length?(providers.length?'Vuelve a intentarlo para conectar con tu catálogo.':'Configura los proveedores independientes en el servidor.'):view==='favorites'&&!q&&!genre?'Guarda los títulos que te interesan con el botón +.':'Prueba otra búsqueda o selecciona otro género.');
    $('retry').hidden=Boolean(source.length);
  }
  if(home){
    showHero();
    const progressById=new Map();
    for(const h of Object.values(history)){if(h.time>5&&(!h.duration||h.time<h.duration-15)&&(!progressById.has(h.id)||h.updated>progressById.get(h.id).updated))progressById.set(h.id,h);}
    const continued=items.filter(i=>progressById.has(i.id)).map(i=>[i,progressById.get(i.id)]).sort((a,b)=>b[1].updated-a[1].updated).slice(0,20);
    shelf('continue-section','continue',continued);
    shelf('movie-shelf','movies-rail',items.filter(i=>i.kind==='movie').sort(newest).slice(0,16));
    shelf('series-shelf','series-rail',items.filter(i=>i.kind==='series').sort(newest).slice(0,16));
    shelf('rated-shelf','rated-rail',items.filter(i=>score(i)>0).sort(rated).slice(0,16));
    renderGenres();
  }
  text('heading',q?'Resultados':({home:'Explorar catálogo',movie:'Películas',series:'Series',favorites:'Mi lista'}[view]));
  text('result-count',filtered.length.toLocaleString('es-ES')+(filtered.length===1?' título':' títulos'));
  $('catalog').replaceChildren(...filtered.slice(0,limit).map(i=>card(i)));$('more').hidden=filtered.length<=limit;
}
let catalogAbort=null;
async function load(){
  catalogAbort?.abort();catalogAbort=new AbortController();
  const signal=catalogAbort.signal;
  loading=true;loadFailed=false;text('status','Cargando catálogo…');render();
  try{
    let response=null;
    for(let attempt=0;attempt<2;attempt++){
      response=await fetch('./api/catalog',{cache:'no-store',signal});
      if(response.ok||response.status<500)break;
      if(attempt===0)await new Promise(r=>setTimeout(r,350));
    }
    if(!response||!response.ok)throw Error('HTTP '+(response?.status||0));
    const data=await response.json();if(signal.aborted)return;
    items=data.items||[];providers=data.providers||[];
    const genres=[...new Set(items.flatMap(genresOf))].sort((a,b)=>a.localeCompare(b,'es'));
    const previous=$('genre').value;$('genre').replaceChildren(new Option('Todos los géneros',''),...genres.map(g=>new Option(g,g)));if(genres.includes(previous))$('genre').value=previous;
    selectHero();text('status',(data.warnings||[]).join(' · '));
  }catch(err){if(err?.name==='AbortError')return;loadFailed=true;text('status',items.length?'No se pudo actualizar. Mostrando el último catálogo.':'');}
  finally{if(!signal.aborted){loading=false;render();if($('search').value.trim().length>=2)scheduleSearch();}}
}
function cancelSearch(){clearTimeout(searchTimer);searchAbort?.abort();searchSeq++;externalResults=[];externalQuery='';}
function scheduleSearch(){
  cancelSearch();render();
  const q=$('search').value.trim(),seq=searchSeq;
  if(q.length<2||q.length>120||!providers.some(p=>p.search))return;
  searchTimer=setTimeout(async()=>{
    searchAbort=new AbortController();
    try{
      const response=await fetch('./api/search?'+new URLSearchParams({q}),{signal:searchAbort.signal,cache:'no-store'});
      if(!response.ok)return;
      const data=await response.json();if(seq!==searchSeq||$('search').value.trim()!==q)return;
      externalResults=data.items||[];externalQuery=normalized(q);render();
    }catch{}
  },300);
}
function updateSources(){
  const sources=allSources();$('source').replaceChildren(...sources.map((s,i)=>new Option([s.name,s.language].filter(Boolean).join(' · '),String(i))));
  sourceIndex=0;$('source-controls').hidden=sources.length<=1;
  const remote=selected?.remote;
  const previousProvider=$('provider').value;
  const available=remote?providers.filter(p=>p.playback):[];
  const providerOptions=[new Option('Automático','auto'),...available.map(p=>new Option(p.name,p.id))];
  $('provider').replaceChildren(...providerOptions);
  $('provider').value=providerOptions.some(o=>o.value===previousProvider)?previousProvider:'auto';
  $('provider-controls').hidden=!remote||!available.length;
  const canPlay=remote?remote.canPlay&&(selected.kind!=='series'||!!selected.episodes.length):sources.length>0;
  $('play').disabled=!canPlay;$('language-controls').hidden=!remote;
  text('detail-status',canPlay?'':'Este título no tiene vídeo disponible.');
}
function renderEpisodes(){
  $('episode-controls').hidden=!selected?.episodes?.length;
  $('episode').replaceChildren(...(selected?.episodes||[]).map((e,n)=>new Option('T'+e.season+' · '+e.title,String(n))));
  $('episode').value=String(episodeIndex);
}
async function loadSeason(season,progress,start=false){
  if(!selected?.remote||selected.kind!=='series')return;
  detailAbort?.abort();detailAbort=new AbortController();const seq=++detailSeq;const id=selected.id;
  seasonLoading=true;$('play').disabled=true;text('detail-status','Cargando episodios…');$('episode-controls').hidden=true;
  if(start&&watch.open){playerLoading(true,'Cargando episodios…');$('watch-prev').disabled=true;$('watch-next').disabled=true;}
  try {
    const response=await fetch('./api/series?'+new URLSearchParams({id,season:String(season)}),{signal:detailAbort.signal,cache:'no-store'});
    const data=await response.json();if(!response.ok)throw Error(data.error||'No se pudieron cargar los episodios.');
    if(seq!==detailSeq||selected?.id!==id||!detail.open)return;
    seasonLoading=false;const seasons=data.seasons||[];selectedSeason=data.activeSeason||season;
    $('season-controls').hidden=!seasons.length;
    $('season').replaceChildren(...seasons.map(x=>new Option(x.name||'Temporada '+x.number,String(x.number))));$('season').value=String(selectedSeason);
    selected.episodes=data.episodes||[];episodeIndex=0;
    if(progress?.episode){const idx=selected.episodes.findIndex(e=>e.id===progress.episode);if(idx>=0)episodeIndex=idx;}
    renderEpisodes();updateSources();
    updateWatchEpisode();
    if(start&&watch.open){if(!$('play').disabled)play();else playerError('No hay episodios disponibles para esta temporada.');}
  }catch(e){if(e.name!=='AbortError'&&seq===detailSeq&&selected?.id===id){seasonLoading=false;selected.episodes=[];renderEpisodes();$('play').disabled=true;text('detail-status',e.message||'No se pudieron cargar los episodios.');if(start&&watch.open)playerError(e.message||'No se pudieron cargar los episodios.');}}
}
async function open(i,progress,start=false){
  stop();detailAbort?.abort();detailSeq++;seasonLoading=false;failedProviders=[];activeProvider='';$('provider').value='auto';selected={...i,episodes:[...i.episodes]};episodeIndex=0;sourceIndex=0;selectedSeason=progress?.season||1;
  if(progress&&i.episodes.length){let n=i.episodes.findIndex(e=>e.id===progress.episode);if(n>=0)episodeIndex=n;}
  if(!detail.open)detail.showModal();text('detail-title',i.title);text('detail-meta',meta(i));text('detail-description',i.description);picture($('detail-poster'),i.poster);picture($('detail-backdrop'),i.backdrop||i.poster);detail.scrollTop=0;
  $('season-controls').hidden=true;$('season').replaceChildren();renderEpisodes();updateSources();favoriteButton($('favorite'),i.id,true);
  shelf('related-section','related-rail',relatedTitles(i));
  if(i.remote&&i.kind==='series'){if(start&&playable(i)){showWatch();playerLoading(true,'Cargando episodios…');}await loadSeason(selectedSeason,progress,start);return;}
  if(start&&!$('play').disabled)play();
}
function persist(){
  if(!selected||!playing||!Number.isFinite(video.currentTime)||video.currentTime<1)return;
  history[key()]={id:selected.id,episode:selected.episodes[episodeIndex]?.id||'',season:selected.episodes[episodeIndex]?.season||1,time:video.currentTime,duration:Number.isFinite(video.duration)?video.duration:0,updated:Date.now()};
  save('history',history);
}
function formatTime(seconds){
  if(!Number.isFinite(seconds)||seconds<0)return '--:--';
  const n=Math.floor(seconds),h=Math.floor(n/3600),m=Math.floor(n%3600/60),r=n%60;
  return (h?h+':'+String(m).padStart(2,'0'):String(m))+':'+String(r).padStart(2,'0');
}
function updateWatchEpisode(){
  if(!selected)return;
  const ep=selected.episodes[episodeIndex];
  text('player-title',selected.title);text('player-subtitle',ep?'Temporada '+ep.season+' · '+ep.title:selected.kind==='series'?'Temporada '+selectedSeason:meta(selected));
  const series=selected.kind==='series';
  $('watch-episodes').hidden=!series;
  $('watch-prev').disabled=!series||episodeIndex<=0;
  $('watch-next').disabled=!series||(!selected.episodes[episodeIndex+1]&&!nextSeason());
  $('watch-options').hidden=!(series||selected.remote||allSources().length>1);
}
function nextSeason(){
  if(!selected?.remote)return null;
  const seasons=Array.from($('season').options||[]).map(o=>Number(o.value)).filter(n=>Number.isFinite(n)&&n>selectedSeason).sort((a,b)=>a-b);
  return seasons[0]||null;
}
function showWatch(){
  if(!selected)return;
  if(!watch.open){$('watch-options-slot').append($('playback-options'));watchActive=true;watch.showModal();watch.scrollTop=0;$('watch-back').focus();}
  updateWatchEpisode();
  if(selected.backdrop||selected.poster)video.poster=selected.backdrop||selected.poster;else video.removeAttribute('poster');
  showControls();
}
function finishWatch(){
  if(!watchActive)return;
  watchActive=false;stop();$('detail-controls-slot').append($('playback-options'));
  if(document.fullscreenElement===stage)document.exitFullscreen?.().catch(()=>{});
  if(detail.open){$('play').disabled=seasonLoading||!(selected?.remote?selected.remote.canPlay&&(selected.kind!=='series'||selected.episodes.length):allSources().length);$('play').focus();}
}
function closeWatch(){if(watch.open)watch.close();finishWatch();}
function clearControlsTimer(){if(controlsTimer!==null){clearTimeout(controlsTimer);controlsTimer=null;}}
function showControls(){
  clearControlsTimer();stage.classList.toggle('controls-hidden',false);
  if(watch.open&&playing&&!video.paused&&!scrubbing&&$('player-loading').hidden&&$('player-failure').hidden){
    controlsTimer=setTimeout(()=>{if(watch.open&&!video.paused&&!scrubbing&&$('player-loading').hidden&&$('player-failure').hidden&&(watchPointer||!$('watch-controls').contains(document.activeElement)))stage.classList.toggle('controls-hidden',true);},3800);
  }
}
function syncTransport(){
  const ready=playing,paused=video.paused!==false,failed=!$('player-failure').hidden,loadingVideo=!$('player-loading').hidden;
  $('watch-toggle').disabled=!ready||failed;$('watch-toggle').setAttribute('aria-label',paused?'Reproducir':'Pausar');$('watch-toggle').setAttribute('aria-pressed',String(!paused&&ready));
  $('watch-center-play').hidden=!ready||!paused||loadingVideo||failed;
  const duration=Number.isFinite(video.duration)&&video.duration>0&&ready;
  $('watch-seek').disabled=!duration;$('watch-rewind').disabled=!duration;$('watch-forward').disabled=!duration;
  $('watch-seek').max=duration?String(video.duration):'1';
  if(!scrubbing)$('watch-seek').value=duration?String(Math.min(video.duration,Number(video.currentTime)||0)):'0';
  if(!scrubbing)text('watch-elapsed',formatTime(Number(video.currentTime)||0));
  text('watch-duration',duration?formatTime(video.duration):'--:--');
  $('watch-seek').setAttribute('aria-valuetext',formatTime(Number($('watch-seek').value)));
  const muted=Boolean(video.muted||video.volume===0);
  $('watch-mute').setAttribute('aria-pressed',String(muted));$('watch-mute').setAttribute('aria-label',muted?'Activar sonido':'Silenciar');
  $('watch-volume').value=String(video.muted?0:(Number.isFinite(video.volume)?video.volume:1));
}
function stop(){
  persist();playSeq++;playAbort?.abort();playing=false;clearControlsTimer();scrubbing=false;video.pause();if(hls){hls.destroy();hls=null;}
  video.removeAttribute('src');video.load();$('player-loading').hidden=true;$('player-failure').hidden=true;text('player-error','');text('watch-elapsed','0:00');syncTransport();stage.classList.toggle('controls-hidden',false);
}
function playerLoading(active,message='Conectando vídeo…'){$('player-loading').hidden=!active;if(active){text('player-loading-text',message);$('player-failure').hidden=true;}syncTransport();showControls();}
function playerError(message){if(activeProvider&&!failedProviders.includes(activeProvider))failedProviders.push(activeProvider);$('player-loading').hidden=true;text('player-error',message);$('player-failure').hidden=false;syncTransport();showControls();}
function requestPlay(){
  const seq=playSeq;try{const task=video.play();if(task?.catch)task.catch(()=>{if(seq===playSeq&&watch.open&&playing){playerLoading(false);syncTransport();showControls();}});}catch{playerLoading(false);}
}
function togglePlayback(){if(!playing)return;if(video.paused)requestPlay();else video.pause();showControls();}
function seekBy(delta){if(Number.isFinite(video.duration)&&video.duration>0&&playing){video.currentTime=Math.max(0,Math.min(video.duration,video.currentTime+delta));syncTransport();showControls();}}
async function toggleFullscreen(){
  try{
    if(document.fullscreenElement){await document.exitFullscreen();return;}
    if(stage.requestFullscreen){await stage.requestFullscreen();return;}
    if(video.webkitEnterFullscreen){video.controls=true;video.webkitEnterFullscreen();return;}
  }catch{if(video.webkitEnterFullscreen){try{video.controls=true;video.webkitEnterFullscreen();}catch{video.controls=false;}}}
}
function switchEpisode(delta){
  if(!selected?.episodes?.length)return;
  const index=episodeIndex+delta;
  if(index>=0&&index<selected.episodes.length){stop();episodeIndex=index;renderEpisodes();updateSources();play();}
  else if(delta>0&&nextSeason()){stop();selectedSeason=nextSeason();loadSeason(selectedSeason,null,true);}
}
function ensureHls(){
  if(window.Hls)return Promise.resolve(window.Hls);
  if(!hlsLoader)hlsLoader=new Promise((resolve,reject)=>{
    const script=document.createElement('script');script.src='./vendor/hls.min.js';script.async=true;
    script.onload=()=>window.Hls?resolve(window.Hls):reject(Error('HLS no disponible'));
    script.onerror=()=>reject(Error('HLS no disponible'));document.head.append(script);
  }).catch(e=>{hlsLoader=null;throw e;});
  return hlsLoader;
}
async function play(retry=false){
  if(!selected||seasonLoading)return;
  const item=selected,ep=selected.episodes[episodeIndex],local=allSources()[sourceIndex];
  if(!item.remote&&!local)return;
  retry=retry===true;
  if(!retry)failedProviders=[];
  activeProvider='';$('watch-source-label').hidden=true;text('watch-source-label','');
  stop();showWatch();const seq=playSeq;playAbort=new AbortController();playerLoading(true);
  const remote=item.remote;
  let s=local;
  if(remote){
    $('play').disabled=true;
    try{
      const q=new URLSearchParams({id:item.id,language:$('language').value,provider:$('provider').value||'auto'});
      if(retry){q.set('retry','1');if(q.get('provider')==='auto'&&failedProviders.length)q.set('skip',failedProviders.join(','));}
      if(item.kind==='series'){if(!ep)throw Error('Selecciona un episodio.');q.set('season',String(ep.season));q.set('episode',String(ep.number));}
      const response=await fetch('./api/play?'+q,{signal:playAbort.signal,cache:'no-store'});
      const data=await response.json();if(!response.ok)throw Error(data.error||'No hay una señal disponible.');
      if(seq!==playSeq||selected?.id!==item.id||!watch.open)return;s=data;activeProvider=data.provider||'';if(data.name){text('watch-source-label','Fuente: '+data.name);$('watch-source-label').hidden=false;}
    }catch(e){if(e.name!=='AbortError'&&seq===playSeq)playerError(e.message||'No hay una señal disponible.');return;}
    finally{if(seq===playSeq)$('play').disabled=false;}
  }
  if(seq!==playSeq||!watch.open)return;if(!s?.url){playerError('No hay una fuente disponible.');return;}
  text('player-error','');const seek=history[key()]?.time;
  video.addEventListener('loadedmetadata',()=>{if(seq===playSeq&&seek&&seek<video.duration-10)video.currentTime=seek;},{once:true});
  if(s.mime==='application/vnd.apple.mpegurl'&&!video.canPlayType(s.mime)&&!video.canPlayType('application/x-mpegURL')){
    try{
      const Hls=await ensureHls();if(seq!==playSeq||!watch.open)return;
      if(!Hls.isSupported())throw Error('Este navegador no es compatible con HLS.');
      hls=new Hls({enableWorker:false,maxBufferLength:30,backBufferLength:30});
      const engine=hls;let networkRetries=0,mediaRetries=0;
      hls.attachMedia(video);hls.loadSource(s.url);playing=true;
      hls.on(Hls.Events.MANIFEST_PARSED,()=>{if(seq===playSeq)requestPlay();});
      hls.on(Hls.Events.ERROR,(_,data)=>{
        if(!data.fatal||seq!==playSeq||hls!==engine||!watch.open)return;
        if(data.type===Hls.ErrorTypes?.NETWORK_ERROR&&networkRetries++<2&&typeof engine.startLoad==='function'){
          playerLoading(true,'Reconectando vídeo…');engine.startLoad();return;
        }
        if(data.type===Hls.ErrorTypes?.MEDIA_ERROR&&mediaRetries++<1&&typeof engine.recoverMediaError==='function'){
          playerLoading(true,'Recuperando vídeo…');engine.recoverMediaError();return;
        }
        playerError('No se pudo reproducir la señal HLS.');
      });
    }catch(e){if(seq===playSeq)playerError(e.message||'No se pudo iniciar HLS.');}
    return;
  }
  video.src=s.url;playing=true;syncTransport();requestPlay();
}
video.controls=false;
video.addEventListener('timeupdate',()=>{syncTransport();if(Date.now()-lastSave>3000){lastSave=Date.now();persist();}});
video.addEventListener('durationchange',syncTransport);
video.addEventListener('loadedmetadata',syncTransport);
video.addEventListener('error',()=>{if(playing&&watch.open)playerError('No se pudo reproducir esta fuente. Elige otra fuente o vuelve a intentarlo.');});
$('season').onchange=()=>{stop();selectedSeason=Number($('season').value);loadSeason(selectedSeason,null,watch.open);};
$('episode').onchange=()=>{stop();episodeIndex=Number($('episode').value);updateSources();if(watch.open)play();};
$('source').onchange=()=>{stop();sourceIndex=Number($('source').value);play();};
$('language').onchange=()=>{if(watch.open&&selected&&!seasonLoading&&(!selected.remote||selected.kind!=='series'||selected.episodes.length)){stop();play();}};
$('provider').onchange=()=>{failedProviders=[];if(watch.open&&selected&&!seasonLoading)play();};
$('play').onclick=()=>play();
$('player-retry').onclick=()=>{if(selected?.remote&&selected.kind==='series'&&!selected.episodes.length)loadSeason(selectedSeason,null,true);else play(true);};
video.addEventListener('loadeddata',()=>{if(playing&&watch.open)playerLoading(false);});
video.addEventListener('playing',()=>{if(playing&&watch.open){$('player-failure').hidden=true;text('player-error','');playerLoading(false);}});
video.addEventListener('waiting',()=>{if(playing&&watch.open&&!video.paused&&video.readyState<3&&$('player-failure').hidden)playerLoading(true,'Cargando vídeo…');});
video.addEventListener('pause',()=>{if(playing&&watch.open){if(video.readyState>=2)playerLoading(false);else syncTransport();persist();}});
video.addEventListener('ended',()=>{persist();syncTransport();showControls();});
video.addEventListener('volumechange',syncTransport);
video.addEventListener('webkitendfullscreen',()=>{video.controls=false;});
$('watch-back').onclick=closeWatch;watch.addEventListener('close',()=>{if(!watch.open)finishWatch();});
$('watch-toggle').onclick=togglePlayback;$('watch-center-play').onclick=togglePlayback;
$('watch-rewind').onclick=()=>seekBy(-10);$('watch-forward').onclick=()=>seekBy(10);
$('watch-prev').onclick=()=>switchEpisode(-1);$('watch-next').onclick=()=>switchEpisode(1);
$('watch-seek').oninput=()=>{scrubbing=true;text('watch-elapsed',formatTime(Number($('watch-seek').value)));$('watch-seek').setAttribute('aria-valuetext',formatTime(Number($('watch-seek').value)));showControls();};
$('watch-seek').onchange=()=>{if(playing&&Number.isFinite(video.duration))video.currentTime=Math.max(0,Math.min(video.duration,Number($('watch-seek').value)));scrubbing=false;syncTransport();showControls();};
$('watch-seek').addEventListener('pointercancel',()=>{scrubbing=false;syncTransport();showControls();});
$('watch-mute').onclick=()=>{if(video.muted||video.volume===0){if(video.volume===0)video.volume=.7;video.muted=false;}else video.muted=true;syncTransport();};
$('watch-volume').oninput=()=>{video.volume=Number($('watch-volume').value);video.muted=video.volume===0;syncTransport();};
$('watch-fullscreen').onclick=toggleFullscreen;$('watch-fullscreen').hidden=!(stage.requestFullscreen||video.webkitEnterFullscreen);
document.addEventListener('fullscreenchange',()=>{$('watch-fullscreen').setAttribute('aria-label',document.fullscreenElement?'Salir de pantalla completa':'Pantalla completa');showControls();});
stage.addEventListener('pointermove',showControls,{passive:true});stage.addEventListener('pointerdown',()=>{watchPointer=true;showControls();},{passive:true});stage.addEventListener('focusin',showControls);
video.onclick=()=>{if(playing&&video.paused)togglePlayback();else showControls();};
watch.addEventListener('keydown',e=>{watchPointer=false;showControls();if(/^(INPUT|SELECT|BUTTON)$/.test(e.target.tagName)||e.altKey||e.ctrlKey||e.metaKey)return;const k=e.key.toLowerCase();if(k===' '||k==='k'){e.preventDefault();togglePlayback();}else if(k==='arrowleft'){e.preventDefault();seekBy(-10);}else if(k==='arrowright'){e.preventDefault();seekBy(10);}else if(k==='m')$('watch-mute').click();else if(k==='f')toggleFullscreen();});
$('favorite').onclick=()=>toggleFavorite(selected);
$('close-detail').onclick=()=>detail.close();detail.addEventListener('close',()=>{closeWatch();stop();detailAbort?.abort();detailSeq++;selected=null;render();});
detail.addEventListener('click',e=>{if(e.target===detail)detail.close();});
function setView(next){view=next;limit=60;cancelSearch();$('search').value='';$('genre').value='';$('sort').value='default';render();window.scrollTo({top:0,behavior:'instant'});}
document.querySelectorAll('.nav').forEach(b=>b.onclick=()=>setView(b.dataset.view));
document.querySelectorAll('[data-browse]').forEach(b=>b.onclick=()=>setView(b.dataset.browse));
document.querySelectorAll('[data-rail]').forEach(b=>b.onclick=()=>{const r=$(b.dataset.rail);r.scrollBy({left:r.clientWidth*.82*(b.classList.contains('rail-back')?-1:1),behavior:window.matchMedia('(prefers-reduced-motion: reduce)').matches?'instant':'smooth'});});
document.querySelectorAll('.rail').forEach(r=>{r.addEventListener('scroll',()=>updateRail(r.id),{passive:true});wireRailKeyboard(r);});
window.addEventListener('resize',()=>document.querySelectorAll('.rail').forEach(r=>updateRail(r.id)),{passive:true});
$('hero-prev').onclick=()=>changeHero(-1);$('hero-next').onclick=()=>changeHero(1);
let heroTouch=null;
$('hero').addEventListener('touchstart',e=>{const t=e.touches[0];heroTouch=t?[t.clientX,t.clientY]:null;},{passive:true});
$('hero').addEventListener('touchend',e=>{if(!heroTouch)return;const t=e.changedTouches[0];if(t){const dx=t.clientX-heroTouch[0],dy=t.clientY-heroTouch[1];if(Math.abs(dx)>65&&Math.abs(dx)>Math.abs(dy)*1.5)changeHero(dx<0?1:-1);}heroTouch=null;},{passive:true});
$('hero').addEventListener('touchcancel',()=>heroTouch=null,{passive:true});
$('search').oninput=()=>{limit=60;scheduleSearch();};$('genre').onchange=()=>{limit=60;render();};$('sort').onchange=()=>{limit=60;render();};
$('more').onclick=()=>{limit+=60;render();};$('retry').onclick=load;window.addEventListener('pagehide',persist);
load();
