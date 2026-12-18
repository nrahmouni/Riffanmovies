import test from 'node:test';
import assert from 'node:assert/strict';
import {readFileSync} from 'node:fs';
import vm from 'node:vm';

const html=readFileSync(new URL('../public/index.html',import.meta.url),'utf8');
const code=readFileSync(new URL('../public/app.js',import.meta.url),'utf8');
test('UI IDs are unique and all static JS DOM references exist',()=>{
  const ids=[...html.matchAll(/\bid="([^"]+)"/g)].map(m=>m[1]);
  assert.equal(new Set(ids).size,ids.length);
  for(const [,id] of code.matchAll(/\$\('([^']+)'\)/g))assert.ok(ids.includes(id),id);
});

function fixture(){
  class Element{
    constructor(tag='div'){this.tag=tag;this.children=[];this.value='';this.textContent='';this.hidden=false;this.dataset={};this.attrs={};this.classes=new Set();this.classList={toggle:(c,v)=>v?this.classes.add(c):this.classes.delete(c),contains:c=>this.classes.has(c)};this.clientWidth=100;this.scrollWidth=300;this.scrollLeft=0;}
    append(...children){this.children.push(...children);}
    replaceChildren(...children){this.children=children;}
    setAttribute(k,v){this.attrs[k]=String(v);}
    getAttribute(k){return this.attrs[k]??null;}
    removeAttribute(k){delete this.attrs[k];}
    addEventListener(){}
    focus(){}
    pause(){}
    load(){}
    scrollIntoView(){}
    showModal(){this.open=true;}
  }
  const ids=Object.fromEntries([...html.matchAll(/\bid="([^"]+)"/g)].map(m=>[m[1],new Element()]));
  ids.sort.value='default';
  const navs=['home','movie','series','favorites'].map(view=>Object.assign(new Element('button'),{dataset:{view}}));
  const descendants=node=>[node,...node.children.flatMap(descendants)];
  const document={getElementById:id=>ids[id],createElement:tag=>new Element(tag),querySelectorAll:s=>s==='.nav'?navs:s==='[data-favorite-id]'?Object.values(ids).flatMap(descendants).filter(e=>e.dataset?.favoriteId):[]};
  const store=new Map();
  const context=vm.createContext({document,window:{addEventListener(){},scrollTo(){}},localStorage:{getItem:k=>store.get(k),setItem:(k,v)=>store.set(k,v)},Option:class extends Element{constructor(t,v){super('option');this.textContent=t;this.value=v;}},requestAnimationFrame:cb=>cb(),AbortController,URLSearchParams,console});
  vm.runInContext(code.replace(/\nload\(\);\s*$/,'\n'),context);
  const sample=(id,title,kind,year,rating,genre)=>({id,title,kind,year,rating,genre,poster:'/poster.jpg',backdrop:'/backdrop.jpg',description:'Sinopsis',remote:{canPlay:true},sources:[],episodes:[]});
  context.sample=[sample('a','Árbol','movie','2025','8.5','Drama'),sample('b','Luz','series','2024','9','Acción'),sample('c','Cielo','movie','2023','7','Drama')];
  const run=s=>vm.runInContext(s,context);
  run('items=sample;loading=false;selectHero();render()');
  return {ids,navs,run,store};
}
test('home features real items, rails, carousel, filters and accent-insensitive search',()=>{
  const {ids,run,navs}=fixture();
  assert.equal(ids.hero.hidden,false);
  assert.equal(ids['hero-title'].textContent,'Árbol');
  assert.equal(ids['movies-rail'].children.length,2);
  assert.equal(ids['series-rail'].children.length,1);
  assert.equal(ids['rated-rail'].children.length,3);
  ids['hero-next'].onclick();
  assert.equal(ids['hero-title'].textContent,'Luz');
  ids.search.value='arbol';ids.search.oninput();
  assert.equal(ids.hero.hidden,true);
  assert.equal(ids.catalog.children.length,1);
  assert.equal(ids['result-count'].textContent,'1 título');
  navs[1].onclick();assert.equal(ids.catalog.children.length,2);
  ids.sort.value='title';ids.sort.onchange();
  assert.equal(ids.catalog.children[0].children[0].attrs['aria-label'],'Abrir Árbol');
  ids.genre.value='Acción';ids.genre.onchange();
  assert.equal(ids.empty.hidden,false);
  assert.equal(ids['catalog-section'].hidden,false);
});
test('favorites persist and favorite view stays consistent',()=>{
  const {ids,navs,store}=fixture();
  ids['hero-favorite'].onclick();
  assert.deepEqual(JSON.parse(store.get('riffanmovies:favorites')),['a']);
  navs[3].onclick();
  assert.equal(ids.catalog.children.length,1);
  assert.equal(ids.catalog.children[0].children[1].attrs['aria-pressed'],'true');
  ids.catalog.children[0].children[1].onclick();
  assert.equal(ids.empty.hidden,false);
  assert.deepEqual(JSON.parse(store.get('riffanmovies:favorites')),[]);
});
test('history creates a continue-watching rail with progress',()=>{
  const {ids,run}=fixture();
  run("history={'a:main':{id:'a',time:120,duration:600,updated:1}};render()");
  assert.equal(ids['continue-section'].hidden,false);
  assert.equal(ids.continue.children.length,1);
  assert.equal(ids.continue.children[0].children[0].attrs['aria-label'],'Continuar Árbol');
});
test('widescreen rails use real backdrop and offer direct playback',()=>{
  const {ids}=fixture();
  const tile=ids['movies-rail'].children[0];
  assert.match(tile.className,/landscape/);
  assert.equal(tile.children[0].children[0].children[1].src,'/backdrop.jpg');
  assert.equal(tile.children[2].attrs['aria-label'],'Reproducir Árbol');
  assert.equal(typeof tile.children[2].onclick,'function');
  assert.equal(ids['hero-dots'].children[0].children[0].children[0].src,'/backdrop.jpg');
});
test('genre collections are based on actual available items and related titles share genres',()=>{
  const {run,ids}=fixture();
  const groups=run("genreCollections(Array.from({length:12},(_,i)=>({...sample[0],id:'g'+i,title:'Título '+i,genre:i<6?'Acción':'Drama'})))");
  assert.equal(groups.length,2);
  assert.equal(groups[0].items.length,6);
  assert.equal(groups[1].items.length,6);
  assert.equal(run("relatedTitles(sample[0]).map(x=>x.id).join(',')"),'c');
  run("items=Array.from({length:12},(_,i)=>({...sample[0],id:'g'+i,title:'Título '+i,genre:i<6?'Acción':'Drama'}));selectHero();render()");
  assert.equal(ids['genre-shelves'].children.length,2);
});
test('invalid upstream years do not rank as recent releases or appear as release metadata',()=>{
  const {run}=fixture();
  assert.equal(run("year({...sample[0],year:'2099'})"),0);
  assert.equal(run("meta({...sample[0],year:'2099'}).includes('2099')"),false);
  assert.equal(run("[{...sample[0],year:'2099'},sample[1]].sort(newest)[0].id"),'b');
});
test('featured carousel avoids duplicate title names from separate catalog entries',()=>{
  const {run}=fixture();
  const names=run("items=[...sample,{...sample[0],id:'duplicate-title',kind:'series'}];selectHero();heroItems.map(i=>i.title).join('|')");
  assert.equal(names,'Árbol|Luz|Cielo');
});
