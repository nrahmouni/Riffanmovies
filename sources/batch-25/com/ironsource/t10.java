package com.ironsource;

import com.unity3d.ironsourceads.rewarded.RewardedAd;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class t10 implements Runnable {
    public final /* synthetic */ RewardedAd a;
    public final /* synthetic */ uq b;

    public /* synthetic */ t10(RewardedAd rewardedAd, uq uqVar) {
        this.a = rewardedAd;
        this.b = uqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        uq.b(this.a, this.b);
    }
}
