package com.applovin.impl;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRevenueListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class ua implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ MaxAdRevenueListener b;
    public final /* synthetic */ MaxAd c;

    public /* synthetic */ ua(boolean z, MaxAdRevenueListener maxAdRevenueListener, MaxAd maxAd) {
        this.a = z;
        this.b = maxAdRevenueListener;
        this.c = maxAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l2.L(this.a, this.b, this.c);
    }
}
