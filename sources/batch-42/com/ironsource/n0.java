package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.Date;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class n0 {
    public static final a f = new a(null);
    public static final String g = "0";
    public static final String h = "0";
    public static final String i = "0";
    public static final String j = "0";
    private final vj a;
    private mg b;
    private String c;
    private l1 d;
    private double e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public n0(vj vjVar) {
        wh.p.g(vjVar, "adInstance");
        this.a = vjVar;
        this.b = mg.c;
        this.c = "0";
        this.d = l1.LOAD_REQUEST;
        this.e = new Date().getTime() / 1000.0d;
    }

    public static /* synthetic */ n0 a(n0 n0Var, vj vjVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            vjVar = n0Var.a;
        }
        return n0Var.a(vjVar);
    }

    public final n0 a(vj vjVar) {
        wh.p.g(vjVar, "adInstance");
        return new n0(vjVar);
    }

    public final vj a() {
        return this.a;
    }

    public final void a(double d) {
        this.e = d;
    }

    public final void a(l1 l1Var) {
        wh.p.g(l1Var, "<set-?>");
        this.d = l1Var;
    }

    public final void a(mg mgVar) {
        wh.p.g(mgVar, "<set-?>");
        this.b = mgVar;
    }

    public final void a(String str) {
        wh.p.g(str, "<set-?>");
        this.c = str;
    }

    public final IronSource.AD_UNIT b() {
        if (this.a.i()) {
            return IronSource.AD_UNIT.BANNER;
        }
        return this.a.n() ? IronSource.AD_UNIT.REWARDED_VIDEO : IronSource.AD_UNIT.INTERSTITIAL;
    }

    public final String c() {
        String strE = this.a.e();
        wh.p.f(strE, "adInstance.id");
        return strE;
    }

    public final vj d() {
        return this.a;
    }

    public final mg e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return wh.p.b(c(), n0Var.c()) && wh.p.b(g(), n0Var.g()) && b() == n0Var.b() && wh.p.b(i(), n0Var.i()) && this.b == n0Var.b && wh.p.b(this.c, n0Var.c) && this.d == n0Var.d;
    }

    public final l1 f() {
        return this.d;
    }

    public final String g() {
        String strC = this.a.c();
        return strC == null ? "0" : strC;
    }

    public final String h() {
        return this.c;
    }

    public int hashCode() {
        return Objects.hash(c(), g(), b(), i(), this.b, this.c, this.d, Double.valueOf(this.e));
    }

    public final String i() {
        String strG = this.a.g();
        wh.p.f(strG, "adInstance.name");
        return strG;
    }

    public final double j() {
        return this.e;
    }

    public String toString() {
        String string = IronSourceVideoBridge.jsonObjectInit().put(com.ironsource.sdk.controller.f.b.c, c()).put("advertiserBundleId", this.c).put("adProvider", this.b.ordinal()).put("adStatus", this.d.ordinal()).put("lastStatusUpdateTimeStamp", (long) this.e).put("adUnitId", g()).put("adFormat", b().toString()).put("instanceId", i()).toString();
        wh.p.f(string, "JSONObject()\n        .pu…ceId)\n        .toString()");
        return string;
    }
}
