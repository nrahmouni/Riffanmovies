package com.applovin.mediation.nativeAds;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaxNativeAdView f216a;

    public /* synthetic */ a(MaxNativeAdView maxNativeAdView) {
        this.f216a = maxNativeAdView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MaxNativeAdView.c(this.f216a);
    }
}
