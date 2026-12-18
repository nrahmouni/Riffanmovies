package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class cb {
    public Ya a;
    public final long b;

    public final void a() {
        new Handler(Looper.getMainLooper()).postDelayed(new z6.q4(this), this.b);
    }

    public cb(Ya ya, long j) {
        wh.p.g(ya, "view");
        this.a = ya;
        this.b = j;
    }

    public static final void a(cb cbVar) {
        wh.p.g(cbVar, "this$0");
        Ya ya = cbVar.a;
        if (ya != null) {
            f5 f5Var = ya.i;
            if (f5Var != null) {
                String str = Ya.P0;
                ((g5) f5Var).a(str, Wa.a(ya, str, "TAG", "deferredDestroy "));
            }
            ya.destroy();
        }
        cbVar.a = null;
    }
}
