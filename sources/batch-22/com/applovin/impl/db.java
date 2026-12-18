package com.applovin.impl;

import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class db implements Runnable {
    public final /* synthetic */ AppLovinAdVideoPlaybackListener a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppLovinAd f41b;
    public final /* synthetic */ double c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ db(AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAd appLovinAd, double d, boolean z) {
        this.a = appLovinAdVideoPlaybackListener;
        this.f41b = appLovinAd;
        this.c = d;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l2.t(this.a, this.f41b, this.c, this.d);
    }
}
