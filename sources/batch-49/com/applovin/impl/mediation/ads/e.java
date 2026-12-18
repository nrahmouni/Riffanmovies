package com.applovin.impl.mediation.ads;

import com.applovin.impl.s2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ MaxAdViewImpl a;
    public final /* synthetic */ s2 b;

    public /* synthetic */ e(MaxAdViewImpl maxAdViewImpl, s2 s2Var) {
        this.a = maxAdViewImpl;
        this.b = s2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MaxAdViewImpl.d(this.a, this.b);
    }
}
