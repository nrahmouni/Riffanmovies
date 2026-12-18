package com.ironsource;

import android.content.Context;
import android.os.Handler;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.testSuite.TestSuiteActivity;
import com.unity3d.mediation.banner.LevelPlayBannerAdView;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAd;
import com.unity3d.mediation.rewarded.LevelPlayRewardedAd;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class mu implements du.c, du.d, du.b {
    private final ji.a a;
    private final WeakReference<TestSuiteActivity> b;
    private final Handler c;
    private final AtomicReference<LevelPlayBannerAdView> d;
    private final AtomicReference<LevelPlayInterstitialAd> e;
    private final AtomicReference<LevelPlayRewardedAd> f;

    public mu(TestSuiteActivity testSuiteActivity, Handler handler) {
        wh.p.g(testSuiteActivity, "activity");
        wh.p.g(handler, "handler");
        this.a = qm.r.a().s();
        this.b = new WeakReference<>(testSuiteActivity);
        this.c = handler;
        this.d = new AtomicReference<>();
        this.e = new AtomicReference<>();
        this.f = new AtomicReference<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(TestSuiteActivity testSuiteActivity, LevelPlayBannerAdView levelPlayBannerAdView) {
        wh.p.g(testSuiteActivity, "$testSuiteActivity");
        wh.p.g(levelPlayBannerAdView, "$banner");
        testSuiteActivity.getContainer().addView(levelPlayBannerAdView, vu.a.a((Context) testSuiteActivity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(TestSuiteActivity testSuiteActivity, LevelPlayBannerAdView levelPlayBannerAdView) {
        wh.p.g(testSuiteActivity, "$testSuiteActivity");
        wh.p.g(levelPlayBannerAdView, "$it");
        testSuiteActivity.getContainer().removeView(levelPlayBannerAdView);
    }

    private final TestSuiteActivity f() {
        return this.b.get();
    }

    public void a(double d) {
        LevelPlayBannerAdView levelPlayBannerAdView;
        TestSuiteActivity testSuiteActivityF = f();
        if (testSuiteActivityF == null || (levelPlayBannerAdView = this.d.get()) == null || levelPlayBannerAdView.getParent() != null) {
            return;
        }
        this.c.post(new m00(testSuiteActivityF, levelPlayBannerAdView));
    }

    public void a(ju juVar) {
        wh.p.g(juVar, "loadAdConfig");
        this.a.a(juVar);
        AtomicReference<LevelPlayInterstitialAd> atomicReference = this.e;
        String strA = juVar.a();
        if (strA == null) {
            strA = VersionInfo.MAVEN_GROUP;
        }
        LevelPlayInterstitialAd levelPlayInterstitialAd = new LevelPlayInterstitialAd(strA);
        levelPlayInterstitialAd.setListener(new ou());
        levelPlayInterstitialAd.loadAd();
        atomicReference.set(levelPlayInterstitialAd);
    }

    public void a(ju juVar, String str, int i, int i2) {
        wh.p.g(juVar, "loadAdConfig");
        wh.p.g(str, "description");
        b();
        TestSuiteActivity testSuiteActivityF = f();
        if (testSuiteActivityF != null) {
            this.a.a(juVar);
            LevelPlayBannerAdView.Config configBuild = new LevelPlayBannerAdView.Config.Builder().setAdSize(qu.a.b(str, i, i2)).build();
            AtomicReference<LevelPlayBannerAdView> atomicReference = this.d;
            String strA = juVar.a();
            if (strA == null) {
                strA = VersionInfo.MAVEN_GROUP;
            }
            LevelPlayBannerAdView levelPlayBannerAdView = new LevelPlayBannerAdView(testSuiteActivityF, strA, configBuild);
            levelPlayBannerAdView.setBannerListener(new nu());
            levelPlayBannerAdView.pauseAutoRefresh();
            levelPlayBannerAdView.loadAd();
            atomicReference.set(levelPlayBannerAdView);
        }
    }

    public boolean a() {
        LevelPlayRewardedAd levelPlayRewardedAd = this.f.get();
        if (levelPlayRewardedAd != null) {
            return levelPlayRewardedAd.isAdReady();
        }
        return false;
    }

    public void b() {
        LevelPlayBannerAdView andSet;
        TestSuiteActivity testSuiteActivityF = f();
        if (testSuiteActivityF == null || (andSet = this.d.getAndSet(null)) == null) {
            return;
        }
        andSet.destroy();
        this.c.post(new n00(testSuiteActivityF, andSet));
    }

    public void b(ju juVar) {
        wh.p.g(juVar, "loadAdConfig");
        this.a.a(juVar);
        AtomicReference<LevelPlayRewardedAd> atomicReference = this.f;
        String strA = juVar.a();
        if (strA == null) {
            strA = VersionInfo.MAVEN_GROUP;
        }
        LevelPlayRewardedAd levelPlayRewardedAd = new LevelPlayRewardedAd(strA);
        levelPlayRewardedAd.setListener(new pu());
        levelPlayRewardedAd.loadAd();
        atomicReference.set(levelPlayRewardedAd);
    }

    public void c() {
        TestSuiteActivity testSuiteActivityF = f();
        if (testSuiteActivityF != null) {
            LevelPlayInterstitialAd levelPlayInterstitialAd = this.e.get();
            wh.p.f(levelPlayInterstitialAd, "interstitialAdRef.get()");
            LevelPlayInterstitialAd.showAd$default(levelPlayInterstitialAd, testSuiteActivityF, null, 2, null);
        }
    }

    public void d() {
        TestSuiteActivity testSuiteActivityF = f();
        if (testSuiteActivityF != null) {
            LevelPlayRewardedAd levelPlayRewardedAd = this.f.get();
            wh.p.f(levelPlayRewardedAd, "rewardedAdRef.get()");
            LevelPlayRewardedAd.showAd$default(levelPlayRewardedAd, testSuiteActivityF, null, 2, null);
        }
    }

    public boolean e() {
        LevelPlayInterstitialAd levelPlayInterstitialAd = this.e.get();
        if (levelPlayInterstitialAd != null) {
            return levelPlayInterstitialAd.isAdReady();
        }
        return false;
    }
}
