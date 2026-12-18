package com.ironsource;

import kotlin.Result;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class j9 implements eb<rh> {
    private final uc a;
    private final String b;
    private final sf c;
    private final vh.l<Result<? extends rh>, ih.s> d;
    private rh e;

    /* JADX WARN: Multi-variable type inference failed */
    public j9(uc ucVar, String str, sf sfVar, vh.l<? super Result<? extends rh>, ih.s> lVar) {
        wh.p.g(ucVar, rc.c.a);
        wh.p.g(str, "destinationPath");
        wh.p.g(sfVar, "downloadManager");
        wh.p.g(lVar, "onFinish");
        this.a = ucVar;
        this.b = str;
        this.c = sfVar;
        this.d = lVar;
        this.e = new rh(b());
    }

    @Override // com.ironsource.to
    public void a(rh rhVar) {
        wh.p.g(rhVar, "file");
        i().invoke(Result.box-impl(Result.constructor-impl(rhVar)));
    }

    @Override // com.ironsource.to
    public void a(rh rhVar, jh jhVar) {
        wh.p.g(jhVar, "error");
        vh.l<Result<? extends rh>, ih.s> lVarI = i();
        Result.a aVar = Result.Companion;
        lVarI.invoke(Result.box-impl(Result.constructor-impl(kotlin.c.a(new Exception("Unable to download mobileController.html: " + jhVar.b())))));
    }

    public String b() {
        return this.b;
    }

    public void b(rh rhVar) {
        wh.p.g(rhVar, "<set-?>");
        this.e = rhVar;
    }

    public uc c() {
        return this.a;
    }

    public vh.l<Result<? extends rh>, ih.s> i() {
        return this.d;
    }

    public rh j() {
        return this.e;
    }

    public sf k() {
        return this.c;
    }
}
