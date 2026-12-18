package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class g6 extends t0 {
    private final String s;
    private final List<NetworkSettings> t;
    private final t6 u;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public g6(String str, List<? extends NetworkSettings> list, t6 t6Var) {
        wh.p.g(t6Var, "configs");
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        n5 n5VarD = t6Var.d();
        wh.p.f(n5VarD, "configs.bannerAuctionSettings");
        super(ad_unit, str, list, n5VarD, t6Var.a(), (int) (t6Var.b() / ((long) y0.a.b)), t6Var.c(), t6Var.f(), -1, h6.b(t6Var), new g2(t6Var.j()), t6Var.e(), t6Var.l(), t6Var.n(), t6Var.m(), false, 32768, null);
        this.s = str;
        this.t = list;
        this.u = t6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ g6 a(g6 g6Var, String str, List list, t6 t6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = g6Var.s;
        }
        if ((i & 2) != 0) {
            list = g6Var.t;
        }
        if ((i & 4) != 0) {
            t6Var = g6Var.u;
        }
        return g6Var.a(str, list, t6Var);
    }

    public final g6 a(String str, List<? extends NetworkSettings> list, t6 t6Var) {
        wh.p.g(t6Var, "configs");
        return new g6(str, list, t6Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g6)) {
            return false;
        }
        g6 g6Var = (g6) obj;
        return wh.p.b(this.s, g6Var.s) && wh.p.b(this.t, g6Var.t) && wh.p.b(this.u, g6Var.u);
    }

    public int hashCode() {
        String str = this.s;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<NetworkSettings> list = this.t;
        return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.u.hashCode();
    }

    public List<NetworkSettings> j() {
        return this.t;
    }

    public String o() {
        return this.s;
    }

    public final String s() {
        return this.s;
    }

    public final List<NetworkSettings> t() {
        return this.t;
    }

    public String toString() {
        return "BannerAdManagerData(userId=" + this.s + ", providerList=" + this.t + ", configs=" + this.u + ')';
    }

    public final t6 u() {
        return this.u;
    }

    public final t6 v() {
        return this.u;
    }
}
