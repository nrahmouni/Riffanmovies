package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class y6 implements yi {
    private final a3 a;
    private final t6 b;

    public y6(a3 a3Var, t6 t6Var) {
        wh.p.g(a3Var, "adapterConfig");
        wh.p.g(t6Var, "adFormatConfigurations");
        this.a = a3Var;
        this.b = t6Var;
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
        return this.b.b();
    }

    public String f() {
        String strF = this.a.f();
        wh.p.f(strF, "adapterConfig.providerName");
        return strF;
    }
}
