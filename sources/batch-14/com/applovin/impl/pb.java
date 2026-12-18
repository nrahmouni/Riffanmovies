package com.applovin.impl;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class pb implements Runnable {
    public final /* synthetic */ boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaxAdListener f99b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MaxAd f100c;

    public /* synthetic */ pb(boolean z, MaxAdListener maxAdListener, MaxAd maxAd) {
        this.a = z;
        this.f99b = maxAdListener;
        this.f100c = maxAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l2.l(this.a, this.f99b, this.f100c);
    }
}
