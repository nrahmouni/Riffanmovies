package com.inmobi.media;

import android.content.Context;
import androidx.annotation.WorkerThread;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class U9 {
    public final e6 a;

    public final void a(String str, String str2) {
        wh.p.g(str, com.ironsource.a9.h.W);
        wh.p.g(str2, com.ironsource.a9.h.X);
        e6.a(this.a, str, str2, false, 4, null);
    }

    public final void b(String str, String str2) {
        wh.p.g(str, com.ironsource.a9.h.W);
        wh.p.g(str2, com.ironsource.a9.h.X);
        e6.a(this.a, str, str2, false, 4, null);
        a(System.currentTimeMillis() / ((long) 1000));
    }

    public U9(Context context, String str) {
        wh.p.g(context, "context");
        wh.p.g(str, "sharePrefFile");
        ConcurrentHashMap concurrentHashMap = e6.b;
        this.a = d6.a(context, str);
    }

    public final void a(String str, boolean z) {
        wh.p.g(str, com.ironsource.a9.h.W);
        e6.a(this.a, str, z, false, 4, null);
    }

    @WorkerThread
    public final boolean c(String str) {
        wh.p.g(str, com.ironsource.a9.h.W);
        return this.a.a(str);
    }

    @WorkerThread
    public final String a(String str) {
        wh.p.g(str, com.ironsource.a9.h.W);
        e6 e6Var = this.a;
        e6Var.getClass();
        wh.p.g(str, com.ironsource.a9.h.W);
        return e6Var.a.getString(str, null);
    }

    @WorkerThread
    public final long b() {
        e6 e6Var = this.a;
        e6Var.getClass();
        wh.p.g("last_ts", com.ironsource.a9.h.W);
        return e6Var.a.getLong("last_ts", 0L);
    }

    public final void a(long j) {
        e6.a(this.a, "last_ts", j, false, 4, null);
    }

    @WorkerThread
    public final boolean b(String str) {
        wh.p.g(str, com.ironsource.a9.h.W);
        e6 e6Var = this.a;
        e6Var.getClass();
        wh.p.g(str, com.ironsource.a9.h.W);
        return e6Var.a.contains(str);
    }

    @WorkerThread
    public final void a() {
        this.a.b();
    }
}
