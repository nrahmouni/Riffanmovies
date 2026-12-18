package com.applovin.impl.adview;

import com.applovin.sdk.AppLovinAd;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class t implements Runnable {
    public final /* synthetic */ a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppLovinAd f85b;

    public /* synthetic */ t(a aVar, AppLovinAd appLovinAd) {
        this.a = aVar;
        this.f85b = appLovinAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.q(this.a, this.f85b);
    }
}
