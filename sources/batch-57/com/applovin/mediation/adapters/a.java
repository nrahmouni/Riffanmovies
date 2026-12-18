package com.applovin.mediation.adapters;

import com.applovin.sdk.AppLovinAd;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppLovinAdapterAdViewListener f207a;
    public final /* synthetic */ AppLovinAd b;

    public /* synthetic */ a(AppLovinAdapterAdViewListener appLovinAdapterAdViewListener, AppLovinAd appLovinAd) {
        this.f207a = appLovinAdapterAdViewListener;
        this.b = appLovinAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppLovinAdapterAdViewListener.a(this.f207a, this.b);
    }
}
