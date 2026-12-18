package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class jd implements ld {
    private final jl a;
    private final LevelPlayAdInfo b;

    public jd(jl jlVar, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(jlVar, "adInternal");
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.a = jlVar;
        this.b = levelPlayAdInfo;
    }

    private final ld a(LevelPlayAdError levelPlayAdError, LevelPlayAdInfo levelPlayAdInfo) {
        if (!za.a.a(vu.a.a(levelPlayAdError))) {
            return new dd(this.a, dd.a.d);
        }
        jl jlVar = this.a;
        return new hd(jlVar, levelPlayAdInfo, jlVar.k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(jd jdVar) {
        wh.p.g(jdVar, "this$0");
        kl klVarL = jdVar.a.l();
        if (klVarL != null) {
            klVarL.onAdDisplayed(jdVar.b);
        }
    }

    @Override // com.ironsource.ld
    public void a() {
        this.a.a("onAdExpired on showing state");
    }

    @Override // com.ironsource.ld
    public void a(Activity activity, String str) {
        wh.p.g(activity, "activity");
        String string = this.a.f().toString();
        wh.p.f(string, "adInternal.adId.toString()");
        this.a.a(new LevelPlayAdError(string, this.a.i(), 630, "Ad is already showing"), this.b);
    }

    @Override // com.ironsource.ld
    public void a(LevelPlayAdError levelPlayAdError) {
        wh.p.g(levelPlayAdError, "error");
        this.a.a(a(levelPlayAdError, this.b));
        this.a.a(levelPlayAdError, this.b);
    }

    @Override // com.ironsource.ld
    public void b() {
        m1 m1VarG = this.a.g();
        IronLog.INTERNAL.verbose(m1.a(m1VarG, "onAdDisplayed adInfo: " + this.b, null, 2, null));
        m1VarG.e().h().e();
        jl jlVar = this.a;
        jlVar.a(new kd(jlVar, this.b));
        m1VarG.e(new Runnable() { // from class: com.ironsource.hz
            @Override // java.lang.Runnable
            public final void run() {
                jd.a(this.a);
            }
        });
    }

    @Override // com.ironsource.ld
    public LevelPlayAdInfo c() {
        return this.b;
    }

    @Override // com.ironsource.ld
    public h1 d() {
        return new h1.a("ad is showing");
    }

    @Override // com.ironsource.ld
    public void loadAd() {
        String string = this.a.f().toString();
        wh.p.f(string, "adInternal.adId.toString()");
        jl.a(this.a, new LevelPlayAdError(string, this.a.i(), 629, "Load is called while ad is showing"), 0L, 2, null);
    }

    @Override // com.ironsource.ld
    public void onAdClicked() {
        this.a.a("onAdClicked on showing state");
    }

    @Override // com.ironsource.ld
    public void onAdClosed() {
        this.a.a("onAdClosed on showing state");
    }

    @Override // com.ironsource.ld
    public void onAdInfoChanged(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.a.a("onAdInfoChanged on showing state");
    }

    @Override // com.ironsource.ld
    public void onAdLoadFailed(LevelPlayAdError levelPlayAdError) {
        wh.p.g(levelPlayAdError, "error");
        this.a.a("onAdLoadFailed on showing state with error: " + levelPlayAdError.getErrorMessage());
    }

    @Override // com.ironsource.ld
    public void onAdLoaded(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.a.a("onAdLoaded on showing state");
    }
}
