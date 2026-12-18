package com.applovin.impl;

import com.applovin.impl.sdk.nativeAd.AppLovinNativeAd;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdEventListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class ta implements Runnable {
    public final /* synthetic */ AppLovinNativeAdEventListener a;
    public final /* synthetic */ AppLovinNativeAd b;

    public /* synthetic */ ta(AppLovinNativeAdEventListener appLovinNativeAdEventListener, AppLovinNativeAd appLovinNativeAd) {
        this.a = appLovinNativeAdEventListener;
        this.b = appLovinNativeAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l2.o(this.a, this.b);
    }
}
