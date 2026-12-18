package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ml {
    private final bg a;
    private final jl b;

    public static final class a implements v1 {
        public a() {
        }

        @Override // com.ironsource.v1
        public u1 a(boolean z, e1 e1Var) {
            wh.p.g(e1Var, "adProperties");
            return oj.z.a(e1Var, ml.this.a.t().a(), z);
        }
    }

    public ml(String str, jl.b bVar, m1 m1Var, bd bdVar, bg bgVar, p9 p9Var, pf pfVar) {
        wh.p.g(str, "adUnitId");
        wh.p.g(bVar, "config");
        wh.p.g(m1Var, "adTools");
        wh.p.g(bdVar, "adControllerFactory");
        wh.p.g(bgVar, "provider");
        wh.p.g(p9Var, "currentTimeProvider");
        wh.p.g(pfVar, "idFactory");
        this.a = bgVar;
        this.b = new jl(LevelPlay.AdFormat.INTERSTITIAL, str, bVar, m1Var, bdVar, a(), bgVar, p9Var, pfVar);
    }

    private final v1 a() {
        return new a();
    }

    public final void a(Activity activity, String str) {
        wh.p.g(activity, "activity");
        IronLog.API.info("LevelPlayInterstitialAd.showAd() placementName: " + str);
        this.b.a(activity, str);
    }

    public final void a(LevelPlayInterstitialAdListener levelPlayInterstitialAdListener) {
        IronLog.API.info("LevelPlayInterstitialAd.setListener()");
        this.b.a(levelPlayInterstitialAdListener != null ? nl.b(levelPlayInterstitialAdListener) : null);
    }

    public final String b() {
        String string = this.b.f().toString();
        wh.p.f(string, "fullScreenAdInternal.adId.toString()");
        return string;
    }

    public final boolean c() {
        IronLog.API.info("LevelPlayInterstitialAd.isAdReady()");
        return this.b.n();
    }

    public final void d() {
        IronLog.API.info("LevelPlayInterstitialAd.loadAd()");
        this.b.o();
    }
}
