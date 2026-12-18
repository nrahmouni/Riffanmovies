package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class qb {
    private final o3 a;

    public qb(o3 o3Var, String str, cq cqVar) {
        wh.p.g(o3Var, "analytics");
        wh.p.g(str, "adRequestAdId");
        wh.p.g(cqVar, "adRequestProviderName");
        this.a = o3Var;
        o3Var.a(new k3.s(cqVar.value()), new k3.b(str));
    }

    public final void a() {
        h3.c.a.a().a(this.a);
    }

    public final void a(IronSourceError ironSourceError) {
        wh.p.g(ironSourceError, "error");
        h3.c.a.a(new k3.j(ironSourceError.getErrorCode()), new k3.k(ironSourceError.getErrorMessage()), new k3.f(0L)).a(this.a);
    }
}
