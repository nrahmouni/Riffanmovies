package com.ironsource;

import android.content.Context;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class cs {
    private static ts b;
    private static or h;
    private static qr i;
    private static boolean j;
    private static long k;
    public static final cs a = new cs();
    private static final ih.h c = kotlin.b.b(a.a);
    private static final String d = cs.class.getSimpleName();
    private static final gs e = new gs();
    private static final os f = new os();
    private static final List<ur> g = new ArrayList();

    public static final class a extends Lambda implements vh.a<ff> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final ff invoke() {
            return qm.r.d().v();
        }
    }

    public static final class b implements ur {
        public final /* synthetic */ Context a;

        public b(Context context) {
            this.a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(Context context, or orVar) {
            wh.p.g(orVar, "$sdkConfig");
            cs csVar = cs.a;
            wh.p.f(context, "applicationContext");
            csVar.a(context, orVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(qr qrVar) {
            wh.p.g(qrVar, "$error");
            cs.a.a(qrVar);
        }

        public void a(or orVar) {
            wh.p.g(orVar, "sdkConfig");
            cs.e.a(new mx(this.a, orVar));
        }

        public void a(qr qrVar) {
            wh.p.g(qrVar, "error");
            cs.e.a(new nx(qrVar));
        }
    }

    private cs() {
    }

    private final void a(Context context, dk dkVar, qs qsVar) {
        dkVar.i(qsVar.f().h());
        dkVar.c(qsVar.f().d());
        y3 y3VarB = qsVar.c().b();
        wh.p.d(y3VarB);
        dkVar.a(y3VarB.a());
        dkVar.d(y3VarB.b().b());
        dkVar.b(y3VarB.j().b());
        dkVar.a(Boolean.valueOf(IronSourceUtils.getFirstSession(context)));
        y3 y3VarB2 = qsVar.c().b();
        wh.p.d(y3VarB2);
        dkVar.b(y3VarB2.e().b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Context context, or orVar) {
        b(orVar);
        i4 i4VarA = orVar.a();
        ua uaVar = ua.a;
        uaVar.c(i4VarA.g());
        qm.r.a().x().a(i4VarA.c());
        uaVar.a(i4VarA.f());
        uaVar.a(i4VarA.j());
        IronSourceThreadManager.INSTANCE.setUseSharedExecutorService(i4VarA.h());
        c().a(i4VarA);
        gs gsVar = e;
        a(context, gsVar.c(), orVar.d());
        gsVar.a(new Date().getTime() - k, orVar.f());
        ts tsVar = new ts();
        b = tsVar;
        tsVar.a(c());
        IronSourceUtils.saveLastResponse(context, orVar.d().toString());
        sj.i().c(true);
        er.i().c(true);
        mp.P.c(true);
        b(context, orVar);
        IronSourceLoggerManager.getLogger(0).setDebugLevel(orVar.e().b());
        b4 b4VarB = orVar.b();
        if (b4VarB.f()) {
            gsVar.a(b4VarB);
        }
        a(orVar);
        new mp.a().a();
        d();
    }

    private final void a(f4 f4Var, Context context, qs qsVar) {
        sj.i().a(f4Var.c(), context);
        sj.i().b(f4Var.d(), context);
        sj.i().b(f4Var.f());
        sj.i().a(f4Var.e());
        sj.i().c(f4Var.a());
        sj.i().c(f4Var.i(), context);
        sj.i().a(f4Var.h(), context);
        sj.i().b(f4Var.j(), context);
        sj.i().d(f4Var.g(), context);
        sj sjVarI = sj.i();
        y3 y3VarB = qsVar.c().b();
        wh.p.d(y3VarB);
        sjVarI.a(y3VarB.i());
        sj.i().a(f4Var.k());
        sj.i().d(f4Var.b());
    }

    private final void a(or orVar) {
        Iterator<ur> it = g.iterator();
        while (it.hasNext()) {
            a(it.next(), orVar);
        }
        g.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(qr qrVar) {
        i = qrVar;
        a(false);
        Iterator<ur> it = g.iterator();
        while (it.hasNext()) {
            a(it.next(), qrVar);
        }
        g.clear();
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "Mediation availability false reason: " + qrVar, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(ur urVar, Context context, wr wrVar, Context context2) {
        wh.p.g(urVar, "$listener");
        wh.p.g(context, "$context");
        wh.p.g(wrVar, "$initRequest");
        or orVar = h;
        if (orVar != null) {
            a.a(urVar, orVar);
            return;
        }
        g.add(urVar);
        if (j) {
            return;
        }
        i = null;
        a.a(true);
        k = new Date().getTime();
        f.a(context, wrVar, e, new b(context2));
    }

    private final void a(ur urVar, or orVar) {
        e.e(new ix(urVar, orVar));
    }

    private final void a(ur urVar, qr qrVar) {
        e.e(new kx(urVar, qrVar));
    }

    private final void a(boolean z) {
        j = z;
        e.a(b());
    }

    private final es b() {
        if (h != null) {
            return es.INITIATED;
        }
        if (i != null) {
            return es.INIT_FAILED;
        }
        return j ? es.INIT_IN_PROGRESS : es.NOT_INIT;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00e4 */
    /* JADX WARN: Code duplicated, block: B:68:0x010e */
    /* JADX WARN: Code duplicated, block: B:70:? */
    private final void b(Context context, or orVar) {
        f4 f4VarG;
        String str;
        boolean zA;
        String strB;
        boolean zC;
        int iD;
        int[] iArrE;
        int[] iArrF;
        mp mpVar;
        vm vmVarE;
        f4 f4VarG2;
        t6 t6VarC;
        f4 f4VarG3;
        qj qjVarD;
        f4 f4VarI;
        cr crVarF;
        f4 f4VarM;
        qs qsVarD = orVar.d();
        r8 r8VarC = qsVarD.c();
        boolean zL = (r8VarC == null || (crVarF = r8VarC.f()) == null || (f4VarM = crVarF.m()) == null) ? false : f4VarM.l();
        r8 r8VarC2 = qsVarD.c();
        boolean zL2 = (r8VarC2 == null || (qjVarD = r8VarC2.d()) == null || (f4VarI = qjVarD.i()) == null) ? false : f4VarI.l();
        r8 r8VarC3 = qsVarD.c();
        boolean zL3 = (r8VarC3 == null || (t6VarC = r8VarC3.c()) == null || (f4VarG3 = t6VarC.g()) == null) ? false : f4VarG3.l();
        r8 r8VarC4 = qsVarD.c();
        boolean zL4 = (r8VarC4 == null || (vmVarE = r8VarC4.e()) == null || (f4VarG2 = vmVarE.g()) == null) ? false : f4VarG2.l();
        if (zL) {
            r8 r8VarC5 = qsVarD.c();
            cr crVarF2 = r8VarC5 != null ? r8VarC5.f() : null;
            wh.p.d(crVarF2);
            f4 f4VarM2 = crVarF2.m();
            wh.p.f(f4VarM2, "rewardedVideoConfig");
            b(f4VarM2, context, qsVarD);
        } else {
            er.i().b(false);
        }
        if (!zL2) {
            if (zL3) {
                r8 r8VarC6 = qsVarD.c();
                t6 t6VarC2 = r8VarC6 != null ? r8VarC6.c() : null;
                wh.p.d(t6VarC2);
                f4VarG = t6VarC2.g();
                str = "bannerConfig";
            } else if (zL4) {
                r8 r8VarC7 = qsVarD.c();
                vm vmVarE2 = r8VarC7 != null ? r8VarC7.e() : null;
                wh.p.d(vmVarE2);
                f4VarG = vmVarE2.g();
                a(f4VarG, context, qsVarD);
            } else {
                sj.i().b(false);
            }
            r8 r8VarC8 = qsVarD.c();
            y3 y3VarB = r8VarC8 != null ? r8VarC8.b() : null;
            wh.p.d(y3VarB);
            np npVarH = y3VarB.h();
            zA = npVarH.a();
            strB = npVarH.b();
            zC = npVarH.c();
            iD = npVarH.d();
            iArrE = npVarH.e();
            iArrF = npVarH.f();
            mpVar = mp.P;
            mpVar.b(zA);
            if (zA) {
                mpVar.b(strB, context);
                mpVar.c(iArrE, context);
                mpVar.a(iArrF, context);
                mpVar.a(zC);
                mpVar.d(iD);
            }
        }
        r8 r8VarC9 = qsVarD.c();
        qj qjVarD2 = r8VarC9 != null ? r8VarC9.d() : null;
        wh.p.d(qjVarD2);
        f4VarG = qjVarD2.i();
        str = "interstitialConfig";
        wh.p.f(f4VarG, str);
        a(f4VarG, context, qsVarD);
        r8 r8VarC10 = qsVarD.c();
        if (r8VarC10 != null) {
        }
        wh.p.d(y3VarB);
        np npVarH2 = y3VarB.h();
        zA = npVarH2.a();
        strB = npVarH2.b();
        zC = npVarH2.c();
        iD = npVarH2.d();
        iArrE = npVarH2.e();
        iArrF = npVarH2.f();
        mpVar = mp.P;
        mpVar.b(zA);
        if (zA) {
            mpVar.b(strB, context);
            mpVar.c(iArrE, context);
            mpVar.a(iArrF, context);
            mpVar.a(zC);
            mpVar.d(iD);
        }
    }

    private final void b(f4 f4Var, Context context, qs qsVar) {
        er.i().a(f4Var.c(), context);
        er.i().b(f4Var.d(), context);
        er.i().b(f4Var.f());
        er.i().a(f4Var.e());
        er.i().c(f4Var.a());
        er.i().c(f4Var.i(), context);
        er.i().a(f4Var.h(), context);
        er.i().b(f4Var.j(), context);
        er.i().d(f4Var.g(), context);
        er erVarI = er.i();
        y3 y3VarB = qsVar.c().b();
        wh.p.d(y3VarB);
        erVarI.a(y3VarB.i());
        er.i().a(f4Var.k());
        er.i().d(f4Var.b());
    }

    private final void b(or orVar) {
        h = orVar;
        a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(ur urVar, or orVar) {
        wh.p.g(urVar, "$listener");
        wh.p.g(orVar, "$sdkConfig");
        urVar.a(orVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(ur urVar, qr qrVar) {
        wh.p.g(urVar, "$listener");
        wh.p.g(qrVar, "$error");
        urVar.a(qrVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(xr xrVar) {
        wh.p.g(xrVar, "$serverResponse");
        or orVar = new or(xrVar);
        cs csVar = a;
        csVar.b(orVar);
        csVar.a(orVar);
    }

    private final ff c() {
        return (ff) c.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(qr qrVar) {
        wh.p.g(qrVar, "$error");
        a.a(qrVar);
    }

    private final void d() {
        if (qm.r.d().d().g()) {
            er.i().a(new wb(80003, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f() {
        a.a(true);
    }

    public final void a(Context context, wr wrVar, ur urVar) {
        wh.p.g(context, "context");
        wh.p.g(wrVar, "initRequest");
        wh.p.g(urVar, "listener");
        e.c(new gx(urVar, context, wrVar, context.getApplicationContext()));
    }

    public final void a(xr xrVar) {
        wh.p.g(xrVar, "serverResponse");
        e.c(new lx(xrVar));
    }

    public final void b(qr qrVar) {
        wh.p.g(qrVar, "error");
        e.c(new jx(qrVar));
    }

    public final void e() {
        e.c(new hx());
    }
}
