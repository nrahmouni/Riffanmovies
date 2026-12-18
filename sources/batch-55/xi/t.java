package xi;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: createMapForCache.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class t {
    public static final <K, V> Map<K, V> a(int i) {
        return new ConcurrentHashMap(i);
    }
}
