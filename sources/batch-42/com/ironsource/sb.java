package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class sb implements fm {
    private final IronSourceError a;
    private final d7 b;
    private final o3 c;

    public sb(IronSourceError ironSourceError, d7 d7Var, o3 o3Var) {
        wh.p.g(ironSourceError, "error");
        wh.p.g(d7Var, "adLoadTaskListener");
        wh.p.g(o3Var, "analytics");
        this.a = ironSourceError;
        this.b = d7Var;
        this.c = o3Var;
    }

    public final IronSourceError a() {
        return this.a;
    }

    @Override // com.ironsource.fm
    public void start() {
        h3.c.a aVar = h3.c.a;
        aVar.a().a(this.c);
        aVar.a(new k3.j(this.a.getErrorCode()), new k3.k(this.a.getErrorMessage()), new k3.f(0L)).a(this.c);
        this.b.onAdLoadFailed(this.a);
    }
}
