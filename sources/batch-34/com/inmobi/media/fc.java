package com.inmobi.media;

import android.os.Handler;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class fc {
    public static final ih.h a = kotlin.b.b(ec.a);

    public static final void a(Runnable runnable, long j) {
        wh.p.g(runnable, "runnable");
        ((Handler) a.getValue()).postDelayed(runnable, j);
    }

    public static final void a(Runnable runnable) {
        wh.p.g(runnable, "runnable");
        ((Handler) a.getValue()).post(runnable);
    }
}
