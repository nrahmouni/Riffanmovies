package com.ironsource;

import com.unity3d.ironsourceads.banner.BannerAdView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class ox implements Runnable {
    public final /* synthetic */ BannerAdView a;
    public final /* synthetic */ d7 b;

    public /* synthetic */ ox(BannerAdView bannerAdView, d7 d7Var) {
        this.a = bannerAdView;
        this.b = d7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d7.b(this.a, this.b);
    }
}
