package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class tt extends nw {
    private final bp d;
    private final iw e;
    private final f0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt(u2 u2Var, bp bpVar, iw iwVar, f0 f0Var) {
        super(u2Var, bpVar);
        wh.p.g(u2Var, "adTools");
        wh.p.g(bpVar, "outcomeReporter");
        wh.p.g(iwVar, "waterfallInstances");
        wh.p.g(f0Var, "adInstanceLoadStrategy");
        this.d = bpVar;
        this.e = iwVar;
        this.f = f0Var;
    }

    @Override // com.ironsource.nw
    public void a() {
        z zVarA = this.f.c().a();
        if (zVarA != null) {
            this.d.a(this.e.b(), zVarA);
        }
    }

    @Override // com.ironsource.nw
    public void a(z zVar) {
        wh.p.g(zVar, l5.p);
        if (!this.f.a(zVar) && (!this.f.a() || (zVar = this.f.c().a()) == null)) {
            return;
        }
        this.d.a(this.e.b(), zVar);
    }

    @Override // com.ironsource.nw
    public void b(z zVar) {
        wh.p.g(zVar, l5.p);
    }

    @Override // com.ironsource.nw
    public void c(z zVar) {
        wh.p.g(zVar, "instanceToShow");
        this.d.a(this.e.b(), zVar);
    }
}
