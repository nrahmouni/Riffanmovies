package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class mj extends t0 {
    private final String s;
    private final List<NetworkSettings> t;
    private final qj u;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public mj(String str, List<? extends NetworkSettings> list, qj qjVar) {
        wh.p.g(qjVar, "configs");
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
        n5 n5VarG = qjVar.g();
        wh.p.f(n5VarG, "configs.interstitialAuctionSettings");
        super(ad_unit, str, list, n5VarG, qjVar.c(), qjVar.d(), qjVar.f(), qjVar.b(), -1, new m2(m2.a.a, qjVar.g().j(), qjVar.g().b(), -1L), new g2(-1L), qjVar.h(), qjVar.k(), qjVar.m(), qjVar.l(), false, 32768, null);
        this.s = str;
        this.t = list;
        this.u = qjVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ mj a(mj mjVar, String str, List list, qj qjVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mjVar.s;
        }
        if ((i & 2) != 0) {
            list = mjVar.t;
        }
        if ((i & 4) != 0) {
            qjVar = mjVar.u;
        }
        return mjVar.a(str, list, qjVar);
    }

    public final mj a(String str, List<? extends NetworkSettings> list, qj qjVar) {
        wh.p.g(qjVar, "configs");
        return new mj(str, list, qjVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mj)) {
            return false;
        }
        mj mjVar = (mj) obj;
        return wh.p.b(this.s, mjVar.s) && wh.p.b(this.t, mjVar.t) && wh.p.b(this.u, mjVar.u);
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
        return "InterstitialAdManagerData(userId=" + this.s + ", providerList=" + this.t + ", configs=" + this.u + ')';
    }

    public final qj u() {
        return this.u;
    }

    public final qj v() {
        return this.u;
    }
}
