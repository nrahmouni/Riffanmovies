package com.applovin.sdk;

import com.applovin.impl.sdk.k;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppLovinWebViewActivity.a f90a;
    public final /* synthetic */ k b;

    public /* synthetic */ a(AppLovinWebViewActivity.a aVar, k kVar) {
        this.f90a = aVar;
        this.b = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppLovinWebViewActivity.a.b(this.f90a, this.b);
    }
}
