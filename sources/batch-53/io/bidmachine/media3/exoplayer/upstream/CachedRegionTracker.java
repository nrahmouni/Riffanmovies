package io.bidmachine.media3.exoplayer.upstream;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.UnstableApi;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.cache.Cache;
import io.bidmachine.media3.datasource.cache.CacheSpan;
import io.bidmachine.media3.extractor.ChunkIndex;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeSet;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@UnstableApi
public final class CachedRegionTracker implements Cache.Listener {
    public static final int CACHED_TO_END = -2;
    public static final int NOT_CACHED = -1;
    private static final String TAG = "CachedRegionTracker";
    private final Cache cache;
    private final String cacheKey;
    private final ChunkIndex chunkIndex;
    private final TreeSet<a> regions = new TreeSet<>();
    private final a lookupRegion = new a(0L, 0L);

    public static class a implements Comparable<a> {
        public long endOffset;
        public int endOffsetIndex;
        public long startOffset;

        @Override // java.lang.Comparable
        public int compareTo(a aVar) {
            return Util.compareLong(this.startOffset, aVar.startOffset);
        }

        public a(long j, long j2) {
            this.startOffset = j;
            this.endOffset = j2;
        }
    }

    public synchronized int getRegionEndTimeMs(long j) {
        int i;
        a aVar = this.lookupRegion;
        aVar.startOffset = j;
        a aVarFloor = this.regions.floor(aVar);
        if (aVarFloor != null) {
            long j2 = aVarFloor.endOffset;
            if (j <= j2 && (i = aVarFloor.endOffsetIndex) != -1) {
                ChunkIndex chunkIndex = this.chunkIndex;
                if (i == chunkIndex.length - 1) {
                    if (j2 == chunkIndex.offsets[i] + ((long) chunkIndex.sizes[i])) {
                        return -2;
                    }
                }
                return (int) ((chunkIndex.timesUs[i] + ((chunkIndex.durationsUs[i] * (j2 - chunkIndex.offsets[i])) / ((long) chunkIndex.sizes[i]))) / 1000);
            }
        }
        return -1;
    }

    public synchronized void onSpanAdded(Cache cache, CacheSpan cacheSpan) {
        mergeSpan(cacheSpan);
    }

    public synchronized void onSpanRemoved(Cache cache, CacheSpan cacheSpan) {
        long j = cacheSpan.position;
        a aVar = new a(j, cacheSpan.length + j);
        a aVarFloor = this.regions.floor(aVar);
        if (aVarFloor == null) {
            Log.e(TAG, "Removed a span we were not aware of");
            return;
        }
        this.regions.remove(aVarFloor);
        long j2 = aVarFloor.startOffset;
        long j3 = aVar.startOffset;
        if (j2 < j3) {
            a aVar2 = new a(j2, j3);
            int iBinarySearch = Arrays.binarySearch(this.chunkIndex.offsets, aVar2.endOffset);
            if (iBinarySearch < 0) {
                iBinarySearch = (-iBinarySearch) - 2;
            }
            aVar2.endOffsetIndex = iBinarySearch;
            this.regions.add(aVar2);
        }
        long j4 = aVarFloor.endOffset;
        long j5 = aVar.endOffset;
        if (j4 > j5) {
            a aVar3 = new a(j5 + 1, j4);
            aVar3.endOffsetIndex = aVarFloor.endOffsetIndex;
            this.regions.add(aVar3);
        }
    }

    public void onSpanTouched(Cache cache, CacheSpan cacheSpan, CacheSpan cacheSpan2) {
    }

    private void mergeSpan(CacheSpan cacheSpan) {
        long j = cacheSpan.position;
        a aVar = new a(j, cacheSpan.length + j);
        a aVarFloor = this.regions.floor(aVar);
        a aVarCeiling = this.regions.ceiling(aVar);
        boolean zRegionsConnect = regionsConnect(aVarFloor, aVar);
        if (regionsConnect(aVar, aVarCeiling)) {
            if (zRegionsConnect) {
                aVarFloor.endOffset = aVarCeiling.endOffset;
                aVarFloor.endOffsetIndex = aVarCeiling.endOffsetIndex;
            } else {
                aVar.endOffset = aVarCeiling.endOffset;
                aVar.endOffsetIndex = aVarCeiling.endOffsetIndex;
                this.regions.add(aVar);
            }
            this.regions.remove(aVarCeiling);
            return;
        }
        if (!zRegionsConnect) {
            int iBinarySearch = Arrays.binarySearch(this.chunkIndex.offsets, aVar.endOffset);
            if (iBinarySearch < 0) {
                iBinarySearch = (-iBinarySearch) - 2;
            }
            aVar.endOffsetIndex = iBinarySearch;
            this.regions.add(aVar);
            return;
        }
        aVarFloor.endOffset = aVar.endOffset;
        int i = aVarFloor.endOffsetIndex;
        while (true) {
            ChunkIndex chunkIndex = this.chunkIndex;
            if (i >= chunkIndex.length - 1) {
                break;
            }
            int i2 = i + 1;
            if (chunkIndex.offsets[i2] > aVarFloor.endOffset) {
                break;
            } else {
                i = i2;
            }
        }
        aVarFloor.endOffsetIndex = i;
    }

    private boolean regionsConnect(@Nullable a aVar, @Nullable a aVar2) {
        return (aVar == null || aVar2 == null || aVar.endOffset != aVar2.startOffset) ? false : true;
    }

    public void release() {
        this.cache.removeListener(this.cacheKey, this);
    }

    public CachedRegionTracker(Cache cache, String str, ChunkIndex chunkIndex) {
        this.cache = cache;
        this.cacheKey = str;
        this.chunkIndex = chunkIndex;
        synchronized (this) {
            Iterator itDescendingIterator = cache.addListener(str, this).descendingIterator();
            while (itDescendingIterator.hasNext()) {
                mergeSpan((CacheSpan) itDescendingIterator.next());
            }
        }
    }
}
