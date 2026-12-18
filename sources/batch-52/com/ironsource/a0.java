package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a0 {
    private final u1 a;
    private final NetworkSettings b;
    private final i5 c;
    private final a3 d;
    private final l5 e;
    private final int f;
    private final h0 g;
    private final IronSource.AD_UNIT h;
    private final JSONObject i;
    private final String j;
    private final int k;
    private final String l;
    private final l5 m;
    private final String n;
    private final String o;
    private final int p;
    private final AdData q;

    public a0(u1 u1Var, NetworkSettings networkSettings, i5 i5Var, a3 a3Var, l5 l5Var, int i) {
        wh.p.g(u1Var, "adUnitData");
        wh.p.g(networkSettings, "providerSettings");
        wh.p.g(i5Var, "auctionData");
        wh.p.g(a3Var, "adapterConfig");
        wh.p.g(l5Var, "auctionResponseItem");
        this.a = u1Var;
        this.b = networkSettings;
        this.c = i5Var;
        this.d = a3Var;
        this.e = l5Var;
        this.f = i;
        this.g = new h0(o1.a.a);
        IronSource.AD_UNIT ad_unitA = u1Var.b().a();
        this.h = ad_unitA;
        this.i = i5Var.h();
        this.j = i5Var.g();
        this.k = i5Var.i();
        this.l = i5Var.f();
        this.m = i5Var.j();
        String strF = a3Var.f();
        wh.p.f(strF, "adapterConfig.providerName");
        this.n = strF;
        wh.v vVar = wh.v.a;
        String str = String.format("%s %s", Arrays.copyOf(new Object[]{strF, Integer.valueOf(hashCode())}, 2));
        wh.p.f(str, "format(format, *args)");
        this.o = str;
        this.p = a3Var.d();
        String strK = l5Var.k();
        Map mapA = pk.a(l5Var.a());
        wh.p.f(mapA, "jsonObjectToMap(auctionResponseItem.adData)");
        mapA.put(ImpressionData.IMPRESSION_DATA_KEY_AD_UNIT, ad_unitA);
        HashMap map = new HashMap();
        Map mapA2 = pk.a(a3Var.c());
        wh.p.f(mapA2, "jsonObjectToMap(adapterConfig.adUnitSettings)");
        map.putAll(mapA2);
        mapA.put("userId", u1Var.r());
        mapA.put("adUnitId", u1Var.b().c());
        mapA.put("isMultipleAdUnits", Boolean.TRUE);
        this.q = new AdData(strK, map, mapA);
    }

    public static /* synthetic */ a0 a(a0 a0Var, u1 u1Var, NetworkSettings networkSettings, i5 i5Var, a3 a3Var, l5 l5Var, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            u1Var = a0Var.a;
        }
        if ((i2 & 2) != 0) {
            networkSettings = a0Var.b;
        }
        NetworkSettings networkSettings2 = networkSettings;
        if ((i2 & 4) != 0) {
            i5Var = a0Var.c;
        }
        i5 i5Var2 = i5Var;
        if ((i2 & 8) != 0) {
            a3Var = a0Var.d;
        }
        a3 a3Var2 = a3Var;
        if ((i2 & 16) != 0) {
            l5Var = a0Var.e;
        }
        l5 l5Var2 = l5Var;
        if ((i2 & 32) != 0) {
            i = a0Var.f;
        }
        return a0Var.a(u1Var, networkSettings2, i5Var2, a3Var2, l5Var2, i);
    }

    public final a0 a(u1 u1Var, NetworkSettings networkSettings, i5 i5Var, a3 a3Var, l5 l5Var, int i) {
        wh.p.g(u1Var, "adUnitData");
        wh.p.g(networkSettings, "providerSettings");
        wh.p.g(i5Var, "auctionData");
        wh.p.g(a3Var, "adapterConfig");
        wh.p.g(l5Var, "auctionResponseItem");
        return new a0(u1Var, networkSettings, i5Var, a3Var, l5Var, i);
    }

    public final u1 a() {
        return this.a;
    }

    public final void a(o1.a aVar) {
        wh.p.g(aVar, "performance");
        this.g.b(aVar);
    }

    public final NetworkSettings b() {
        return this.b;
    }

    public final i5 c() {
        return this.c;
    }

    public final a3 d() {
        return this.d;
    }

    public final l5 e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return wh.p.b(this.a, a0Var.a) && wh.p.b(this.b, a0Var.b) && wh.p.b(this.c, a0Var.c) && wh.p.b(this.d, a0Var.d) && wh.p.b(this.e, a0Var.e) && this.f == a0Var.f;
    }

    public final int f() {
        return this.f;
    }

    public final AdData g() {
        return this.q;
    }

    public final IronSource.AD_UNIT h() {
        return this.h;
    }

    public int hashCode() {
        return (((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + Integer.hashCode(this.f);
    }

    public final u1 i() {
        return this.a;
    }

    public final a3 j() {
        return this.d;
    }

    public final i5 k() {
        return this.c;
    }

    public final String l() {
        return this.l;
    }

    public final String m() {
        return this.j;
    }

    public final l5 n() {
        return this.e;
    }

    public final int o() {
        return this.k;
    }

    public final l5 p() {
        return this.m;
    }

    public final JSONObject q() {
        return this.i;
    }

    public final String r() {
        return this.n;
    }

    public final int s() {
        return this.p;
    }

    public final h0 t() {
        return this.g;
    }

    public String toString() {
        return "AdInstanceData(adUnitData=" + this.a + ", providerSettings=" + this.b + ", auctionData=" + this.c + ", adapterConfig=" + this.d + ", auctionResponseItem=" + this.e + ", sessionDepth=" + this.f + ')';
    }

    public final NetworkSettings u() {
        return this.b;
    }

    public final int v() {
        return this.f;
    }

    public final String w() {
        return this.o;
    }
}
