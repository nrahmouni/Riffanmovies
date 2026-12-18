package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class yc {
    public final Q0 a;
    public final HashMap b;

    public final void a(byte b) {
        new Handler(Looper.getMainLooper()).post(new z6.j7(this, b));
    }

    public yc(Q0 q0) {
        wh.p.g(q0, "timeOutInformer");
        this.a = q0;
        this.b = new HashMap();
    }

    public static final void a(yc ycVar, byte b) {
        wh.p.g(ycVar, "this$0");
        ycVar.a.a(b);
    }
}
