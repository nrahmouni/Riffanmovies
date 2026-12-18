package com.ironsource;

import com.ironsource.mediationsdk.testSuite.TestSuiteActivity;
import com.unity3d.mediation.banner.LevelPlayBannerAdView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class m00 implements Runnable {
    public final /* synthetic */ TestSuiteActivity a;
    public final /* synthetic */ LevelPlayBannerAdView b;

    public /* synthetic */ m00(TestSuiteActivity testSuiteActivity, LevelPlayBannerAdView levelPlayBannerAdView) {
        this.a = testSuiteActivity;
        this.b = levelPlayBannerAdView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mu.c(this.a, this.b);
    }
}
