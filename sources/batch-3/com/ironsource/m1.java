package com.ironsource;

import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.Placement;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class m1 extends zl {
    private final IronSource.AD_UNIT b;
    private final au.b c;
    private final xb d;
    private final ai e;
    private final long f;

    public static final class a {
        public static final a a = new a();

        private a() {
        }

        public static final m1 a(IronSource.AD_UNIT ad_unit, c2.b bVar) {
            wh.p.g(ad_unit, "adFormat");
            wh.p.g(bVar, "level");
            return new m1(ad_unit, bVar);
        }
    }

    public m1(m1 m1Var, c2.b bVar) {
        wh.p.g(m1Var, "adTools");
        wh.p.g(bVar, "level");
        this.e = qm.r.d().t();
        this.f = TimeUnit.HOURS.toMillis(1L);
        IronSource.AD_UNIT ad_unit = m1Var.b;
        this.b = ad_unit;
        this.c = m1Var.c;
        this.d = new xb(ad_unit, bVar, m1Var.d.c(), null, 8, null);
    }

    public m1(IronSource.AD_UNIT ad_unit, c2.b bVar) {
        wh.p.g(ad_unit, "adFormat");
        wh.p.g(bVar, "level");
        this.e = qm.r.d().t();
        this.f = TimeUnit.HOURS.toMillis(1L);
        this.b = ad_unit;
        this.d = new xb(ad_unit, bVar, null, null, 12, null);
        au.b bVarA = au.a(ad_unit);
        wh.p.f(bVarA, "createLogFactory(adFormat)");
        this.c = bVarA;
    }

    public static /* synthetic */ String a(m1 m1Var, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLogMessage");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return m1Var.a(str, str2);
    }

    public final ISBannerSize a(LevelPlayAdSize levelPlayAdSize) {
        wh.p.g(levelPlayAdSize, "adSize");
        return new j1().b(levelPlayAdSize);
    }

    public final Placement a(LevelPlay.AdFormat adFormat, String str) {
        hl hlVarA;
        wh.p.g(adFormat, "adFormat");
        if (str == null || (hlVarA = this.e.a()) == null) {
            return null;
        }
        return hlVarA.c(adFormat, str);
    }

    public final Placement a(String str) {
        wh.p.g(str, "placementName");
        hl hlVarA = this.e.a();
        if (hlVarA == null) {
            throw new IllegalStateException("Error getting sdk configurations");
        }
        Placement placementC = hlVarA.c(LevelPlay.AdFormat.BANNER, str);
        if (placementC != null) {
            return placementC;
        }
        throw new IllegalStateException("Error getting placement");
    }

    public final String a(String str, String str2) {
        String strA = this.c.a(str, str2);
        wh.p.f(strA, "logFactory.createLogMessage(message, suffix)");
        return strA;
    }

    public final void a(Map<String, Object> map, ISBannerSize iSBannerSize) {
        wh.p.g(map, "data");
        wh.p.g(iSBannerSize, "size");
        com.ironsource.mediationsdk.l.a(map, iSBannerSize);
    }

    public final long b(LevelPlay.AdFormat adFormat) {
        wh.p.g(adFormat, "adFormat");
        hl hlVarA = this.e.a();
        return hlVarA != null ? hlVarA.b(adFormat) : this.f;
    }

    public final h7.b b(String str) {
        wh.p.g(str, "adUnitId");
        hl hlVarA = this.e.a();
        if (hlVarA != null) {
            return hlVarA.a(str);
        }
        throw new IllegalStateException("Error getting sdk configurations");
    }

    public final com.ironsource.lifecycle.b b() {
        com.ironsource.lifecycle.b bVarD = com.ironsource.lifecycle.b.d();
        wh.p.f(bVarD, "getInstance()");
        return bVarD;
    }

    public final rd.a b(LevelPlay.AdFormat adFormat, String str) {
        wh.p.g(adFormat, "adFormat");
        wh.p.g(str, "adUnitId");
        hl hlVarA = this.e.a();
        if (hlVarA != null) {
            return hlVarA.b(adFormat, str);
        }
        throw new IllegalStateException("Error getting sdk configurations");
    }

    public final String c() {
        return a(this, (String) null, (String) null, 3, (Object) null);
    }

    public final String c(String str) {
        return a(this, str, (String) null, 2, (Object) null);
    }

    public final IronSource.AD_UNIT d() {
        return this.b;
    }

    public final Placement d(String str) {
        wh.p.g(str, "placementName");
        hl hlVarA = this.e.a();
        if (hlVarA == null) {
            throw new IllegalStateException("Error getting sdk configurations");
        }
        Placement placementC = hlVarA.c(LevelPlay.AdFormat.NATIVE_AD, str);
        if (placementC != null) {
            return placementC;
        }
        throw new IllegalStateException("Error getting sdk configurations");
    }

    public final xb e() {
        return this.d;
    }

    public final int f() {
        return qm.r.d().k().a(this.b);
    }

    public final boolean g() {
        return qm.r.d().t().c();
    }
}
