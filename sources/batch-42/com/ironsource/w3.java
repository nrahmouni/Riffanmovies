package com.ironsource;

import com.ironsource.mediationsdk.config.VersionInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class w3 {
    private final String a;

    public w3() {
        this(null, 1, null);
    }

    public w3(String str) {
        wh.p.g(str, "auctionData");
        this.a = str;
    }

    public /* synthetic */ w3(String str, int i, wh.i iVar) {
        this((i & 1) != 0 ? VersionInfo.MAVEN_GROUP : str);
    }

    public static /* synthetic */ w3 a(w3 w3Var, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = w3Var.a;
        }
        return w3Var.a(str);
    }

    public final w3 a(String str) {
        wh.p.g(str, "auctionData");
        return new w3(str);
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w3) && wh.p.b(this.a, ((w3) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "ApplicationAuctionSettings(auctionData=" + this.a + ')';
    }
}
