package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class hd implements ld {
    private final jl a;
    private LevelPlayAdInfo b;
    private final p9 c;
    private final long d;

    public hd(jl jlVar, LevelPlayAdInfo levelPlayAdInfo, p9 p9Var) {
        wh.p.g(jlVar, "adInternal");
        wh.p.g(levelPlayAdInfo, "adInfo");
        wh.p.g(p9Var, "currentTimeProvider");
        this.a = jlVar;
        this.b = levelPlayAdInfo;
        this.c = p9Var;
        this.d = p9Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(hd hdVar, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(hdVar, "this$0");
        wh.p.g(levelPlayAdInfo, "$adInfo");
        kl klVarL = hdVar.a.l();
        if (klVarL != null) {
            klVarL.onAdInfoChanged(levelPlayAdInfo);
        }
    }

    private final long e() {
        return this.c.a() - this.d;
    }

    @Override // com.ironsource.ld
    public void a() {
        IronLog.INTERNAL.verbose(m1.a(this.a.g(), "onAdExpired", null, 2, null));
        this.a.a(dd.a.c);
    }

    @Override // com.ironsource.ld
    public void a(Activity activity, String str) {
        wh.p.g(activity, "activity");
        Placement placementA = this.a.g().a(this.a.e(), str);
        LevelPlayAdInfo levelPlayAdInfo = new LevelPlayAdInfo(this.b, str);
        this.b = levelPlayAdInfo;
        jl jlVar = this.a;
        jlVar.a(new jd(jlVar, levelPlayAdInfo));
        this.a.d().a(activity, placementA);
    }

    @Override // com.ironsource.ld
    public void a(LevelPlayAdError levelPlayAdError) {
        wh.p.g(levelPlayAdError, "error");
        this.a.a("onAdDisplayFailed on loaded state with error: " + levelPlayAdError.getErrorMessage());
    }

    @Override // com.ironsource.ld
    public void b() {
        this.a.a("onAdDisplayed on loaded state");
    }

    @Override // com.ironsource.ld
    public LevelPlayAdInfo c() {
        return this.b;
    }

    @Override // com.ironsource.ld
    public h1 d() {
        k8 k8VarA = this.a.m().u().a(this.a.i());
        return k8VarA.d() ? h1.a.c.a(k8VarA.e()) : h1.b.a;
    }

    @Override // com.ironsource.ld
    public void loadAd() {
        this.a.g().e().h().a(Long.valueOf(e()));
        this.a.a(this.b);
    }

    @Override // com.ironsource.ld
    public void onAdClicked() {
        this.a.a("onAdClicked on loaded state");
    }

    @Override // com.ironsource.ld
    public void onAdClosed() {
        this.a.a("onAdClosed on loaded state");
    }

    @Override // com.ironsource.ld
    public void onAdInfoChanged(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        m1 m1VarG = this.a.g();
        IronLog.INTERNAL.verbose(m1.a(m1VarG, "onAdInfoChanged adInfo: " + levelPlayAdInfo, null, 2, null));
        m1VarG.e().h().a(this.b, levelPlayAdInfo);
        this.b = levelPlayAdInfo;
        m1VarG.e(new cz(this, levelPlayAdInfo));
    }

    @Override // com.ironsource.ld
    public void onAdLoadFailed(LevelPlayAdError levelPlayAdError) {
        wh.p.g(levelPlayAdError, "error");
        this.a.a("onAdLoadFailed on loaded state with error: " + levelPlayAdError.getErrorMessage());
    }

    @Override // com.ironsource.ld
    public void onAdLoaded(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.a.a("onAdLoaded on loaded state");
    }
}
