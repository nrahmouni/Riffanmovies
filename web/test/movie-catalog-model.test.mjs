import {test} from 'node:test';
import assert from 'node:assert/strict';
import {normalizeMovieMetadata,normalizeMoviePage} from '../movie-catalog-model.mjs';

test('normalizes Movie metadata without inventing missing fields',()=>{
 const item=normalizeMovieMetadata({videoId:123,vod_name:'Example',vod_year:2024,vod_actor:'Actor',vod_total:8,series_info:[{season:1}],audio_type_option:['ES']});
 assert.equal(item.id,'123');
 assert.equal(item.title,'Example');
 assert.equal(item.year,'2024');
 assert.equal(item.totalEpisodes,'8');
 assert.equal(item.poster,'');
 assert.deepEqual(item.seriesInfo,[{season:1}]);
 assert.deepEqual(item.audioOptions,['ES']);
});
test('rejects invalid records',()=>{
 for(const value of [null,{}, {vod_name:'No ID'}, {videoId:1}]) assert.equal(normalizeMovieMetadata(value),null);
});
test('deduplicates page entries and preserves pagination metadata',()=>{
 const page=normalizeMoviePage({list:[{videoId:1,vod_name:'Example'},{videoId:1,vod_name:'Example updated'},null],pageNum:2,total:12,isHasNextPage:true});
 assert.equal(page.items.length,1);
 assert.equal(page.items[0].title,'Example updated');
 assert.equal(page.page,2);
 assert.equal(page.total,12);
 assert.equal(page.hasNext,true);
});
test('rejects unknown page format rather than reporting an empty catalog',()=>{
 assert.throws(()=>normalizeMoviePage({data:[]}),TypeError);
});
