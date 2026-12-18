package com.applovin.impl;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxReward;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class rb implements Runnable {
    public final /* synthetic */ boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaxAdListener f167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MaxAd f168c;
    public final /* synthetic */ MaxReward d;

    public /* synthetic */ rb(boolean z, MaxAdListener maxAdListener, MaxAd maxAd, MaxReward maxReward) {
        this.a = z;
        this.f167b = maxAdListener;
        this.f168c = maxAd;
        this.d = maxReward;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l2.r(this.a, this.f167b, this.f168c, this.d);
    }
}
