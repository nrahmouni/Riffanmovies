package sg.bigo.ads.controller.e;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class g {
    private static final g b = new g();
    public final Map<String, a> a = new ConcurrentHashMap();
    private boolean c = false;

    public class a {
        public final AtomicInteger a = new AtomicInteger(0);
        public final AtomicInteger b = new AtomicInteger(0);
        public final AtomicInteger c = new AtomicInteger(0);

        public a() {
        }
    }

    public static g a() {
        return b;
    }

    @NonNull
    public final a a(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "null";
        }
        a aVar = this.a.get(str);
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a();
        this.a.put(str, aVar2);
        return aVar2;
    }

    public final void a(boolean z) {
        this.c = z;
        if (z) {
            Iterator<Map.Entry<String, a>> it = this.a.entrySet().iterator();
            while (it.hasNext()) {
                a value = it.next().getValue();
                if (value != null) {
                    value.c.set(0);
                }
            }
        }
    }
}
