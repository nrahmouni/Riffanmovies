package com.applovin.impl;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ma implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ MaxAdListener b;
    public final /* synthetic */ MaxAd c;
    public final /* synthetic */ MaxError d;

    public /* synthetic */ ma(boolean z, MaxAdListener maxAdListener, MaxAd maxAd, MaxError maxError) {
        this.a = z;
        this.b = maxAdListener;
        this.c = maxAd;
        this.d = maxError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l2.D(this.a, this.b, this.c, this.d);
    }
}
