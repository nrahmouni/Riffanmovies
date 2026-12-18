const $ = id=>document.getElementById(id);
const read = (key, fallback)=>{try{return JSON.parse(localStorage.getItem('riffanmovies:'+key))??fallback;}catch{return fallback;}};
const save = (key,value)=>{try{localStorage.setItem('riffanmovies:'+key,JSON.stringify(value));}catch{}};
let items=[],view='home',favoriteIds=new Set(read('favorites',[])),history=read('history',{}),selected=null,episodeIndex=0,sourceIndex=0,lastSave=0,limit=60,selectedSeason=1,detailSeq=0,playSeq=0,hls=null,hlsLoader=null,playing=false,playAbort=null,detailAbort=null;
const video=$('player'),detail=$('detail');
const allSources=()=>selected?.episodes?.length?selected.episodes[episodeIndex]?.sources||[]:selected?.sources||[];
const key=()=>selected?selected.id+':'+(selected.episodes[episodeIndex]?.id||'main'):'';
const meta=i=>[i.kind==='series'?'Serie':'Película',i.year,i.genre,i.rating&&'★ '+i.rating].filter(Boolean).join(' · ');
function text(id,value){$(id).textContent=value||'';}
function picture(el,url){el.hidden=!url;el.removeAttribute('src');if(url){el.src=url;el.onerror=()=>el.hidden=true;}}
function card(i,progress){
  const b=document.createElement('button');b.className='card';b.setAttribute('aria-label','Abrir '+i.title);
  const p=document.createElement('div');p.className='poster';const f=document.createElement('span');f.className='poster-fallback';f.textContent='R';p.append(f);
  if(i.poster){const img=document.createElement('img');img.src=i.poster;img.alt='';img.loading='lazy';img.onerror=()=>img.remove();p.append(img);}
  if(progress&&progress.duration>0){const t=document.createElement('div');t.className='progress-track';const v=document.createElement('progress');v.className='progress-value';v.max=progress.duration;v.value=progress.time;t.append(v);p.append(t);}
  const title=document.createElement('span');title.className='card-title';title.textContent=i.title;
  const m=document.createElement('span');m.className='card-meta';m.textContent=[i.year,i.kind==='series'?'Serie':'Película'].filter(Boolean).join(' · ');
  b.append(p,title,m);b.onclick=()=>open(i,progress);return b;
}
function latest(i){return Object.values(history).filter(h=>h.id===i.id&&h.time>5&&(!h.duration||h.time<h.duration-15)).sort((a,b)=>b.updated-a.updated)[0];}
function render(){
  const q=$('search').value.trim().toLocaleLowerCase('es'),genre=$('genre').value;
  document.querySelectorAll('.nav').forEach(b=>b.classList.toggle('active',b.dataset.view===view));
  const filtered=items.filter(i=>(view==='home'||(view==='favorites'?favoriteIds.has(i.id):i.kind===view))&&(!q||[i.title,i.description,i.genre].join(' ').toLocaleLowerCase('es').includes(q))&&(!genre||i.genre.split(/[,/|]/).map(g=>g.trim()).includes(genre)));
  $('hero').hidden=true;$('continue-section').hidden=true;$('catalog-section').hidden=!filtered.length;$('empty').hidden=!!filtered.length;
  if(!filtered.length){text('empty-title',items.length?'No hay títulos aquí':'Tu catálogo todavía no está conectado');text('empty-description',items.length?'Prueba otra búsqueda o selecciona otra categoría.':'Conecta el catálogo original o añade vídeos a la biblioteca del servidor.');$('retry').hidden=!!items.length;return;}
  if(view==='home'&&!q&&!genre){
    const recommended=filtered.find(i=>i.featured)||filtered.find(i=>i.backdrop)||filtered[0];
    $('hero').hidden=false;text('hero-title',recommended.title);text('hero-meta',meta(recommended));text('hero-description',recommended.description);
    picture($('hero-image'),recommended.backdrop||recommended.poster);$('hero-play').disabled=!recommended.remote?.canPlay&&!recommended.sources.length&&!recommended.episodes.length;
    $('hero-play').onclick=()=>open(recommended,latest(recommended),true);$('hero-info').onclick=()=>open(recommended);
    const continued=items.map(i=>[i,latest(i)]).filter(x=>x[1]).sort((a,b)=>b[1].updated-a[1].updated);
    if(continued.length){$('continue-section').hidden=false;$('continue').replaceChildren(...continued.map(([i,h])=>card(i,h)));}
  }
  text('heading',q?'Resultados':({home:'Catálogo',movie:'Películas',series:'Series',favorites:'Mi lista'}[view]));
  $('catalog').replaceChildren(...filtered.slice(0,limit).map(i=>card(i)));$('more').hidden=filtered.length<=limit;
}
async function load(){
  text('status','Cargando catálogo…');
  try{const response=await fetch('./api/catalog',{cache:'no-store'});if(!response.ok)throw Error('HTTP '+response.status);const data=await response.json();items=data.items||[];
    const genres=[...new Set(items.flatMap(i=>i.genre.split(/[,/|]/).map(g=>g.trim()).filter(Boolean)))].sort();
    const previous=$('genre').value;$('genre').replaceChildren(new Option('Todos los géneros',''),...genres.map(g=>new Option(g,g)));if(genres.includes(previous))$('genre').value=previous;
    text('status',[data.counts?data.counts.movies+' películas · '+data.counts.series+' series':'',...(data.warnings||[])].filter(Boolean).join(' · '));
  }catch{items=[];text('status','No se pudo cargar el catálogo. Vuelve a intentarlo.');}
  render();
}
function updateSources(){
  const sources=allSources();$('source').replaceChildren(...sources.map((s,i)=>new Option([s.name,s.language].filter(Boolean).join(' · '),String(i))));
  sourceIndex=0;$('source-controls').hidden=sources.length<=1;
  const remote=selected?.remote;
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
  $('play').disabled=true;text('detail-status','Cargando episodios…');$('episode-controls').hidden=true;
  try {
    const response=await fetch('./api/series?'+new URLSearchParams({id,season:String(season)}),{signal:detailAbort.signal,cache:'no-store'});
    const data=await response.json();if(!response.ok)throw Error(data.error||'No se pudieron cargar los episodios.');
    if(seq!==detailSeq||selected?.id!==id||!detail.open)return;
    const seasons=data.seasons||[];selectedSeason=data.activeSeason||season;
    $('season-controls').hidden=!seasons.length;
    $('season').replaceChildren(...seasons.map(x=>new Option(x.name||'Temporada '+x.number,String(x.number))));$('season').value=String(selectedSeason);
    selected.episodes=data.episodes||[];episodeIndex=0;
    if(progress?.episode){const idx=selected.episodes.findIndex(e=>e.id===progress.episode);if(idx>=0)episodeIndex=idx;}
    renderEpisodes();updateSources();
    if(start&&!$('play').disabled)play();
  }catch(e){if(e.name!=='AbortError'&&seq===detailSeq&&selected?.id===id){selected.episodes=[];renderEpisodes();$('play').disabled=true;text('detail-status',e.message||'No se pudieron cargar los episodios.');}}
}
async function open(i,progress,start=false){
  stop();detailAbort?.abort();detailSeq++;selected={...i,episodes:[...i.episodes]};episodeIndex=0;sourceIndex=0;selectedSeason=progress?.season||1;
  if(progress&&i.episodes.length){let n=i.episodes.findIndex(e=>e.id===progress.episode);if(n>=0)episodeIndex=n;}
  $('detail').showModal();text('detail-title',i.title);text('detail-meta',meta(i));text('detail-description',i.description);picture($('detail-poster'),i.poster);
  $('season-controls').hidden=true;renderEpisodes();updateSources();text('favorite',favoriteIds.has(i.id)?'✓ En mi lista':'+ Mi lista');
  if(i.remote&&i.kind==='series'){await loadSeason(selectedSeason,progress,start);return;}
  if(start&&!$('play').disabled)play();
}
function persist(){
  if(!selected||!playing||!Number.isFinite(video.currentTime)||video.currentTime<1)return;
  history[key()]={id:selected.id,episode:selected.episodes[episodeIndex]?.id||'',season:selected.episodes[episodeIndex]?.season||1,time:video.currentTime,duration:Number.isFinite(video.duration)?video.duration:0,updated:Date.now()};
  save('history',history);
}
function stop(){
  persist();playSeq++;playAbort?.abort();playing=false;video.pause();if(hls){hls.destroy();hls=null;}
  video.removeAttribute('src');video.load();$('player-wrap').hidden=true;text('player-error','');
}
function ensureHls(){
  if(window.Hls)return Promise.resolve(window.Hls);
  if(!hlsLoader)hlsLoader=new Promise((resolve,reject)=>{
    const script=document.createElement('script');script.src='/vendor/hls.min.js';script.async=true;
    script.onload=()=>window.Hls?resolve(window.Hls):reject(Error('HLS no disponible'));
    script.onerror=()=>reject(Error('HLS no disponible'));document.head.append(script);
  }).catch(e=>{hlsLoader=null;throw e;});
  return hlsLoader;
}
async function play(){
  if(!selected)return;
  const item=selected,ep=selected.episodes[episodeIndex],local=allSources()[sourceIndex];
  if(!item.remote&&!local)return;
  stop();const seq=playSeq;playAbort=new AbortController();$('player-wrap').hidden=false;
  const remote=item.remote;
  let s=local;
  if(remote){
    text('player-error','Buscando una fuente de RiffanTV…');$('play').disabled=true;
    try{
      const q=new URLSearchParams({id:item.id,language:$('language').value});
      if(item.kind==='series'){if(!ep)throw Error('Selecciona un episodio.');q.set('season',String(ep.season));q.set('episode',String(ep.number));}
      const response=await fetch('./api/play?'+q,{signal:playAbort.signal,cache:'no-store'});
      const data=await response.json();if(!response.ok)throw Error(data.error||'No hay una señal disponible.');
      if(seq!==playSeq||selected?.id!==item.id||!detail.open)return;s=data;
    }catch(e){if(e.name!=='AbortError'&&seq===playSeq)text('player-error',e.message||'No hay una señal disponible.');return;}
    finally{if(seq===playSeq)$('play').disabled=false;}
  }
  if(seq!==playSeq||!s?.url||!detail.open)return;
  text('player-error','');const seek=history[key()]?.time;
  video.addEventListener('loadedmetadata',()=>{if(seq===playSeq&&seek&&seek<video.duration-10)video.currentTime=seek;},{once:true});
  if(s.mime==='application/vnd.apple.mpegurl'&&!video.canPlayType(s.mime)&&!video.canPlayType('application/x-mpegURL')){
    try{
      const Hls=await ensureHls();if(seq!==playSeq||!detail.open)return;
      if(!Hls.isSupported())throw Error('Este navegador no es compatible con HLS.');
      hls=new Hls({enableWorker:false});hls.attachMedia(video);hls.loadSource(s.url);playing=true;
      hls.on(Hls.Events.MANIFEST_PARSED,()=>{if(seq===playSeq)video.play().catch(()=>{});});
      hls.on(Hls.Events.ERROR,(_,data)=>{if(data.fatal&&seq===playSeq)text('player-error','No se pudo reproducir la señal HLS.');});
    }catch(e){if(seq===playSeq)text('player-error',e.message||'No se pudo iniciar HLS.');}
    return;
  }
  video.src=s.url;playing=true;video.play().catch(()=>{});
}
video.addEventListener('timeupdate',()=>{if(Date.now()-lastSave>3000){lastSave=Date.now();persist();}});
video.addEventListener('error',()=>{if(playing)text('player-error','No se pudo reproducir esta fuente. Comprueba el formato, la autorización y la disponibilidad o elige otra fuente.');});
$('season').onchange=()=>{stop();loadSeason(Number($('season').value));};
$('episode').onchange=()=>{stop();episodeIndex=Number($('episode').value);updateSources();};
$('source').onchange=()=>{stop();sourceIndex=Number($('source').value);play();};
$('language').onchange=()=>{if(playing){stop();play();}};
$('play').onclick=play;
$('favorite').onclick=()=>{if(!selected)return;favoriteIds.has(selected.id)?favoriteIds.delete(selected.id):favoriteIds.add(selected.id);save('favorites',[...favoriteIds]);text('favorite',favoriteIds.has(selected.id)?'✓ En mi lista':'+ Mi lista');};
$('close-detail').onclick=()=>detail.close();detail.addEventListener('close',()=>{stop();detailAbort?.abort();detailSeq++;selected=null;render();});
detail.addEventListener('click',e=>{if(e.target===detail)detail.close();});
document.querySelectorAll('.nav').forEach(b=>b.onclick=()=>{view=b.dataset.view;limit=60;$('search').value='';$('genre').value='';render();});
$('search').oninput=()=>{limit=60;render();};$('genre').onchange=()=>{limit=60;render();};$('more').onclick=()=>{limit+=60;render();};$('retry').onclick=load;window.addEventListener('pagehide',persist);
load();
