package com.applovin.impl;

import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdRewardListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class eb implements Runnable {
    public final /* synthetic */ AppLovinAdRewardListener a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppLovinAd f54b;
    public final /* synthetic */ int c;

    public /* synthetic */ eb(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, int i) {
        this.a = appLovinAdRewardListener;
        this.f54b = appLovinAd;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l2.v(this.a, this.f54b, this.c);
    }
}
