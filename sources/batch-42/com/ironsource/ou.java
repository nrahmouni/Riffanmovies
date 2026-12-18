package com.ironsource;

import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ou implements LevelPlayInterstitialAdListener {
    public void onAdClicked(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        wg.a().b(vu.a.a(levelPlayAdInfo));
    }

    public void onAdClosed(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        wg.a().c(vu.a.a(levelPlayAdInfo));
    }

    public void onAdDisplayFailed(LevelPlayAdError levelPlayAdError, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdError, "error");
        wh.p.g(levelPlayAdInfo, "adInfo");
        wg wgVarA = wg.a();
        vu vuVar = vu.a;
        wgVarA.a(vuVar.a(levelPlayAdError), vuVar.a(levelPlayAdInfo));
    }

    public void onAdDisplayed(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        wg.a().f(vu.a.a(levelPlayAdInfo));
    }

    public void onAdLoadFailed(LevelPlayAdError levelPlayAdError) {
        wh.p.g(levelPlayAdError, "error");
        wg.a().a(vu.a.a(levelPlayAdError));
    }

    public void onAdLoaded(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        wg.a().e(vu.a.a(levelPlayAdInfo));
    }
}
