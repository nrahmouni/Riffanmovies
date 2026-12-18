package com.applovin.impl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class yc implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.applovin.impl.adview.g f75a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ yc(com.applovin.impl.adview.g gVar, Runnable runnable) {
        this.f75a = gVar;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r1.d(this.f75a, this.b);
    }
}
