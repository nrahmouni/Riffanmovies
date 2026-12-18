package com.ironsource;

import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.banner.LevelPlayBannerAdViewListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class nu implements LevelPlayBannerAdViewListener {
    public void onAdClicked(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        s5.a().b(vu.a.a(levelPlayAdInfo));
    }

    public void onAdDisplayed(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        s5.a().f(vu.a.a(levelPlayAdInfo));
    }

    public void onAdLeftApplication(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        s5.a().c(vu.a.a(levelPlayAdInfo));
    }

    public void onAdLoadFailed(LevelPlayAdError levelPlayAdError) {
        wh.p.g(levelPlayAdError, "error");
        s5.a().a(vu.a.a(levelPlayAdError));
    }

    public void onAdLoaded(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        s5.a().d(vu.a.a(levelPlayAdInfo));
    }
}
