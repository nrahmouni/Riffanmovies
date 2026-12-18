package com.applovin.impl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class ad implements Runnable {
    public final /* synthetic */ com.applovin.impl.adview.g a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ ad(com.applovin.impl.adview.g gVar, Runnable runnable) {
        this.a = gVar;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r1.i(this.a, this.b);
    }
}
