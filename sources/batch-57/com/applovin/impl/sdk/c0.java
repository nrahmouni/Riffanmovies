package com.applovin.impl.sdk;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class c0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f201a;
    public final /* synthetic */ com.applovin.impl.sdk.ad.b b;
    public final /* synthetic */ c.b c;

    public /* synthetic */ c0(c cVar, com.applovin.impl.sdk.ad.b bVar, c.b bVar2) {
        this.f201a = cVar;
        this.b = bVar;
        this.c = bVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c.b(this.f201a, this.b, this.c);
    }
}
