package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class u implements Runnable {
    public final /* synthetic */ AppLovinAdServiceImpl a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppLovinAdLoadListener f244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppLovinAd f245c;

    public /* synthetic */ u(AppLovinAdServiceImpl appLovinAdServiceImpl, AppLovinAdLoadListener appLovinAdLoadListener, AppLovinAd appLovinAd) {
        this.a = appLovinAdServiceImpl;
        this.f244b = appLovinAdLoadListener;
        this.f245c = appLovinAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppLovinAdServiceImpl.g(this.a, this.f244b, this.f245c);
    }
}
