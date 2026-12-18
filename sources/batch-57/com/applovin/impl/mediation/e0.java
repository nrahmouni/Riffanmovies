package com.applovin.impl.mediation;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class e0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f151a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ e0(h hVar, Runnable runnable) {
        this.f151a = hVar;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.c(this.f151a, this.b);
    }
}
