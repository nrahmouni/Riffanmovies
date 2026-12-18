package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class wn {
    private final ht a;
    private final String b;
    private final mg c;
    private final String d;

    public wn(ht htVar, String str, mg mgVar, String str2) {
        wh.p.g(htVar, "recordType");
        wh.p.g(str, "advertiserBundleId");
        wh.p.g(mgVar, "adProvider");
        wh.p.g(str2, "adInstanceId");
        this.a = htVar;
        this.b = str;
        this.c = mgVar;
        this.d = str2;
    }

    public final e3 a(pm<wn, e3> pmVar) {
        wh.p.g(pmVar, "mapper");
        return pmVar.a(this);
    }

    public final String a() {
        return this.d;
    }

    public final mg b() {
        return this.c;
    }

    public final String c() {
        return this.b;
    }

    public final ht d() {
        return this.a;
    }
}
