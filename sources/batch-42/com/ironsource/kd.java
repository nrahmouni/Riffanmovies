package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class kd implements ld {
    private final jl a;
    private final LevelPlayAdInfo b;

    public kd(jl jlVar, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(jlVar, "adInternal");
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.a = jlVar;
        this.b = levelPlayAdInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(kd kdVar) {
        wh.p.g(kdVar, "this$0");
        kl klVarL = kdVar.a.l();
        if (klVarL != null) {
            klVarL.onAdClicked(kdVar.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(kd kdVar) {
        wh.p.g(kdVar, "this$0");
        kdVar.a.a(dd.a.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(kd kdVar) {
        wh.p.g(kdVar, "this$0");
        kl klVarL = kdVar.a.l();
        if (klVarL != null) {
            klVarL.onAdClosed(kdVar.b);
        }
    }

    @Override // com.ironsource.ld
    public void a() {
        this.a.a("onAdExpired on shown state");
    }

    @Override // com.ironsource.ld
    public void a(Activity activity, String str) {
        wh.p.g(activity, "activity");
        String string = this.a.f().toString();
        wh.p.f(string, "adInternal.adId.toString()");
        this.a.a(new LevelPlayAdError(string, this.a.i(), 630, "Ad is already shown"), this.b);
    }

    @Override // com.ironsource.ld
    public void a(LevelPlayAdError levelPlayAdError) {
        wh.p.g(levelPlayAdError, "error");
        this.a.a("onAdDisplayFailed on shown state with error: " + levelPlayAdError.getErrorMessage());
    }

    @Override // com.ironsource.ld
    public void b() {
        this.a.a("onAdDisplayed on shown state");
    }

    @Override // com.ironsource.ld
    public LevelPlayAdInfo c() {
        return this.b;
    }

    @Override // com.ironsource.ld
    public h1 d() {
        return new h1.a("ad is shown");
    }

    @Override // com.ironsource.ld
    public void loadAd() {
        String string = this.a.f().toString();
        wh.p.f(string, "adInternal.adId.toString()");
        jl.a(this.a, new LevelPlayAdError(string, this.a.i(), 629, "Load is called while ad is shown"), 0L, 2, null);
    }

    @Override // com.ironsource.ld
    public void onAdClicked() {
        IronLog.INTERNAL.verbose(m1.a(this.a.g(), "onAdClicked adInfo: " + this.b, null, 2, null));
        this.a.g().e(new Runnable() { // from class: com.ironsource.h00
            @Override // java.lang.Runnable
            public final void run() {
                kd.a(this.a);
            }
        });
    }

    @Override // com.ironsource.ld
    public void onAdClosed() {
        IronLog.INTERNAL.verbose(m1.a(this.a.g(), "onAdClosed adInfo: " + this.b, null, 2, null));
        this.a.g().d(new i00(this));
        this.a.g().e(new j00(this));
    }

    @Override // com.ironsource.ld
    public void onAdInfoChanged(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.a.a("onAdInfoChanged on shown state");
    }

    @Override // com.ironsource.ld
    public void onAdLoadFailed(LevelPlayAdError levelPlayAdError) {
        wh.p.g(levelPlayAdError, "error");
        this.a.a("onAdLoadFailed on shown state with error: " + levelPlayAdError.getErrorMessage());
    }

    @Override // com.ironsource.ld
    public void onAdLoaded(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.a.a("onAdLoaded on shown state");
    }
}
