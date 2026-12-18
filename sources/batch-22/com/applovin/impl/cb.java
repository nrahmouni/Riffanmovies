package com.applovin.impl;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdReviewListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class cb implements Runnable {
    public final /* synthetic */ MaxAdReviewListener a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f33b;
    public final /* synthetic */ MaxAd c;

    public /* synthetic */ cb(MaxAdReviewListener maxAdReviewListener, String str, MaxAd maxAd) {
        this.a = maxAdReviewListener;
        this.f33b = str;
        this.c = maxAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l2.H(this.a, this.f33b, this.c);
    }
}
