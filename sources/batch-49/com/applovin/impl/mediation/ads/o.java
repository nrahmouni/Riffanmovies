package com.applovin.impl.mediation.ads;

import com.applovin.impl.t2;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class o implements Runnable {
    public final /* synthetic */ MaxFullscreenAdImpl.b a;
    public final /* synthetic */ MaxAd b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ t2 d;
    public final /* synthetic */ MaxError e;

    public /* synthetic */ o(MaxFullscreenAdImpl.b bVar, MaxAd maxAd, boolean z, t2 t2Var, MaxError maxError) {
        this.a = bVar;
        this.b = maxAd;
        this.c = z;
        this.d = t2Var;
        this.e = maxError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MaxFullscreenAdImpl.b.f(this.a, this.b, this.c, this.d, this.e);
    }
}
