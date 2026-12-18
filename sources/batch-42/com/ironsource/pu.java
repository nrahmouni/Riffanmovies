package com.ironsource;

import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.model.Placement;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class pu implements LevelPlayRewardedAdListener {
    public void onAdClicked(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        hq.a().a(new Placement(0, levelPlayAdInfo.getPlacementName(), false, VersionInfo.MAVEN_GROUP, 0, null), vu.a.a(levelPlayAdInfo));
    }

    public void onAdClosed(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        hq.a().b(vu.a.a(levelPlayAdInfo));
    }

    public void onAdDisplayFailed(LevelPlayAdError levelPlayAdError, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdError, "error");
        wh.p.g(levelPlayAdInfo, "adInfo");
        hq hqVarA = hq.a();
        vu vuVar = vu.a;
        hqVarA.a(vuVar.a(levelPlayAdError), vuVar.a(levelPlayAdInfo));
    }

    public void onAdDisplayed(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        hq.a().c(vu.a.a(levelPlayAdInfo));
    }

    public void onAdLoadFailed(LevelPlayAdError levelPlayAdError) {
        wh.p.g(levelPlayAdError, "error");
        hq.a().a(vu.a.a(levelPlayAdError));
    }

    public void onAdLoaded(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        hq.a().d(vu.a.a(levelPlayAdInfo));
    }

    public void onAdRewarded(LevelPlayReward levelPlayReward, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayReward, "reward");
        wh.p.g(levelPlayAdInfo, "adInfo");
        hq.a().b(new Placement(0, levelPlayAdInfo.getPlacementName(), false, levelPlayReward.getName(), levelPlayReward.getAmount(), null), vu.a.a(levelPlayAdInfo));
    }
}
