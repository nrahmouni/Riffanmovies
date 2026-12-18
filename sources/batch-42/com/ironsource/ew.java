package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ew implements e0 {
    private final u2 a;
    private final u1 b;
    private final lw c;
    private final gw d;
    private f0 e;
    private nw f;
    private final List<z> g;
    private z h;
    private boolean i;

    public static final class a implements hw {
        public a() {
        }

        @Override // com.ironsource.hw
        public void a(int i, String str) {
            wh.p.g(str, "errorReason");
            if (ew.this.i) {
                return;
            }
            ew.this.c.a(i, str);
        }

        @Override // com.ironsource.hw
        public void a(iw iwVar) {
            wh.p.g(iwVar, "waterfallInstances");
            if (ew.this.i) {
                return;
            }
            ew.this.a(iwVar);
        }
    }

    public ew(u2 u2Var, u1 u1Var, lw lwVar) {
        wh.p.g(u2Var, "adTools");
        wh.p.g(u1Var, "adUnitData");
        wh.p.g(lwVar, "listener");
        this.a = u2Var;
        this.b = u1Var;
        this.c = lwVar;
        this.d = gw.d.a(u2Var, u1Var);
        this.g = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(iw iwVar) {
        f0 f0VarA = f0.c.a(this.b, iwVar);
        this.e = f0VarA;
        this.f = nw.c.a(this.a, this.b, this.d.a(), iwVar, f0VarA);
        f();
    }

    private final void c(z zVar) {
        d(zVar);
        b();
    }

    private final void d(z zVar) {
        this.h = zVar;
        this.g.remove(zVar);
    }

    private final boolean e() {
        return this.h != null;
    }

    private final void f() {
        f0 f0Var = this.e;
        f0.b bVarD = f0Var != null ? f0Var.d() : null;
        if (!((bVarD == null || bVarD.e()) ? false : true)) {
            this.c.a(509, "Mediation No fill");
            return;
        }
        if (!bVarD.f()) {
            Iterator<z> it = bVarD.a().iterator();
            while (it.hasNext()) {
                it.next().a(this);
            }
        } else {
            nw nwVar = this.f;
            if (nwVar != null) {
                nwVar.a();
            }
        }
    }

    public final void a() {
        this.i = true;
        z zVar = this.h;
        if (zVar != null) {
            zVar.b();
        }
    }

    public final void a(c0 c0Var) {
        wh.p.g(c0Var, "adInstanceFactory");
        this.d.a(c0Var, new a());
    }

    public final void a(i0 i0Var) {
        z zVarC;
        wh.p.g(i0Var, "adInstancePresenter");
        f0 f0Var = this.e;
        f0.c cVarC = f0Var != null ? f0Var.c() : null;
        if (cVarC == null || (zVarC = cVarC.c()) == null) {
            return;
        }
        c(zVarC);
        nw nwVar = this.f;
        if (nwVar != null) {
            nwVar.a(cVarC.c(), cVarC.d());
        }
        cVarC.c().a(i0Var);
    }

    public void a(IronSourceError ironSourceError, z zVar) {
        wh.p.g(ironSourceError, "error");
        wh.p.g(zVar, l5.p);
        if (this.i) {
            return;
        }
        f();
    }

    public void a(z zVar) {
        wh.p.g(zVar, l5.p);
        if (this.i || e()) {
            zVar.c();
            return;
        }
        nw nwVar = this.f;
        if (nwVar != null) {
            nwVar.a(zVar);
        }
        this.g.add(zVar);
        if (this.g.size() == 1) {
            nw nwVar2 = this.f;
            if (nwVar2 != null) {
                nwVar2.b(zVar);
            }
            this.c.b(zVar);
            return;
        }
        f0 f0Var = this.e;
        if (f0Var != null && f0Var.a(zVar)) {
            this.c.a(zVar);
        }
    }

    public final void b() {
        IronLog.INTERNAL.verbose(m1.a(this.a, "dispose", null, 2, null));
        Iterator<T> it = this.g.iterator();
        while (it.hasNext()) {
            ((z) it.next()).c();
        }
        this.g.clear();
        this.a.e().h().a();
    }

    public final void b(z zVar) {
        wh.p.g(zVar, l5.p);
        nw nwVar = this.f;
        if (nwVar != null) {
            nwVar.a(zVar, this.b.l(), this.b.o());
        }
    }

    public final z c() {
        f0.c cVarC;
        f0 f0Var = this.e;
        if (f0Var == null || (cVarC = f0Var.c()) == null) {
            return null;
        }
        return cVarC.c();
    }

    public final boolean d() {
        Iterator<z> it = this.g.iterator();
        while (it.hasNext()) {
            if (it.next().y()) {
                return true;
            }
        }
        return false;
    }
}
