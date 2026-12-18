package com.applovin.impl;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdExpirationListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class la implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ MaxAdExpirationListener b;
    public final /* synthetic */ MaxAd c;
    public final /* synthetic */ MaxAd d;

    public /* synthetic */ la(boolean z, MaxAdExpirationListener maxAdExpirationListener, MaxAd maxAd, MaxAd maxAd2) {
        this.a = z;
        this.b = maxAdExpirationListener;
        this.c = maxAd;
        this.d = maxAd2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l2.B(this.a, this.b, this.c, this.d);
    }
}
