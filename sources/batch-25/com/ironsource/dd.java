package com.ironsource;

import android.app.Activity;
import com.leaf.library.R$styleable;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class dd implements ld {
    private final jl a;
    private final a b;
    private final LevelPlayAdInfo c;

    public enum a {
        Created,
        Closed,
        Expired,
        ShowFailed,
        LoadFailed
    }

    public dd(jl jlVar, a aVar) {
        wh.p.g(jlVar, "adInternal");
        wh.p.g(aVar, "status");
        this.a = jlVar;
        this.b = aVar;
        String string = jlVar.f().toString();
        wh.p.f(string, "adInternal.adId.toString()");
        this.c = new LevelPlayAdInfo(string, jlVar.i(), jlVar.e().toString(), null, null, null, null, R$styleable.AppCompatTheme_windowFixedHeightMajor, null);
    }

    public /* synthetic */ dd(jl jlVar, a aVar, int i, wh.i iVar) {
        this(jlVar, (i & 2) != 0 ? a.Created : aVar);
    }

    private final boolean e() {
        jl jlVar;
        LevelPlayAdError levelPlayAdError;
        if (this.a.i().length() == 0) {
            jlVar = this.a;
            String string = this.a.f().toString();
            wh.p.f(string, "adInternal.adId.toString()");
            levelPlayAdError = new LevelPlayAdError(string, this.a.i(), 624, "Ad unit ID should be specified");
        } else if (this.a.g().g()) {
            hl hlVarA = this.a.m().t().a();
            if (hlVarA != null && hlVarA.a(this.a.i(), this.a.e())) {
                return true;
            }
            jlVar = this.a;
            String string2 = this.a.f().toString();
            wh.p.f(string2, "adInternal.adId.toString()");
            levelPlayAdError = new LevelPlayAdError(string2, this.a.i(), 626, "Invalid ad unit id");
        } else {
            jlVar = this.a;
            String string3 = this.a.f().toString();
            wh.p.f(string3, "adInternal.adId.toString()");
            levelPlayAdError = new LevelPlayAdError(string3, this.a.i(), 625, "Load must be called after init success callback");
        }
        jl.a(jlVar, levelPlayAdError, 0L, 2, null);
        return false;
    }

    public void a() {
        this.a.a("onAdExpired on " + this.b + " state");
    }

    public void a(Activity activity, String str) {
        wh.p.g(activity, "activity");
        String str2 = this.b == a.Expired ? "Show called on expired ad" : "Show called before load success";
        String string = this.a.f().toString();
        wh.p.f(string, "adInternal.adId.toString()");
        this.a.a(new LevelPlayAdError(string, this.a.i(), 628, str2), this.c);
    }

    public void a(LevelPlayAdError levelPlayAdError) {
        wh.p.g(levelPlayAdError, qs.o);
        this.a.a("onAdDisplayFailed on " + this.b + " state with error: " + levelPlayAdError.getErrorMessage());
    }

    public void b() {
        this.a.a("onAdDisplayed on " + this.b + " state");
    }

    public LevelPlayAdInfo c() {
        return this.c;
    }

    public h1 d() {
        return new h1.a(this.b == a.Expired ? "ad is invalid due to loading time" : "load ad was not called");
    }

    public void loadAd() {
        if (e()) {
            this.a.p();
        }
    }

    public void onAdClicked() {
        this.a.a("onAdClicked on " + this.b + " state");
    }

    public void onAdClosed() {
        this.a.a("onAdClosed on " + this.b + " state");
    }

    public void onAdInfoChanged(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.a.a("onAdInfoChanged on " + this.b + " state");
    }

    public void onAdLoadFailed(LevelPlayAdError levelPlayAdError) {
        wh.p.g(levelPlayAdError, qs.o);
        this.a.a("onAdLoadFailed on " + this.b + " state with error: " + levelPlayAdError.getErrorMessage());
    }

    public void onAdLoaded(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        this.a.a("onAdLoaded on " + this.b + " state");
    }
}
