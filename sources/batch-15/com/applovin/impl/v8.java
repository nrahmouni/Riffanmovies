package com.applovin.impl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class v8 implements Runnable {
    public final /* synthetic */ c0 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ v8(c0 c0Var, boolean z, Runnable runnable) {
        this.a = c0Var;
        this.b = z;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c0.a(this.a, this.b, this.c);
    }
}
