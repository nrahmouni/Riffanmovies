package com.unity3d.ironsourceads.banner;

import com.ironsource.e7;
import com.ironsource.fm;
import com.ironsource.im;
import com.ironsource.lg;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.on;
import java.util.concurrent.Executor;
import tb.a;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class BannerAdLoader {
    public static final BannerAdLoader INSTANCE = new BannerAdLoader();
    private static final Executor a = lg.a.c();

    private BannerAdLoader() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(fm fmVar) {
        p.g(fmVar, "$loadTask");
        fmVar.start();
    }

    public static final void loadAd(BannerAdRequest bannerAdRequest, BannerAdLoaderListener bannerAdLoaderListener) {
        p.g(bannerAdRequest, "adRequest");
        p.g(bannerAdLoaderListener, "listener");
        IronLog.API.info("instanceId: " + bannerAdRequest.getInstanceId());
        INSTANCE.internalLoadAd$mediationsdk_release(a, new e7(bannerAdRequest, bannerAdLoaderListener, on.e.a(IronSource.AD_UNIT.BANNER), null, 8, null));
    }

    public final void internalLoadAd$mediationsdk_release(Executor executor, im imVar) {
        p.g(executor, "executor");
        p.g(imVar, "loadTaskProvider");
        executor.execute(new a(imVar.a()));
    }
}
