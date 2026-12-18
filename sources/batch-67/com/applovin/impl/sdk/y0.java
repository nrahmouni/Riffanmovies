package com.applovin.impl.sdk;

import android.content.Context;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class y0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f67a;
    public final /* synthetic */ com.applovin.impl.sdk.ad.b b;
    public final /* synthetic */ Context c;

    public /* synthetic */ y0(m mVar, com.applovin.impl.sdk.ad.b bVar, Context context) {
        this.f67a = mVar;
        this.b = bVar;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m.a(this.f67a, this.b, this.c);
    }
}
