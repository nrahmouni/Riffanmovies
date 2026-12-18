package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class Ic extends E1 {
    public abstract void a(Object obj);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ic(Q0 q0, byte b) {
        super(q0);
        wh.p.g(q0, "obj");
    }

    public static final void a(Ic ic, Object obj) {
        wh.p.g(ic, "this$0");
        ic.a(obj);
    }

    public final void b(Object obj) {
        new Handler(Looper.getMainLooper()).post(new z6.g0(this, obj));
    }
}
