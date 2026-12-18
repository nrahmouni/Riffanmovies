package com.fyber.inneractive.sdk.player.ui;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f209a;

    public k(l lVar) {
        this.f209a = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l lVar = this.f209a;
        int i = lVar.G + (lVar.i / lVar.j);
        lVar.G = i;
        lVar.a(i);
        l lVar2 = this.f209a;
        if (lVar2.G != lVar2.H) {
            lVar2.postDelayed(lVar2.F, lVar2.k);
            return;
        }
        lVar2.F = null;
        lVar2.G = 0;
        lVar2.H = 0;
    }
}
