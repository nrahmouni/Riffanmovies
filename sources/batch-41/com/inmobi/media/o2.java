package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class o2 {
    public final q2 a;
    public final f5 b;

    public final void a(i2 i2Var) {
        wh.p.g(i2Var, "click");
        i2Var.i.set(false);
        Handler handler = new Handler(Looper.getMainLooper());
        handler.post(new z6.u5(i2Var, this, handler));
    }

    public o2(q2 q2Var, f5 f5Var) {
        wh.p.g(q2Var, "mEventHandler");
        this.a = q2Var;
        this.b = f5Var;
    }

    public static final void a(i2 i2Var, o2 o2Var, Handler handler) {
        wh.p.g(i2Var, "$click");
        wh.p.g(o2Var, "this$0");
        wh.p.g(handler, "$handler");
        l9 l9Var = new l9(i2Var.b, o2Var.b);
        l9Var.x = false;
        l9Var.t = false;
        l9Var.u = false;
        HashMap mapA = u2.a(u2.a, i2Var);
        if (!mapA.isEmpty()) {
            l9Var.i.putAll(mapA);
        }
        new Hd(l9Var, new n2(i2Var, o2Var, handler)).a();
    }
}
