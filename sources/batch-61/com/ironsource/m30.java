package com.ironsource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class m30 implements Runnable {
    public final /* synthetic */ zl a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ m30(zl zlVar, Runnable runnable) {
        this.a = zlVar;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zl.c(this.a, this.b);
    }
}
