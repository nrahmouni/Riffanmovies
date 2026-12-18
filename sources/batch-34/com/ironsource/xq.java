package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class xq extends t0 {
    private final String s;
    private final List<NetworkSettings> t;
    private final cr u;
    private final boolean v;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public xq(String str, List<? extends NetworkSettings> list, cr crVar, boolean z) {
        wh.p.g(crVar, yg.p);
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
        n5 n5VarK = crVar.k();
        wh.p.f(n5VarK, "configs.rewardedVideoAuctionSettings");
        super(ad_unit, str, list, n5VarK, crVar.g(), crVar.h(), crVar.j(), crVar.b(), crVar.c(), yq.b(crVar, z), new g2(-1L), crVar.l(), crVar.f(), crVar.o(), crVar.n(), false, 32768, null);
        this.s = str;
        this.t = list;
        this.u = crVar;
        this.v = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ xq a(xq xqVar, String str, List list, cr crVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xqVar.s;
        }
        if ((i & 2) != 0) {
            list = xqVar.t;
        }
        if ((i & 4) != 0) {
            crVar = xqVar.u;
        }
        if ((i & 8) != 0) {
            z = xqVar.v;
        }
        return xqVar.a(str, list, crVar, z);
    }

    public final xq a(String str, List<? extends NetworkSettings> list, cr crVar, boolean z) {
        wh.p.g(crVar, yg.p);
        return new xq(str, list, crVar, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xq)) {
            return false;
        }
        xq xqVar = (xq) obj;
        return wh.p.b(this.s, xqVar.s) && wh.p.b(this.t, xqVar.t) && wh.p.b(this.u, xqVar.u) && this.v == xqVar.v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public int hashCode() {
        String str = this.s;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<NetworkSettings> list = this.t;
        int iHashCode2 = (((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.u.hashCode()) * 31;
        boolean z = this.v;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode2 + r1;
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
        return "RewardedVideoAdDataManager(userId=" + this.s + ", providerList=" + this.t + ", configs=" + this.u + ", isManual=" + this.v + ')';
    }

    public final cr u() {
        return this.u;
    }

    public final boolean v() {
        return this.v;
    }

    public final cr w() {
        return this.u;
    }

    public final boolean x() {
        return this.v;
    }
}
