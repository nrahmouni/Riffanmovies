package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinBidTokenCollectionListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class x0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f66a;
    public final /* synthetic */ AppLovinBidTokenCollectionListener b;

    public /* synthetic */ x0(l lVar, AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener) {
        this.f66a = lVar;
        this.b = appLovinBidTokenCollectionListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l.b(this.f66a, this.b);
    }
}
