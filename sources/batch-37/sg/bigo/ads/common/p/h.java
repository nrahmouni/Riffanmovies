package sg.bigo.ads.common.p;

import android.content.Context;
import java.io.File;
import sg.bigo.ads.common.o;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class h extends sg.bigo.ads.common.p.a {

    public static class a {
        private static final h a = new h((byte) 0);
    }

    private h() {
        ((sg.bigo.ads.common.p.a) this).b = new sg.bigo.ads.common.h.a.a();
    }

    public /* synthetic */ h(byte b) {
        this();
    }

    public final String a() {
        return "ImageLoader";
    }

    public final sg.bigo.ads.common.c a(Context context, String str) {
        return (sg.bigo.ads.common.c) c.a(context).b.get(str);
    }

    public final void a(Context context) {
        c.a(context).b.evictAll();
    }

    public final void a(Context context, String str, sg.bigo.ads.common.c cVar) {
        c cVarA = c.a(context);
        if (cVar.a.isRecycled()) {
            return;
        }
        cVarA.b.put(str, cVar);
        sg.bigo.ads.common.t.a.a(0, 3, "BitmapCacheManager", "The left cache size: " + (c.a.get() - cVarA.b.size()));
    }

    public final int b() {
        return ((sg.bigo.ads.common.p.a) this).b.a();
    }

    public final String b(Context context) {
        return o.e(context);
    }

    public final void b(Context context, String str) {
        c.a(context).b.remove(str);
    }

    public final String c(Context context, String str) {
        return o.e(context) + File.separator + str;
    }
}
