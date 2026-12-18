package com.unity3d.ironsourceads.rewarded;

import com.ironsource.fm;
import com.ironsource.im;
import com.ironsource.lg;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.on;
import com.ironsource.vq;
import java.util.concurrent.Executor;
import vb.a;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class RewardedAdLoader {
    public static final RewardedAdLoader INSTANCE = new RewardedAdLoader();
    private static final Executor a = lg.a.c();

    private RewardedAdLoader() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(fm fmVar) {
        p.g(fmVar, "$loadTask");
        fmVar.start();
    }

    public static final void loadAd(RewardedAdRequest rewardedAdRequest, RewardedAdLoaderListener rewardedAdLoaderListener) {
        p.g(rewardedAdRequest, "adRequest");
        p.g(rewardedAdLoaderListener, "listener");
        IronLog.API.info("instanceId: " + rewardedAdRequest.getInstanceId());
        INSTANCE.internalLoadAd$mediationsdk_release(a, new vq(rewardedAdRequest, rewardedAdLoaderListener, on.e.a(IronSource.AD_UNIT.REWARDED_VIDEO), null, 8, null));
    }

    public final void internalLoadAd$mediationsdk_release(Executor executor, im imVar) {
        p.g(executor, "executor");
        p.g(imVar, "loadTaskProvider");
        executor.execute(new a(imVar.a()));
    }
}
