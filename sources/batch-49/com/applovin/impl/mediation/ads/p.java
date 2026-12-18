package com.applovin.impl.mediation.ads;

import com.applovin.mediation.MaxAd;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class p implements Runnable {
    public final /* synthetic */ MaxFullscreenAdImpl.b a;
    public final /* synthetic */ MaxAd b;

    public /* synthetic */ p(MaxFullscreenAdImpl.b bVar, MaxAd maxAd) {
        this.a = bVar;
        this.b = maxAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MaxFullscreenAdImpl.b.e(this.a, this.b);
    }
}
