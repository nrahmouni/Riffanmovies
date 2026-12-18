package com.applovin.impl;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class oa implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ MaxAdListener b;
    public final /* synthetic */ MaxAd c;

    public /* synthetic */ oa(boolean z, MaxAdListener maxAdListener, MaxAd maxAd) {
        this.a = z;
        this.b = maxAdListener;
        this.c = maxAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l2.N(this.a, this.b, this.c);
    }
}
