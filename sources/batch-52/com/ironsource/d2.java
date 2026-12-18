package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class d2 {
    private final ht a;
    private final String b;
    private final String c;
    private final mg d;
    private final String e;

    public d2(ht htVar, String str, String str2, mg mgVar, String str3) {
        wh.p.g(htVar, "recordType");
        wh.p.g(str, "advertiserBundleId");
        wh.p.g(str2, "networkInstanceId");
        wh.p.g(mgVar, "adProvider");
        wh.p.g(str3, "adInstanceId");
        this.a = htVar;
        this.b = str;
        this.c = str2;
        this.d = mgVar;
        this.e = str3;
    }

    public final wn a(pm<d2, wn> pmVar) {
        wh.p.g(pmVar, "mapper");
        return (wn) pmVar.a(this);
    }

    public final String a() {
        return this.e;
    }

    public final mg b() {
        return this.d;
    }

    public final String c() {
        return this.b;
    }

    public final String d() {
        return this.c;
    }

    public final ht e() {
        return this.a;
    }
}
