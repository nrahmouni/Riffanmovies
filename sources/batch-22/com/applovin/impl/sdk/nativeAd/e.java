package com.applovin.impl.sdk.nativeAd;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ AppLovinNativeAdImpl a;

    public /* synthetic */ e(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        this.a = appLovinNativeAdImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppLovinNativeAdImpl.b(this.a);
    }
}
