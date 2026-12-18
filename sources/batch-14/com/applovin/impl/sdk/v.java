package com.applovin.impl.sdk;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class v implements Runnable {
    public final /* synthetic */ AppLovinAdServiceImpl.c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.applovin.impl.sdk.ad.b f246b;

    public /* synthetic */ v(AppLovinAdServiceImpl.c cVar, com.applovin.impl.sdk.ad.b bVar) {
        this.a = cVar;
        this.f246b = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppLovinAdServiceImpl.b(this.a, this.f246b);
    }
}
