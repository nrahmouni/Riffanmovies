package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class pq implements yi {
    private final a3 a;
    private final cr b;

    public pq(a3 a3Var, cr crVar) {
        wh.p.g(a3Var, "adapterConfig");
        wh.p.g(crVar, "adFormatConfigurations");
        this.a = a3Var;
        this.b = crVar;
    }

    public boolean a() {
        return !this.a.j();
    }

    public String b() {
        String strA = this.a.a();
        wh.p.f(strA, "adapterConfig.adSourceNameForEvents");
        return strA;
    }

    public aj c() {
        return aj.b.a(this.a.d());
    }

    public boolean d() {
        return true;
    }

    public long e() {
        return this.b.i();
    }

    public String f() {
        String strF = this.a.f();
        wh.p.f(strF, "adapterConfig.providerName");
        return strF;
    }
}
