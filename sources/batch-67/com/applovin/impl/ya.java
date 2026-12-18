package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class ya implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppLovinNativeAdLoadListener f73a;
    public final /* synthetic */ AppLovinError b;

    public /* synthetic */ ya(AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, AppLovinError appLovinError) {
        this.f73a = appLovinNativeAdLoadListener;
        this.b = appLovinError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l2.i(this.f73a, this.b);
    }
}
