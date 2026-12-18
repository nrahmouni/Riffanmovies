package io.bidmachine.media3.datasource.cache;

import io.bidmachine.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@UnstableApi
public final class NoOpCacheEvictor implements CacheEvictor {
    public void onCacheInitialized() {
    }

    public void onSpanAdded(Cache cache, CacheSpan cacheSpan) {
    }

    public void onSpanRemoved(Cache cache, CacheSpan cacheSpan) {
    }

    public void onSpanTouched(Cache cache, CacheSpan cacheSpan, CacheSpan cacheSpan2) {
    }

    public void onStartFile(Cache cache, String str, long j, long j2) {
    }

    public boolean requiresCacheSpanTouches() {
        return false;
    }
}
