package com.applovin.impl.mediation.ads;

import com.applovin.impl.t2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class q implements Runnable {
    public final /* synthetic */ MaxFullscreenAdImpl.b a;
    public final /* synthetic */ t2 b;

    public /* synthetic */ q(MaxFullscreenAdImpl.b bVar, t2 t2Var) {
        this.a = bVar;
        this.b = t2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MaxFullscreenAdImpl.b.a(this.a, this.b);
    }
}
