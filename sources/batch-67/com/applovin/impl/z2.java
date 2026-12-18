package com.applovin.impl;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class z2 implements MaxAdListener, MaxRewardedAdListener, MaxAdViewAdListener, MaxAdRevenueListener, com.applovin.impl.mediation.ads.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.mediation.ads.a.a f78a;

    public void onAdClicked(MaxAd maxAd) {
        l2.a(this.f78a, maxAd);
    }

    public void onAdCollapsed(MaxAd maxAd) {
        l2.b(this.f78a, maxAd);
    }

    public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        l2.a(this.f78a, maxAd, maxError);
    }

    public void onAdDisplayed(MaxAd maxAd) {
        l2.c(this.f78a, maxAd);
    }

    public void onAdExpanded(MaxAd maxAd) {
        l2.d(this.f78a, maxAd);
    }

    public void onAdHidden(MaxAd maxAd) {
        l2.e(this.f78a, maxAd);
    }

    public void onAdRequestStarted(String str) {
        l2.a(this.f78a, str);
    }

    public void onAdRevenuePaid(MaxAd maxAd) {
        l2.a(this.f78a, maxAd);
    }

    public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
        l2.a(this.f78a, maxAd, maxReward);
    }

    public z2(com.applovin.impl.mediation.ads.a.a aVar) {
        this.f78a = aVar;
    }
}
