package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import java.lang.ref.WeakReference;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class n1 {
    private final u1 a;
    private final pe b;
    private final u2 c;
    private k2 d;
    private w1 e;
    private final ew f;
    private final WeakReference<i2> g;
    private fb h;
    private zt.a i;
    private final xb j;

    public class a implements d0 {
        public a() {
        }

        public void a(z zVar) {
            wh.p.g(zVar, "instance");
            n1.this.j.a().a(n1.this.h());
            i2 i2Var = (i2) n1.this.g.get();
            if (i2Var != null) {
                i2Var.c();
            }
        }

        public void b(z zVar) {
            wh.p.g(zVar, "instance");
            IronLog.INTERNAL.verbose(n1.this.a(zVar.p()));
            n1.this.k().b(zVar);
            n1.this.j.a().g(n1.this.h());
            n1.this.f().m().b(n1.this.e().b().a());
        }
    }

    public static final class b implements lw {
        public b() {
        }

        public void a(int i, String str) {
            wh.p.g(str, "errorReason");
            n1.this.a(i, str);
        }

        public void a(z zVar) {
            wh.p.g(zVar, "instance");
            n1.this.f().e().a().e(n1.this.h());
            k2 k2VarJ = n1.this.j();
            if (k2VarJ != null) {
                k2VarJ.b(new r1(n1.this, zVar.e()));
            }
            n1.this.l();
        }

        public void b(z zVar) {
            wh.p.g(zVar, "instance");
            n1.this.j.e().a(fb.a(n1.this.h), n1.this.e().u());
            k2 k2VarJ = n1.this.j();
            if (k2VarJ != null) {
                k2VarJ.c(new r1(n1.this, zVar.e()));
            }
            n1.this.l();
        }
    }

    public n1(m1 m1Var, u1 u1Var, i2 i2Var, pe peVar) {
        wh.p.g(m1Var, "adTools");
        wh.p.g(u1Var, "adUnitData");
        wh.p.g(i2Var, "listener");
        wh.p.g(peVar, "taskScheduler");
        this.a = u1Var;
        this.b = peVar;
        u2 u2Var = new u2(m1Var, u1Var, c2.b.a);
        this.c = u2Var;
        this.f = new ew(u2Var, u1Var, c());
        this.g = new WeakReference<>(i2Var);
        this.j = u2Var.e();
        IronLog.INTERNAL.verbose("adFormat = " + u1Var.b().a() + ", adUnitId = " + u1Var.b().c());
    }

    public /* synthetic */ n1(m1 m1Var, u1 u1Var, i2 i2Var, pe peVar, int i, wh.i iVar) {
        this(m1Var, u1Var, i2Var, (i & 8) != 0 ? new pe(qe.a(m1Var.a())) : peVar);
    }

    private final b c() {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(n1 n1Var) {
        wh.p.g(n1Var, "this$0");
        k2 k2Var = n1Var.d;
        if (k2Var != null) {
            k2Var.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        IronLog.INTERNAL.verbose(a("starting expiration scheduled task"));
        zt.a aVar = this.i;
        if (aVar != null) {
            aVar.a();
        }
        long jB = this.c.b(this.a.b().e());
        pe peVar = this.b;
        o00 o00Var = new o00(this);
        gi.b.a aVar2 = gi.b.b;
        this.i = peVar.a(o00Var, gi.d.t(jB, DurationUnit.MILLISECONDS));
    }

    public abstract c0 a();

    public final String a(String str) {
        return m1.a(this.c, str, null, 2, null);
    }

    public final void a(int i, String str) {
        wh.p.g(str, "errorReason");
        IronLog.INTERNAL.verbose(a("errorCode = " + i + ", errorReason = " + str));
        this.j.e().a(fb.a(this.h), i, str, this.a.u());
        k2 k2Var = this.d;
        if (k2Var != null) {
            k2Var.a(new IronSourceError(i, str));
        }
    }

    public final void a(i0 i0Var, w1 w1Var) {
        wh.p.g(i0Var, "adInstancePresenter");
        wh.p.g(w1Var, "displayListener");
        this.e = w1Var;
        zt.a aVar = this.i;
        if (aVar != null) {
            aVar.a();
        }
        this.f.a(i0Var);
    }

    public final void a(k2 k2Var) {
        wh.p.g(k2Var, "loadListener");
        IronLog.INTERNAL.verbose(m1.a(this.c, null, null, 3, null));
        this.c.a(b());
        this.d = k2Var;
        this.j.a(this.a.u());
        this.h = new fb();
        this.f.a(a());
    }

    public final void a(w1 w1Var) {
        this.e = w1Var;
    }

    public final void a(boolean z) {
        IronLog.INTERNAL.verbose(m1.a(this.c, null, null, 3, null));
        this.f.a();
        if (z) {
            this.c.e().e().a(this.c.f());
        }
    }

    public p1 b() {
        return new p1(this.a.b());
    }

    public final void b(k2 k2Var) {
        this.d = k2Var;
    }

    public h1 d() {
        return this.f.d() ? h1.b.a : new h1.a(null, 1, null);
    }

    public final u1 e() {
        return this.a;
    }

    public final u2 f() {
        return this.c;
    }

    public final Placement g() {
        return this.a.b().f();
    }

    public final String h() {
        return this.a.l();
    }

    public final w1 i() {
        return this.e;
    }

    public final k2 j() {
        return this.d;
    }

    public final ew k() {
        return this.f;
    }
}
