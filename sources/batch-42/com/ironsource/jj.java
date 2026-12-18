package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.interstitial.InterstitialAd;
import com.unity3d.ironsourceads.interstitial.InterstitialAdLoaderListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class jj implements s0<InterstitialAd> {
    private final zu a;
    private final InterstitialAdLoaderListener b;

    public jj(zu zuVar, InterstitialAdLoaderListener interstitialAdLoaderListener) {
        wh.p.g(zuVar, "threadManager");
        wh.p.g(interstitialAdLoaderListener, "publisherListener");
        this.a = zuVar;
        this.b = interstitialAdLoaderListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(IronSourceError ironSourceError, jj jjVar) {
        wh.p.g(ironSourceError, "$error");
        wh.p.g(jjVar, "this$0");
        IronLog.CALLBACK.info("InterstitialAdLoaderListener.onInterstitialAdLoadFailed error: " + ironSourceError);
        jjVar.b.onInterstitialAdLoadFailed(ironSourceError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(InterstitialAd interstitialAd, jj jjVar) {
        wh.p.g(interstitialAd, "$adObject");
        wh.p.g(jjVar, "this$0");
        IronLog.CALLBACK.info("InterstitialAdLoaderListener.onInterstitialAdLoaded adInfo: " + interstitialAd.getAdInfo());
        jjVar.b.onInterstitialAdLoaded(interstitialAd);
    }

    @Override // com.ironsource.s0
    public void a(final InterstitialAd interstitialAd) {
        wh.p.g(interstitialAd, "adObject");
        this.a.a(new Runnable() { // from class: com.ironsource.iz
            @Override // java.lang.Runnable
            public final void run() {
                jj.a(interstitialAd, this);
            }
        });
    }

    @Override // com.ironsource.s0
    public void onAdLoadFailed(final IronSourceError ironSourceError) {
        wh.p.g(ironSourceError, "error");
        this.a.a(new Runnable() { // from class: com.ironsource.jz
            @Override // java.lang.Runnable
            public final void run() {
                jj.a(ironSourceError, this);
            }
        });
    }
}
