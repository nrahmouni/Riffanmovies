package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class u {
    private final ht a;
    private final String b;
    private final String c;
    private final String d;
    private final mg e;
    private final String f;

    public u(ht htVar, String str, String str2, String str3, mg mgVar, String str4) {
        wh.p.g(htVar, "recordType");
        wh.p.g(str, "advertiserBundleId");
        wh.p.g(str2, "networkInstanceId");
        wh.p.g(str3, "adUnitId");
        wh.p.g(mgVar, "adProvider");
        wh.p.g(str4, "adInstanceId");
        this.a = htVar;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = mgVar;
        this.f = str4;
    }

    public final d2 a(pm<u, d2> pmVar) {
        wh.p.g(pmVar, "mapper");
        return (d2) pmVar.a(this);
    }

    public final String a() {
        return this.f;
    }

    public final mg b() {
        return this.e;
    }

    public final String c() {
        return this.d;
    }

    public final String d() {
        return this.b;
    }

    public final String e() {
        return this.c;
    }

    public final ht f() {
        return this.a;
    }
}
