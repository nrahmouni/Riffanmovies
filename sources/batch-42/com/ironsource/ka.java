package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ka extends nw {
    private final bp d;
    private final iw e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka(u2 u2Var, bp bpVar, iw iwVar) {
        super(u2Var, bpVar);
        wh.p.g(u2Var, "adTools");
        wh.p.g(bpVar, "outcomeReporter");
        wh.p.g(iwVar, "waterfallInstances");
        this.d = bpVar;
        this.e = iwVar;
    }

    @Override // com.ironsource.nw
    public void a() {
    }

    @Override // com.ironsource.nw
    public void a(z zVar) {
        wh.p.g(zVar, l5.p);
    }

    @Override // com.ironsource.nw
    public void b(z zVar) {
        wh.p.g(zVar, l5.p);
        this.d.a(this.e.b(), zVar);
    }

    @Override // com.ironsource.nw
    public void c(z zVar) {
        wh.p.g(zVar, "instanceToShow");
    }
}
