package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.banner.BannerAdLoaderListener;
import com.unity3d.ironsourceads.banner.BannerAdView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class d7 implements s0<BannerAdView> {
    private final zu a;
    private final BannerAdLoaderListener b;

    public d7(zu zuVar, BannerAdLoaderListener bannerAdLoaderListener) {
        wh.p.g(zuVar, "threadManager");
        wh.p.g(bannerAdLoaderListener, "publisherListener");
        this.a = zuVar;
        this.b = bannerAdLoaderListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(IronSourceError ironSourceError, d7 d7Var) {
        wh.p.g(ironSourceError, "$error");
        wh.p.g(d7Var, "this$0");
        IronLog.CALLBACK.info("BannerAdLoaderListener.onBannerAdLoadFailed error: " + ironSourceError);
        d7Var.b.onBannerAdLoadFailed(ironSourceError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(BannerAdView bannerAdView, d7 d7Var) {
        wh.p.g(bannerAdView, "$adObject");
        wh.p.g(d7Var, "this$0");
        IronLog.CALLBACK.info("BannerAdLoaderListener.onBannerAdLoaded adInfo: " + bannerAdView.getAdInfo());
        d7Var.b.onBannerAdLoaded(bannerAdView);
    }

    public void a(BannerAdView bannerAdView) {
        wh.p.g(bannerAdView, "adObject");
        this.a.a(new ox(bannerAdView, this));
    }

    public void onAdLoadFailed(IronSourceError ironSourceError) {
        wh.p.g(ironSourceError, "error");
        this.a.a(new px(ironSourceError, this));
    }
}
