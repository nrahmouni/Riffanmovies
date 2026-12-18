package com.ironsource;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class i5 {
    private final String a;
    private final JSONObject b;
    private final l5 c;
    private final int d;
    private final String e;

    public i5(String str, JSONObject jSONObject, l5 l5Var, int i, String str2) {
        wh.p.g(str, com.ironsource.mediationsdk.d.c);
        wh.p.g(str2, "auctionFallback");
        this.a = str;
        this.b = jSONObject;
        this.c = l5Var;
        this.d = i;
        this.e = str2;
    }

    public static /* synthetic */ i5 a(i5 i5Var, String str, JSONObject jSONObject, l5 l5Var, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = i5Var.a;
        }
        if ((i2 & 2) != 0) {
            jSONObject = i5Var.b;
        }
        JSONObject jSONObject2 = jSONObject;
        if ((i2 & 4) != 0) {
            l5Var = i5Var.c;
        }
        l5 l5Var2 = l5Var;
        if ((i2 & 8) != 0) {
            i = i5Var.d;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            str2 = i5Var.e;
        }
        return i5Var.a(str, jSONObject2, l5Var2, i3, str2);
    }

    public final i5 a(String str, JSONObject jSONObject, l5 l5Var, int i, String str2) {
        wh.p.g(str, com.ironsource.mediationsdk.d.c);
        wh.p.g(str2, "auctionFallback");
        return new i5(str, jSONObject, l5Var, i, str2);
    }

    public final String a() {
        return this.a;
    }

    public final JSONObject b() {
        return this.b;
    }

    public final l5 c() {
        return this.c;
    }

    public final int d() {
        return this.d;
    }

    public final String e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i5)) {
            return false;
        }
        i5 i5Var = (i5) obj;
        return wh.p.b(this.a, i5Var.a) && wh.p.b(this.b, i5Var.b) && wh.p.b(this.c, i5Var.c) && this.d == i5Var.d && wh.p.b(this.e, i5Var.e);
    }

    public final String f() {
        return this.e;
    }

    public final String g() {
        return this.a;
    }

    public final JSONObject h() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        JSONObject jSONObject = this.b;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        l5 l5Var = this.c;
        return ((((iHashCode2 + (l5Var != null ? l5Var.hashCode() : 0)) * 31) + Integer.hashCode(this.d)) * 31) + this.e.hashCode();
    }

    public final int i() {
        return this.d;
    }

    public final l5 j() {
        return this.c;
    }

    public String toString() {
        return "AuctionResponseData(auctionId=" + this.a + ", auctionResponseGenericParam=" + this.b + ", genericNotifications=" + this.c + ", auctionTrial=" + this.d + ", auctionFallback=" + this.e + ')';
    }
}
