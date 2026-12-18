package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class u5 extends m implements n6, i7 {
    private final m1 b;
    private final i6 c;
    private final WeakReference<v5> d;
    private LevelPlayAdInfo e;
    private LevelPlayAdInfo f;
    private final h7 g;

    public u5(v5 v5Var, m1 m1Var, i6 i6Var, v6 v6Var) {
        wh.p.g(v5Var, "listener");
        wh.p.g(m1Var, "adTools");
        wh.p.g(i6Var, "bannerAdProperties");
        wh.p.g(v6Var, "bannerViewContainer");
        this.b = m1Var;
        this.c = i6Var;
        this.d = new WeakReference<>(v5Var);
        this.e = j();
        this.f = j();
        this.g = h7.c.a(m1Var, v6Var, m1Var.b(i6Var.c()), i6Var, this, i());
    }

    private final k6 a(m1 m1Var, i6 i6Var, boolean z) {
        IronLog.INTERNAL.verbose();
        return new k6(m1Var, l6.z.a(i6Var, h().a(), z), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k6 a(u5 u5Var, boolean z) {
        wh.p.g(u5Var, "this$0");
        return u5Var.a(u5Var.b, u5Var.c, z);
    }

    private final m6 i() {
        return new s10(this);
    }

    private final LevelPlayAdInfo j() {
        String string = this.c.b().toString();
        wh.p.f(string, "bannerAdProperties.adId.toString()");
        String strC = this.c.c();
        String string2 = this.c.a().toString();
        wh.p.f(string2, "bannerAdProperties.adFormat.toString()");
        return new LevelPlayAdInfo(string, strC, string2, null, null, null, null, 120, null);
    }

    @Override // com.ironsource.i7
    public void a(r1 r1Var) {
        wh.p.g(r1Var, "adUnitCallback");
        LevelPlayAdInfo levelPlayAdInfoC = r1Var.c();
        if (levelPlayAdInfoC != null) {
            this.f = levelPlayAdInfoC;
            v5 v5Var = this.d.get();
            if (v5Var != null) {
                v5Var.a(levelPlayAdInfoC, false);
            }
        }
    }

    @Override // com.ironsource.i2
    public void c() {
        v5 v5Var = this.d.get();
        if (v5Var != null) {
            v5Var.d(this.e);
        }
    }

    @Override // com.ironsource.i7
    public void c(IronSourceError ironSourceError) {
        v5 v5Var = this.d.get();
        if (v5Var != null) {
            String string = this.c.b().toString();
            wh.p.f(string, "bannerAdProperties.adId.toString()");
            v5Var.a(new LevelPlayAdError(ironSourceError, string, this.c.c()));
        }
    }

    @Override // com.ironsource.n6
    public /* bridge */ /* synthetic */ ih.s d() {
        m();
        return ih.s.a;
    }

    @Override // com.ironsource.i7
    public void d(IronSourceError ironSourceError) {
        v5 v5Var = this.d.get();
        if (v5Var != null) {
            LevelPlayAdInfo levelPlayAdInfo = this.e;
            String string = this.c.b().toString();
            wh.p.f(string, "bannerAdProperties.adId.toString()");
            v5Var.a(levelPlayAdInfo, new LevelPlayAdError(ironSourceError, string, this.c.c()));
        }
    }

    @Override // com.ironsource.n6
    public /* bridge */ /* synthetic */ ih.s e() {
        o();
        return ih.s.a;
    }

    @Override // com.ironsource.i7
    public void f() {
        this.e = this.f;
        this.f = j();
        v5 v5Var = this.d.get();
        if (v5Var != null) {
            v5Var.b(this.e);
        }
    }

    @Override // com.ironsource.n6
    public /* bridge */ /* synthetic */ ih.s g() {
        n();
        return ih.s.a;
    }

    public final void k() {
        this.g.c();
    }

    public final void l() {
        this.g.f();
    }

    public void m() {
        v5 v5Var = this.d.get();
        if (v5Var != null) {
            v5Var.e(this.e);
        }
    }

    public void n() {
        v5 v5Var = this.d.get();
        if (v5Var != null) {
            v5Var.c(this.e);
        }
    }

    public void o() {
        v5 v5Var = this.d.get();
        if (v5Var != null) {
            v5Var.a(this.e);
        }
    }

    public final void p() {
        this.g.g();
    }

    public final void q() {
        this.g.h();
    }
}
