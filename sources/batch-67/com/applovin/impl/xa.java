package com.applovin.impl;

import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class xa implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f69a;
    public final /* synthetic */ MaxNativeAdListener b;
    public final /* synthetic */ String c;
    public final /* synthetic */ MaxError d;

    public /* synthetic */ xa(boolean z, MaxNativeAdListener maxNativeAdListener, String str, MaxError maxError) {
        this.f69a = z;
        this.b = maxNativeAdListener;
        this.c = str;
        this.d = maxError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l2.h(this.f69a, this.b, this.c, this.d);
    }
}
