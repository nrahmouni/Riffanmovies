package com.ironsource;

import com.ironsource.mediationsdk.config.VersionInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class q9 {
    private final String a;
    private final String b;
    private final String c;
    private final String d;

    public q9() {
        this(null, null, null, null, 15, null);
    }

    public q9(String str, String str2, String str3, String str4) {
        wh.p.g(str, "customNetworkAdapterName");
        wh.p.g(str2, "customRewardedVideoAdapterName");
        wh.p.g(str3, "customInterstitialAdapterName");
        wh.p.g(str4, "customBannerAdapterName");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public /* synthetic */ q9(String str, String str2, String str3, String str4, int i, wh.i iVar) {
        this((i & 1) != 0 ? VersionInfo.MAVEN_GROUP : str, (i & 2) != 0 ? VersionInfo.MAVEN_GROUP : str2, (i & 4) != 0 ? VersionInfo.MAVEN_GROUP : str3, (i & 8) != 0 ? VersionInfo.MAVEN_GROUP : str4);
    }

    public static /* synthetic */ q9 a(q9 q9Var, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = q9Var.a;
        }
        if ((i & 2) != 0) {
            str2 = q9Var.b;
        }
        if ((i & 4) != 0) {
            str3 = q9Var.c;
        }
        if ((i & 8) != 0) {
            str4 = q9Var.d;
        }
        return q9Var.a(str, str2, str3, str4);
    }

    public final q9 a(String str, String str2, String str3, String str4) {
        wh.p.g(str, "customNetworkAdapterName");
        wh.p.g(str2, "customRewardedVideoAdapterName");
        wh.p.g(str3, "customInterstitialAdapterName");
        wh.p.g(str4, "customBannerAdapterName");
        return new q9(str, str2, str3, str4);
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public final String d() {
        return this.d;
    }

    public final String e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q9)) {
            return false;
        }
        q9 q9Var = (q9) obj;
        return wh.p.b(this.a, q9Var.a) && wh.p.b(this.b, q9Var.b) && wh.p.b(this.c, q9Var.c) && wh.p.b(this.d, q9Var.d);
    }

    public final String f() {
        return this.c;
    }

    public final String g() {
        return this.a;
    }

    public final String h() {
        return this.b;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    public String toString() {
        return "CustomAdapterSettings(customNetworkAdapterName=" + this.a + ", customRewardedVideoAdapterName=" + this.b + ", customInterstitialAdapterName=" + this.c + ", customBannerAdapterName=" + this.d + ')';
    }
}
