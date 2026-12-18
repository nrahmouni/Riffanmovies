package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinAdLoadListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class w implements Runnable {
    public final /* synthetic */ AppLovinAdLoadListener a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.applovin.impl.sdk.ad.b f247b;

    public /* synthetic */ w(AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.ad.b bVar) {
        this.a = appLovinAdLoadListener;
        this.f247b = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppLovinAdServiceImpl.d(this.a, this.f247b);
    }
}
