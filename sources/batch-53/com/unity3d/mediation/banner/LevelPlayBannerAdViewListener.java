package com.unity3d.mediation.banner;

import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface LevelPlayBannerAdViewListener {
    default void onAdClicked(LevelPlayAdInfo levelPlayAdInfo) {
        p.g(levelPlayAdInfo, "adInfo");
    }

    default void onAdCollapsed(LevelPlayAdInfo levelPlayAdInfo) {
        p.g(levelPlayAdInfo, "adInfo");
    }

    default void onAdDisplayFailed(LevelPlayAdInfo levelPlayAdInfo, LevelPlayAdError levelPlayAdError) {
        p.g(levelPlayAdInfo, "adInfo");
        p.g(levelPlayAdError, "error");
    }

    default void onAdDisplayed(LevelPlayAdInfo levelPlayAdInfo) {
        p.g(levelPlayAdInfo, "adInfo");
    }

    default void onAdExpanded(LevelPlayAdInfo levelPlayAdInfo) {
        p.g(levelPlayAdInfo, "adInfo");
    }

    default void onAdLeftApplication(LevelPlayAdInfo levelPlayAdInfo) {
        p.g(levelPlayAdInfo, "adInfo");
    }

    void onAdLoadFailed(LevelPlayAdError levelPlayAdError);

    void onAdLoaded(LevelPlayAdInfo levelPlayAdInfo);
}
