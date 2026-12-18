package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class tj implements yi {
    private final a3 a;
    private final qj b;

    public tj(a3 a3Var, qj qjVar) {
        wh.p.g(a3Var, "adapterConfig");
        wh.p.g(qjVar, "adFormatConfigurations");
        this.a = a3Var;
        this.b = qjVar;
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
        return this.b.e();
    }

    public String f() {
        String strF = this.a.f();
        wh.p.f(strF, "adapterConfig.providerName");
        return strF;
    }
}
