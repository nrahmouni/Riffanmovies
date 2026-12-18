package com.applovin.impl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class pe implements Runnable {
    public final /* synthetic */ com.applovin.impl.sdk.k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.applovin.impl.sdk.ad.b f103c;

    public /* synthetic */ pe(com.applovin.impl.sdk.k kVar, String str, com.applovin.impl.sdk.ad.b bVar) {
        this.a = kVar;
        this.f102b = str;
        this.f103c = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x6.b(this.a, this.f102b, this.f103c);
    }
}
