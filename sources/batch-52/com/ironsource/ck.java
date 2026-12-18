package com.ironsource;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ck extends HandlerThread {
    private Handler a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck(String str) {
        super(str);
        wh.p.g(str, "name");
    }

    public static /* synthetic */ void a(ck ckVar, Runnable runnable, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        ckVar.a(runnable, j);
    }

    public final void a() {
        this.a = new Handler(getLooper());
    }

    public final void a(Runnable runnable) {
        wh.p.g(runnable, "task");
        a(this, runnable, 0L, 2, null);
    }

    public final void a(Runnable runnable, long j) {
        wh.p.g(runnable, "task");
        Handler handler = this.a;
        if (handler != null) {
            handler.postDelayed(runnable, j);
        }
    }

    public final void b(Runnable runnable) {
        wh.p.g(runnable, "task");
        Handler handler = this.a;
        if (handler != null) {
            handler.removeCallbacks(runnable);
        }
    }
}
