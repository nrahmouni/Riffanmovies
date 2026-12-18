package com.fyber.inneractive.sdk.util;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class q0 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ t0 b;

    public q0(t0 t0Var, String str) {
        this.b = t0Var;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.c.getSharedPreferences("fyber.ua", 0).edit().putString("ua", this.a).apply();
    }
}
