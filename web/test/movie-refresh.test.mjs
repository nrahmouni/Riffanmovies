import test from 'node:test';
import assert from 'node:assert/strict';
import {loadCatalog,normalize} from '../catalog.mjs';

test('Movie metadata survives missing streams and repeated parent identifiers',()=>{
  const item=normalize({vod_id:5,vod_name:'Fixture',series_info:[{vod_id:5}],vod_collection:[
    {vod_id:5,title:'Uno'},{vod_id:5,title:'Dos'}
  ]},'/');
  assert.equal(item.kind,'series');
  assert.equal(new Set(item.episodes.map(e=>e.id)).size,2);
  assert.deepEqual(item.episodes[0].sources,[]);
});

test('Movie feed refreshes and retains a bounded snapshot until authorization fails',async()=>{
  const snapshot={};
  const read=data=>loadCatalog({snapshot,base:'/',catalogPath:'/tmp/nonexistent-fixture-catalog.json',
    mediaRoot:'/tmp/nonexistent-fixture-media',originalUrl:'https://catalog.example/test',
    originalOptions:{fetcher:async()=>Response.json(data)}});
  for (const id of [1,2]){
    const page=await read({result:{list:[{vod_id:id,vod_name:'Fixture '+id}]}});
    assert.equal(page.upstream.state,'fresh');
    assert.equal(page.items[0].id,String(id));
  }
  const fallback=await read({result:[]});
  assert.equal(fallback.upstream.stale,true);
  assert.equal(fallback.items[0].id,'2');
  assert.equal((await read({code:'403'})).items.length,0);
  assert.equal((await read({result:[]})).items.length,0);
});
