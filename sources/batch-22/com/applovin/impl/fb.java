package com.applovin.impl;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class fb implements Runnable {
    public final /* synthetic */ boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaxAdListener f62b;
    public final /* synthetic */ MaxAd c;

    public /* synthetic */ fb(boolean z, MaxAdListener maxAdListener, MaxAd maxAd) {
        this.a = z;
        this.f62b = maxAdListener;
        this.c = maxAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l2.K(this.a, this.f62b, this.c);
    }
}
