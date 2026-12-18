package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.rewarded.RewardedAd;
import com.unity3d.ironsourceads.rewarded.RewardedAdLoaderListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class uq implements s0<RewardedAd> {
    private final zu a;
    private final RewardedAdLoaderListener b;

    public uq(zu zuVar, RewardedAdLoaderListener rewardedAdLoaderListener) {
        wh.p.g(zuVar, "threadManager");
        wh.p.g(rewardedAdLoaderListener, "publisherListener");
        this.a = zuVar;
        this.b = rewardedAdLoaderListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(uq uqVar, IronSourceError ironSourceError) {
        wh.p.g(uqVar, "this$0");
        wh.p.g(ironSourceError, "$error");
        uqVar.b.onRewardedAdLoadFailed(ironSourceError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(RewardedAd rewardedAd, uq uqVar) {
        wh.p.g(rewardedAd, "$adObject");
        wh.p.g(uqVar, "this$0");
        IronLog.CALLBACK.info("RewardedAdLoaderListener.onRewardedAdLoaded adInfo: " + rewardedAd.getAdInfo());
        uqVar.b.onRewardedAdLoaded(rewardedAd);
    }

    @Override // com.ironsource.s0
    public void a(RewardedAd rewardedAd) {
        wh.p.g(rewardedAd, "adObject");
        this.a.a(new t10(rewardedAd, this));
    }

    @Override // com.ironsource.s0
    public void onAdLoadFailed(final IronSourceError ironSourceError) {
        wh.p.g(ironSourceError, "error");
        IronLog.CALLBACK.info("RewardedAdLoaderListener.onRewardedAdLoadFailed error: " + ironSourceError);
        this.a.a(new Runnable() { // from class: com.ironsource.u10
            @Override // java.lang.Runnable
            public final void run() {
                uq.a(this.a, ironSourceError);
            }
        });
    }
}
