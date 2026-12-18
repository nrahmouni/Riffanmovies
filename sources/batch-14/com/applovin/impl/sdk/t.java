package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinAdLoadListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class t implements Runnable {
    public final /* synthetic */ AppLovinAdServiceImpl a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppLovinError f242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppLovinAdLoadListener f243c;

    public /* synthetic */ t(AppLovinAdServiceImpl appLovinAdServiceImpl, AppLovinError appLovinError, AppLovinAdLoadListener appLovinAdLoadListener) {
        this.a = appLovinAdServiceImpl;
        this.f242b = appLovinError;
        this.f243c = appLovinAdLoadListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppLovinAdServiceImpl.c(this.a, this.f242b, this.f243c);
    }
}
