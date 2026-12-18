package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class av extends h7 implements k2, w1 {
    private final m1 d;
    private final v6 e;
    private final i7 f;
    private final m6 g;
    private jv h;
    private final u3 i;
    private final zv j;
    private final om k;
    private a l;
    private a m;

    public final class a {
        private final k6 a;
        public r1 b;
        public final /* synthetic */ av c;

        public a(av avVar, m6 m6Var, boolean z) {
            wh.p.g(m6Var, "bannerAdUnitFactory");
            this.c = avVar;
            this.a = m6Var.a(z);
        }

        public final r1 a() {
            r1 r1Var = this.b;
            if (r1Var != null) {
                return r1Var;
            }
            wh.p.y("adUnitCallback");
            return null;
        }

        public final void a(r1 r1Var) {
            wh.p.g(r1Var, "<set-?>");
            this.b = r1Var;
        }

        public final void a(boolean z) {
            this.a.a(z);
        }

        public final k6 b() {
            return this.a;
        }

        public final h1 c() {
            return this.a.d();
        }

        public final void d() {
            this.a.a(this.c);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av(m1 m1Var, v6 v6Var, h7.b bVar, i6 i6Var, i7 i7Var, m6 m6Var) {
        super(bVar, i6Var);
        wh.p.g(m1Var, "adTools");
        wh.p.g(v6Var, "bannerContainer");
        wh.p.g(bVar, "config");
        wh.p.g(i6Var, "bannerAdProperties");
        wh.p.g(i7Var, "bannerStrategyListener");
        wh.p.g(m6Var, "bannerAdUnitFactory");
        this.d = m1Var;
        this.e = v6Var;
        this.f = i7Var;
        this.g = m6Var;
        IronLog.INTERNAL.verbose(m1.a(m1Var, "refresh interval: " + d() + ", auto refresh: " + e(), null, 2, null));
        this.i = new u3(m1Var.b());
        this.j = new zv(v6Var);
        this.k = new om(e() ^ true);
        this.m = new a(this, m6Var, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(av avVar) {
        wh.p.g(avVar, "this$0");
        avVar.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(av avVar, kp[] kpVarArr) {
        wh.p.g(avVar, "this$0");
        wh.p.g(kpVarArr, "$triggers");
        avVar.h = new jv(avVar.d, new uw(avVar), avVar.d(), jh.n.X(kpVarArr));
    }

    private final void a(r1 r1Var) {
        this.m.a(r1Var);
        this.m.b().a(this.e.getViewBinder(), this);
        this.f.a(this.m.a());
        a aVar = this.l;
        if (aVar != null) {
            aVar.a(false);
        }
        this.l = null;
    }

    private final void a(kp... kpVarArr) {
        this.d.c(new vw(this, kpVarArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(av avVar) {
        wh.p.g(avVar, "this$0");
        avVar.j();
    }

    private final void i() {
        this.l = this.m;
        a aVar = new a(this, this.g, false);
        this.m = aVar;
        aVar.d();
    }

    private final void j() {
        this.d.a(new ww(this));
    }

    public void a(IronSourceError ironSourceError) {
        this.f.c(ironSourceError);
        a(this.i, this.k);
    }

    public void b() {
        this.f.f();
    }

    public void b(IronSourceError ironSourceError) {
        this.f.d(ironSourceError);
    }

    @Override // com.ironsource.h7
    public void c() {
        this.i.e();
        this.j.e();
        jv jvVar = this.h;
        if (jvVar != null) {
            jvVar.c();
        }
        this.h = null;
        a aVar = this.l;
        if (aVar != null) {
            aVar.a(true);
        }
        this.l = null;
        this.m.a(true);
    }

    public void c(r1 r1Var) {
        wh.p.g(r1Var, "adUnitCallback");
        a(r1Var);
        a(this.j, this.i, this.k);
    }

    @Override // com.ironsource.h7
    public void f() {
        this.m.d();
    }

    @Override // com.ironsource.h7
    public void g() {
        if (e()) {
            this.k.e();
        }
    }

    @Override // com.ironsource.h7
    public void h() {
        if (e()) {
            this.k.f();
        }
    }
}
