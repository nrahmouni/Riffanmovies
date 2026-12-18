package com.ironsource;

import android.app.Activity;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class id implements ld {
    private final jl a;
    private final p9 b;
    private final long c;
    private final LevelPlayAdInfo d;

    public id(jl jlVar, p9 p9Var) {
        wh.p.g(jlVar, "adInternal");
        wh.p.g(p9Var, "currentTimeProvider");
        this.a = jlVar;
        this.b = p9Var;
        this.c = p9Var.a();
        String string = jlVar.f().toString();
        wh.p.f(string, "adInternal.adId.toString()");
        this.d = new LevelPlayAdInfo(string, jlVar.i(), jlVar.e().toString(), null, null, null, null, 120, null);
    }

    @Override // com.ironsource.ld
    public void a() {
        this.a.a("onAdExpired on loading state");
    }

    @Override // com.ironsource.ld
    public void a(Activity activity, String str) {
        wh.p.g(activity, "activity");
        String string = this.a.f().toString();
        wh.p.f(string, "adInternal.adId.toString()");
        this.a.a(new LevelPlayAdError(string, this.a.i(), 628, "Show is called while loading ad"), this.d);
    }

    @Override // com.ironsource.ld
    public void a(LevelPlayAdError levelPlayAdError) {
        wh.p.g(levelPlayAdError, "error");
        this.a.a("onAdDisplayFailed on loading state with error: " + levelPlayAdError.getErrorMessage());
    }

    @Override // com.ironsource.ld
    public void b() {
        this.a.a("onAdDisplayed on loading state");
    }

    @Override // com.ironsource.ld
    public LevelPlayAdInfo c() {
        return this.d;
    }

    @Override // com.ironsource.ld
    public h1 d() {
        return new h1.a("Ad is loading");
    }

    @Override // com.ironsource.ld
    public void loadAd() {
        String string = this.a.f().toString();
        wh.p.f(string, "adInternal.adId.toString()");
        this.a.a(new LevelPlayAdError(string, this.a.i(), 627, "Load is already called"), this.b.a() - this.c);
    }

    @Override // com.ironsource.ld
    public void onAdClicked() {
        this.a.a("onAdClicked on loading state");
    }

    @Override // com.ironsource.ld
    public void onAdClosed() {
        this.a.a("onAdClosed on loading state");
    }

    @Override // com.ironsource.ld
    public void onAdInfoChanged(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.a.a("onAdInfoChanged on loading state");
    }

    @Override // com.ironsource.ld
    public void onAdLoadFailed(LevelPlayAdError levelPlayAdError) {
        wh.p.g(levelPlayAdError, "error");
        this.a.a(levelPlayAdError, this.b.a() - this.c);
        this.a.a(dd.a.e);
    }

    @Override // com.ironsource.ld
    public void onAdLoaded(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        jl jlVar = this.a;
        jlVar.a(new hd(jlVar, levelPlayAdInfo, this.b));
        this.a.a(levelPlayAdInfo);
    }
}
