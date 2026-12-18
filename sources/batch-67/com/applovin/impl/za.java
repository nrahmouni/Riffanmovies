package com.applovin.impl;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class za implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f83a;
    public final /* synthetic */ MaxAdListener b;
    public final /* synthetic */ MaxAd c;

    public /* synthetic */ za(boolean z, MaxAdListener maxAdListener, MaxAd maxAd) {
        this.f83a = z;
        this.b = maxAdListener;
        this.c = maxAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l2.k(this.f83a, this.b, this.c);
    }
}
