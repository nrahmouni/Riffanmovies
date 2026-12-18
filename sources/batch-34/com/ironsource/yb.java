package com.ironsource;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class yb extends HandlerThread {
    private Handler a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb(String str) {
        super(str);
        wh.p.g(str, a9.o);
    }

    public final void a() {
        this.a = new Handler(getLooper());
    }

    public final void a(Runnable runnable) {
        wh.p.g(runnable, "task");
        Handler handler = this.a;
        if (handler != null) {
            handler.post(runnable);
        }
    }
}
