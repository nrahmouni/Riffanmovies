package com.fyber.inneractive.sdk.dv.rewarded;

import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAdCallback;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f extends RewardedAdCallback {
    public final /* synthetic */ g a;

    public final void onRewardedAdFailedToShow(int i) {
    }

    public f(g gVar) {
        this.a = gVar;
    }

    public final void onRewardedAdClosed() {
        com.fyber.inneractive.sdk.dv.interstitial.a aVar = ((com.fyber.inneractive.sdk.a) this.a).j;
        if (aVar != null) {
            aVar.g();
        }
    }

    public final void onRewardedAdOpened() {
        com.fyber.inneractive.sdk.dv.interstitial.a aVar = ((com.fyber.inneractive.sdk.a) this.a).j;
        if (aVar != null) {
            aVar.u();
        }
    }

    public final void onUserEarnedReward(RewardItem rewardItem) {
        com.fyber.inneractive.sdk.dv.interstitial.a aVar = ((com.fyber.inneractive.sdk.a) this.a).j;
        if (aVar != null) {
            aVar.onReward();
        }
    }
}
