package com.applovin.impl;

import com.applovin.sdk.AppLovinBidTokenCollectionListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class pa implements Runnable {
    public final /* synthetic */ AppLovinBidTokenCollectionListener a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f98b;

    public /* synthetic */ pa(AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener, String str) {
        this.a = appLovinBidTokenCollectionListener;
        this.f98b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l2.Q(this.a, this.f98b);
    }
}
