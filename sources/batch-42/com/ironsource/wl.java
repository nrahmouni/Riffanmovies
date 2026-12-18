package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class wl {
    private final jl a;

    public static final class a implements v1 {
        public final /* synthetic */ bg a;

        public a(bg bgVar) {
            this.a = bgVar;
        }

        @Override // com.ironsource.v1
        public u1 a(boolean z, e1 e1Var) {
            wh.p.g(e1Var, "adProperties");
            return wq.z.a(e1Var, this.a.t().a(), z);
        }
    }

    public wl(String str, jl.b bVar, m1 m1Var, bd bdVar, bg bgVar, p9 p9Var, pf pfVar) {
        wh.p.g(str, "adUnitId");
        wh.p.g(bVar, "config");
        wh.p.g(m1Var, "adTools");
        wh.p.g(bdVar, "adControllerFactory");
        wh.p.g(bgVar, "provider");
        wh.p.g(p9Var, "currentTimeProvider");
        wh.p.g(pfVar, "idFactory");
        this.a = new jl(LevelPlay.AdFormat.REWARDED, str, bVar, m1Var, bdVar, a(bgVar), bgVar, p9Var, pfVar);
    }

    private final a a(bg bgVar) {
        return new a(bgVar);
    }

    public final String a() {
        String string = this.a.f().toString();
        wh.p.f(string, "fullScreenAdInternal.adId.toString()");
        return string;
    }

    public final void a(Activity activity, String str) {
        wh.p.g(activity, "activity");
        IronLog.API.info("LevelPlayRewardedAd.showAd() placementName: " + str);
        this.a.a(activity, str);
    }

    public final void a(LevelPlayRewardedAdListener levelPlayRewardedAdListener) {
        IronLog.API.info("LevelPlayRewardedAd.setListener()");
        this.a.a(levelPlayRewardedAdListener != null ? xl.a(levelPlayRewardedAdListener) : null);
    }

    public final boolean b() {
        IronLog.API.info("LevelPlayRewardedAd.isAdReady()");
        return this.a.n();
    }

    public final void c() {
        IronLog.API.info("LevelPlayRewardedAd.loadAd()");
        this.a.o();
    }
}
