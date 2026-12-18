package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.LevelPlayBannerListener;
import com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoManualListener;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ru {
    private final iu a;

    public static final class a implements LevelPlayInterstitialListener {
        public a() {
        }

        public void onAdClicked(AdInfo adInfo) {
            ru.this.a(su.f, IronSource.AD_UNIT.INTERSTITIAL, vu.a.a(adInfo));
        }

        public void onAdClosed(AdInfo adInfo) {
            ru.this.a(su.g, IronSource.AD_UNIT.INTERSTITIAL, vu.a.a(adInfo));
        }

        public void onAdLoadFailed(IronSourceError ironSourceError) {
            ru ruVar = ru.this;
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
            vu vuVar = vu.a;
            Object[] objArr = new Object[1];
            objArr[0] = ironSourceError != null ? ironSourceError.getErrorMessage() : null;
            ruVar.a(su.b, ad_unit, vuVar.a(objArr));
        }

        public void onAdOpened(AdInfo adInfo) {
            ru.this.a(su.c, IronSource.AD_UNIT.INTERSTITIAL, vu.a.a(adInfo));
        }

        public void onAdReady(AdInfo adInfo) {
            ru.this.a(su.a, IronSource.AD_UNIT.INTERSTITIAL, vu.a.a(adInfo));
        }

        public void onAdShowFailed(IronSourceError ironSourceError, AdInfo adInfo) {
            ru ruVar = ru.this;
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
            vu vuVar = vu.a;
            Object[] objArr = new Object[2];
            objArr[0] = ironSourceError != null ? ironSourceError.getErrorMessage() : null;
            objArr[1] = adInfo;
            ruVar.a(su.e, ad_unit, vuVar.a(objArr));
        }

        public void onAdShowSucceeded(AdInfo adInfo) {
            ru.this.a(su.d, IronSource.AD_UNIT.INTERSTITIAL, vu.a.a(adInfo));
        }
    }

    public static final class b implements LevelPlayRewardedVideoManualListener, LevelPlayRewardedVideoListener {
        public b() {
        }

        public void onAdAvailable(AdInfo adInfo) {
            ru.this.a(su.h, IronSource.AD_UNIT.REWARDED_VIDEO, vu.a.a(adInfo));
        }

        public void onAdClicked(Placement placement, AdInfo adInfo) {
            ru.this.a(su.f, IronSource.AD_UNIT.REWARDED_VIDEO, vu.a.a(qu.a.a(placement), adInfo));
        }

        public void onAdClosed(AdInfo adInfo) {
            ru.this.a(su.g, IronSource.AD_UNIT.REWARDED_VIDEO, vu.a.a(adInfo));
        }

        public void onAdLoadFailed(IronSourceError ironSourceError) {
            ru ruVar = ru.this;
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
            vu vuVar = vu.a;
            Object[] objArr = new Object[1];
            objArr[0] = ironSourceError != null ? ironSourceError.getErrorMessage() : null;
            ruVar.a(su.b, ad_unit, vuVar.a(objArr));
        }

        public void onAdOpened(AdInfo adInfo) {
            ru.this.a(su.c, IronSource.AD_UNIT.REWARDED_VIDEO, vu.a.a(adInfo));
        }

        public void onAdReady(AdInfo adInfo) {
            ru.this.a(su.a, IronSource.AD_UNIT.REWARDED_VIDEO, vu.a.a(adInfo));
        }

        public void onAdRewarded(Placement placement, AdInfo adInfo) {
            ru.this.a(su.i, IronSource.AD_UNIT.REWARDED_VIDEO, vu.a.a(qu.a.a(placement), adInfo));
        }

        public void onAdShowFailed(IronSourceError ironSourceError, AdInfo adInfo) {
            ru ruVar = ru.this;
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
            vu vuVar = vu.a;
            Object[] objArr = new Object[2];
            objArr[0] = ironSourceError != null ? ironSourceError.getErrorMessage() : null;
            objArr[1] = adInfo;
            ruVar.a(su.e, ad_unit, vuVar.a(objArr));
        }

        public void onAdUnavailable() {
            ru.this.a(su.n, IronSource.AD_UNIT.REWARDED_VIDEO, vu.a.a(new Object[0]));
        }
    }

    public static final class c implements LevelPlayBannerListener {
        public c() {
        }

        public void onAdClicked(AdInfo adInfo) {
            ru.this.a(su.f, IronSource.AD_UNIT.BANNER, vu.a.a(adInfo));
        }

        public void onAdLeftApplication(AdInfo adInfo) {
            ru.this.a(su.k, IronSource.AD_UNIT.BANNER, vu.a.a(adInfo));
        }

        public void onAdLoadFailed(IronSourceError ironSourceError) {
            ru ruVar = ru.this;
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
            vu vuVar = vu.a;
            Object[] objArr = new Object[1];
            objArr[0] = ironSourceError != null ? ironSourceError.getErrorMessage() : null;
            ruVar.a(su.b, ad_unit, vuVar.a(objArr));
        }

        public void onAdLoaded(AdInfo adInfo) {
            ru.this.a(su.j, IronSource.AD_UNIT.BANNER, vu.a.a(adInfo));
        }

        public void onAdScreenDismissed(AdInfo adInfo) {
            ru.this.a(su.m, IronSource.AD_UNIT.BANNER, vu.a.a(adInfo));
        }

        public void onAdScreenPresented(AdInfo adInfo) {
            ru.this.a(su.l, IronSource.AD_UNIT.BANNER, vu.a.a(adInfo));
        }
    }

    public ru(iu iuVar) {
        wh.p.g(iuVar, "javaScriptEvaluator");
        this.a = iuVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, IronSource.AD_UNIT ad_unit, List<? extends Object> list) {
        this.a.a(str, ad_unit, list);
    }

    private final void b() {
        qu quVar = qu.a;
        quVar.a((LevelPlayInterstitialListener) null);
        quVar.a((LevelPlayRewardedVideoBaseListener) null);
        quVar.a((LevelPlayBannerListener) null);
    }

    private final void c() {
        qu.a.i();
    }

    public final void a() {
        b();
        c();
    }

    public final void d() {
        qu quVar = qu.a;
        quVar.a(new a());
        quVar.a(new b());
        quVar.a(new c());
    }
}
