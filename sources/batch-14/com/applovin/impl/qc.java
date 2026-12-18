package com.applovin.impl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class qc implements Runnable {
    public final /* synthetic */ com.applovin.impl.adview.g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f149b;

    public /* synthetic */ qc(com.applovin.impl.adview.g gVar, Runnable runnable) {
        this.a = gVar;
        this.f149b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r1.e(this.a, this.f149b);
    }
}
