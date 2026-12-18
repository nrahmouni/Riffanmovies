package com.ironsource;

import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class m5 {
    private final String a;
    private final com.ironsource.mediationsdk.d b;

    public m5(String str) {
        wh.p.g(str, l5.s);
        this.a = str;
        this.b = com.ironsource.mediationsdk.d.b();
    }

    public static /* synthetic */ m5 a(m5 m5Var, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = m5Var.a;
        }
        return m5Var.a(str);
    }

    private final String c() {
        return this.a;
    }

    public final m5 a(String str) {
        wh.p.g(str, l5.s);
        return new m5(str);
    }

    public final String a() {
        String strA = this.b.a(this.a);
        wh.p.f(strA, "auctionDataUtils.getAdmFromServerData(serverData)");
        return strA;
    }

    public final Map<String, String> b() {
        Map<String, String> mapB = this.b.b(this.a);
        wh.p.f(mapB, "auctionDataUtils.getAuct…verDataParams(serverData)");
        return mapB;
    }

    public final String d() {
        String strC = this.b.c(this.a);
        wh.p.f(strC, "auctionDataUtils.getDyna…romServerData(serverData)");
        return strC;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m5) && wh.p.b(this.a, ((m5) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "AuctionServerData(serverData=" + this.a + ')';
    }
}
