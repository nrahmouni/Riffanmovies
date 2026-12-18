package xd;

import io.bidmachine.media3.datasource.cache.CacheSpan;
import io.bidmachine.media3.datasource.cache.LeastRecentlyUsedCacheEvictor;
import java.util.Comparator;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class f implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return LeastRecentlyUsedCacheEvictor.a((CacheSpan) obj, (CacheSpan) obj2);
    }
}
