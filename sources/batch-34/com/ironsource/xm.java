package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.NotImplementedError;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class xm extends m implements ln, k2, w1 {
    private final an b;
    private final m1 c;
    private final hn d;
    private jn e;
    private LevelPlayAdInfo f;

    public xm(an anVar, m1 m1Var, hn hnVar) {
        wh.p.g(anVar, "listener");
        wh.p.g(m1Var, "adTools");
        wh.p.g(hnVar, "nativeAdProperties");
        this.b = anVar;
        this.c = m1Var;
        this.d = hnVar;
        this.f = i();
    }

    private final jn a(m1 m1Var, hn hnVar) {
        IronLog.INTERNAL.verbose();
        return new jn(m1Var, kn.y.a(hnVar, h().a()), this);
    }

    private final LevelPlayAdInfo i() {
        String string = this.d.b().toString();
        wh.p.f(string, "nativeAdProperties.adId.toString()");
        String strC = this.d.c();
        String string2 = this.d.a().toString();
        wh.p.f(string2, "nativeAdProperties.adFormat.toString()");
        return new LevelPlayAdInfo(string, strC, string2, null, null, null, null, 120, null);
    }

    public void a(IronSourceError ironSourceError) {
        this.b.onNativeAdLoadFailed(ironSourceError);
    }

    public final void a(um umVar) {
        wh.p.g(umVar, "nativeAdBinder");
        jn jnVar = this.e;
        if (jnVar == null) {
            wh.p.y("nativeAdUnit");
            jnVar = null;
        }
        jnVar.a(new cn(umVar), this);
    }

    public void b() {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    public void b(IronSourceError ironSourceError) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    public void c() {
        this.b.b(this.f);
    }

    public void c(r1 r1Var) {
        wh.p.g(r1Var, "adUnitCallback");
        LevelPlayAdInfo levelPlayAdInfoC = r1Var.c();
        if (levelPlayAdInfoC != null) {
            this.f = levelPlayAdInfoC;
            this.b.a(levelPlayAdInfoC);
        }
    }

    public final void j() {
        this.f = i();
        jn jnVar = this.e;
        if (jnVar == null) {
            wh.p.y("nativeAdUnit");
            jnVar = null;
        }
        jnVar.a(true);
    }

    public final void k() {
        jn jnVarA = a(this.c, this.d);
        this.e = jnVarA;
        if (jnVarA == null) {
            wh.p.y("nativeAdUnit");
            jnVarA = null;
        }
        jnVarA.a(this);
    }
}
