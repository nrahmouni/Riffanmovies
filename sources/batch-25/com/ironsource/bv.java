package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class bv extends h7 implements k2, w1 {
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
    private boolean n;
    private boolean o;
    private r1 p;
    private IronSourceError q;

    public final class a {
        private final k6 a;
        public r1 b;
        private boolean c;
        public final /* synthetic */ bv d;

        public a(bv bvVar, m6 m6Var, boolean z) {
            wh.p.g(m6Var, "bannerAdUnitFactory");
            this.d = bvVar;
            this.a = m6Var.a(z);
            this.c = true;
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

        public final void b(boolean z) {
            this.c = z;
        }

        public final boolean c() {
            return this.c;
        }

        public final boolean d() {
            return this.a.d().a();
        }

        public final void e() {
            this.a.a(this.d);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv(m1 m1Var, v6 v6Var, h7.b bVar, i6 i6Var, i7 i7Var, m6 m6Var) {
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
        this.o = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(bv bvVar) {
        wh.p.g(bvVar, "this$0");
        bvVar.n = true;
        if (bvVar.m.d()) {
            bvVar.l();
        } else {
            if (bvVar.m.c()) {
                return;
            }
            bvVar.k();
            bvVar.i();
            bvVar.a(bvVar.i, bvVar.k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(bv bvVar, kp[] kpVarArr) {
        wh.p.g(bvVar, "this$0");
        wh.p.g(kpVarArr, "$triggers");
        jv jvVar = bvVar.h;
        if (jvVar != null) {
            jvVar.c();
        }
        bvVar.h = new jv(bvVar.d, new zw(bvVar), bvVar.d(), jh.n.X(kpVarArr));
    }

    private final void a(kp... kpVarArr) {
        this.n = false;
        this.d.c(new ax(this, kpVarArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(bv bvVar) {
        wh.p.g(bvVar, "this$0");
        bvVar.j();
    }

    private final void i() {
        if (e()) {
            a aVar = new a(this, this.g, false);
            this.m = aVar;
            aVar.e();
        }
    }

    private final void j() {
        this.d.a(new bx(this));
    }

    private final void k() {
        this.f.c(this.q);
        this.p = null;
        this.q = null;
    }

    private final void l() {
        this.o = false;
        this.m.b().a(this.e.getViewBinder(), this);
        this.f.a(this.m.a());
        a aVar = this.l;
        if (aVar != null) {
            aVar.a(false);
        }
        this.l = this.m;
        i();
        a(this.j, this.i, this.k);
    }

    public void a(IronSourceError ironSourceError) {
        this.m.b(false);
        this.q = ironSourceError;
        if (this.o) {
            k();
            a(this.i, this.k);
        } else if (this.n) {
            k();
            i();
            a(this.i, this.k);
        }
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
        this.m.a(true);
    }

    public void c(r1 r1Var) {
        wh.p.g(r1Var, "adUnitCallback");
        this.m.a(r1Var);
        this.m.b(false);
        if (this.n || this.o) {
            l();
        }
    }

    @Override // com.ironsource.h7
    public void f() {
        this.m.e();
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
