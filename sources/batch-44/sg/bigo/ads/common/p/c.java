package sg.bigo.ads.common.p;

import android.content.Context;
import android.util.LruCache;
import androidx.annotation.NonNull;
import java.util.concurrent.atomic.AtomicInteger;
import sg.bigo.ads.common.utils.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class c {
    public static final AtomicInteger a = new AtomicInteger(0);

    @NonNull
    public final LruCache<String, sg.bigo.ads.common.c> b;

    @NonNull
    public final LruCache<String, sg.bigo.ads.common.c> c;

    public static class a {
        private static final c a = new c((byte) 0);
    }

    private c() {
        AtomicInteger atomicInteger = a;
        this.b = new LruCache<String, sg.bigo.ads.common.c>(atomicInteger.get()) { // from class: sg.bigo.ads.common.p.c.1
            @Override // android.util.LruCache
            public final /* synthetic */ int sizeOf(@NonNull String str, @NonNull sg.bigo.ads.common.c cVar) {
                return cVar.a.getByteCount();
            }
        };
        this.c = new LruCache<String, sg.bigo.ads.common.c>(atomicInteger.get()) { // from class: sg.bigo.ads.common.p.c.2
            @Override // android.util.LruCache
            public final /* synthetic */ int sizeOf(@NonNull String str, @NonNull sg.bigo.ads.common.c cVar) {
                return cVar.a.getByteCount();
            }
        };
    }

    public /* synthetic */ c(byte b) {
        this();
    }

    public static c a(Context context) {
        AtomicInteger atomicInteger = a;
        if (atomicInteger.get() == 0) {
            atomicInteger.set(p.c(context));
            sg.bigo.ads.common.t.a.a(0, 3, "BitmapCacheManager", "Total cache size: " + atomicInteger.get());
        }
        return a.a;
    }
}
