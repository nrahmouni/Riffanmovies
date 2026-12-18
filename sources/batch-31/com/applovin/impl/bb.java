package com.applovin.impl;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class bb implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ MaxNativeAdListener b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MaxNativeAdView f93c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MaxAd f94d;

    public /* synthetic */ bb(boolean z, MaxNativeAdListener maxNativeAdListener, MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        this.a = z;
        this.b = maxNativeAdListener;
        this.f93c = maxNativeAdView;
        this.f94d = maxAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l2.s(this.a, this.b, this.f93c, this.f94d);
    }
}
