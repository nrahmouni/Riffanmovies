package com.applovin.impl;

import com.applovin.sdk.AppLovinAd;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class s9 implements Runnable {
    public final /* synthetic */ h2 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppLovinAd f182b;

    public /* synthetic */ s9(h2 h2Var, AppLovinAd appLovinAd) {
        this.a = h2Var;
        this.f182b = appLovinAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h2.e(this.a, this.f182b);
    }
}
