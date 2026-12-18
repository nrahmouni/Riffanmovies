package com.applovin.impl.mediation;

import com.applovin.mediation.MaxAd;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediationServiceImpl.b f163a;
    public final /* synthetic */ MaxAd b;

    public /* synthetic */ q(MediationServiceImpl.b bVar, MaxAd maxAd) {
        this.f163a = bVar;
        this.b = maxAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediationServiceImpl.b.a(this.f163a, this.b);
    }
}
