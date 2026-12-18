package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class or {
    private final xr a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public or(or orVar) {
        this(orVar.a);
        wh.p.g(orVar, "sdkConfig");
    }

    public or(xr xrVar) {
        wh.p.g(xrVar, "sdkInitResponse");
        this.a = xrVar;
    }

    public final i4 a() {
        return this.a.a().b().c();
    }

    public final b4 b() {
        return this.a.a().b().b();
    }

    public final jc c() {
        return this.a.b();
    }

    public final qs d() {
        return this.a.c();
    }

    public final km e() {
        return this.a.a().b().e();
    }

    public final qs.a f() {
        qs.a aVarH = this.a.c().h();
        wh.p.f(aVarH, "sdkInitResponse.fullResponse.origin");
        return aVarH;
    }

    public final xr g() {
        return this.a;
    }
}
