package com.applovin.impl;

import com.applovin.sdk.AppLovinAd;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class p8 implements Runnable {
    public final /* synthetic */ b2.b a;
    public final /* synthetic */ AppLovinAd b;

    public /* synthetic */ p8(b2.b bVar, AppLovinAd appLovinAd) {
        this.a = bVar;
        this.b = appLovinAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b2.b.b(this.a, this.b);
    }
}
