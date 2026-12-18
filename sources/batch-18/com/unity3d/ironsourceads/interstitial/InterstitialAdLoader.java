package com.unity3d.ironsourceads.interstitial;

import com.ironsource.fm;
import com.ironsource.im;
import com.ironsource.kj;
import com.ironsource.lg;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.on;
import java.util.concurrent.Executor;
import ub.a;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class InterstitialAdLoader {
    public static final InterstitialAdLoader INSTANCE = new InterstitialAdLoader();
    private static final Executor a = lg.a.c();

    private InterstitialAdLoader() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(fm fmVar) {
        p.g(fmVar, "$loadTask");
        fmVar.start();
    }

    public static final void loadAd(InterstitialAdRequest interstitialAdRequest, InterstitialAdLoaderListener interstitialAdLoaderListener) {
        p.g(interstitialAdRequest, "adRequest");
        p.g(interstitialAdLoaderListener, "listener");
        IronLog.API.info("instanceId: " + interstitialAdRequest.getInstanceId());
        INSTANCE.internalLoadAd$mediationsdk_release(a, new kj(interstitialAdRequest, interstitialAdLoaderListener, on.e.a(IronSource.AD_UNIT.INTERSTITIAL), null, 8, null));
    }

    public final void internalLoadAd$mediationsdk_release(Executor executor, im imVar) {
        p.g(executor, "executor");
        p.g(imVar, "loadTaskProvider");
        executor.execute(new a(imVar.a()));
    }
}
