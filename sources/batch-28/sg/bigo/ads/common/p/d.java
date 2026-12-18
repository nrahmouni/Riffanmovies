package sg.bigo.ads.common.p;

import android.content.Context;
import java.io.File;
import sg.bigo.ads.common.o;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class d extends sg.bigo.ads.common.p.a {

    public static class a {
        private static final d a = new d((byte) 0);
    }

    private d() {
        ((sg.bigo.ads.common.p.a) this).b = new sg.bigo.ads.common.h.a.a();
    }

    public /* synthetic */ d(byte b) {
        this();
    }

    public final String a() {
        return "IconLoader";
    }

    public final sg.bigo.ads.common.c a(Context context, String str) {
        return (sg.bigo.ads.common.c) c.a(context).c.get(str);
    }

    public final void a(Context context) {
        c.a(context).c.evictAll();
    }

    public final void a(Context context, String str, sg.bigo.ads.common.c cVar) {
        c cVarA = c.a(context);
        if (cVar.a.isRecycled()) {
            return;
        }
        cVarA.c.put(str, cVar);
        sg.bigo.ads.common.t.a.a(0, 3, "BitmapCacheManager", "The left cache size: " + (c.a.get() - cVarA.b.size()));
    }

    public final int b() {
        sg.bigo.ads.common.h.a.a aVar = ((sg.bigo.ads.common.p.a) this).b;
        if (aVar.b == 0) {
            return Integer.MAX_VALUE;
        }
        return aVar.c;
    }

    public final String b(Context context) {
        return o.f(context);
    }

    public final void b(Context context, String str) {
        c.a(context).c.remove(str);
    }

    public final String c(Context context, String str) {
        return o.f(context) + File.separator + str;
    }
}
