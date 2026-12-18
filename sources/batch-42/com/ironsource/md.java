package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class md implements fd {
    private final qm a;
    private final u2 b;
    private final u1 c;
    private pd d;
    private final vh.q<a0, g0, fd, ed> e;
    private final zt f;
    private final p9 g;
    private b h;
    private a i;
    private final ew j;
    private zt.a k;
    private Long l;

    public interface a {
        void a(md mdVar, IronSourceError ironSourceError);

        void b(md mdVar);
    }

    public interface b {
        void a(md mdVar);

        void a(md mdVar, LevelPlayAdInfo levelPlayAdInfo);

        void b(md mdVar, IronSourceError ironSourceError);

        void b(md mdVar, LevelPlayAdInfo levelPlayAdInfo);
    }

    public static final class c implements lw {
        public c() {
        }

        @Override // com.ironsource.lw
        public void a(int i, String str) {
            Long lValueOf;
            wh.p.g(str, "errorReason");
            Long l = md.this.l;
            if (l != null) {
                lValueOf = Long.valueOf(md.this.g.a() - l.longValue());
            } else {
                lValueOf = null;
            }
            md.this.b.e().e().a(lValueOf != null ? lValueOf.longValue() : 0L, i, str, md.this.c.u());
            b bVar = md.this.h;
            if (bVar != null) {
                bVar.b(md.this, new IronSourceError(i, str));
            }
        }

        @Override // com.ironsource.lw
        public void a(z zVar) {
            wh.p.g(zVar, l5.p);
            md.this.b.e().a().e(md.this.c());
            md.this.g();
            b bVar = md.this.h;
            if (bVar != null) {
                bVar.a(md.this, zVar.e());
            }
        }

        @Override // com.ironsource.lw
        public void b(z zVar) {
            Long lValueOf;
            wh.p.g(zVar, l5.p);
            Long l = md.this.l;
            if (l != null) {
                lValueOf = Long.valueOf(md.this.g.a() - l.longValue());
            } else {
                lValueOf = null;
            }
            md.this.b.e().e().a(lValueOf != null ? lValueOf.longValue() : 0L, md.this.c.u());
            md.this.g();
            b bVar = md.this.h;
            if (bVar != null) {
                bVar.b(md.this, zVar.e());
            }
        }
    }

    public /* synthetic */ class d extends FunctionReferenceImpl implements vh.q<a0, g0, fd, ed> {
        public d(Object obj) {
            super(3, obj, md.class, "createAdInstance", "createAdInstance(Lcom/unity3d/mediation/internal/ads/controllers/adunits/adinstances/AdInstanceData;Lcom/unity3d/mediation/internal/ads/controllers/adunits/adinstances/AdInstancePayload;Lcom/unity3d/mediation/internal/ads/controllers/adunits/adinstances/listeners/FullscreenAdInstanceListener;)Lcom/unity3d/mediation/internal/ads/controllers/adunits/adinstances/FullscreenAdInstance;", 0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final ed invoke(a0 a0Var, g0 g0Var, fd fdVar) {
            wh.p.g(a0Var, "p0");
            wh.p.g(g0Var, "p1");
            wh.p.g(fdVar, "p2");
            return ((md) ((CallableReference) this).receiver).a(a0Var, g0Var, fdVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public md(qm qmVar, u2 u2Var, u1 u1Var, pd pdVar, fw fwVar, vh.q<? super a0, ? super g0, ? super fd, ed> qVar, zt ztVar, p9 p9Var) {
        wh.p.g(qmVar, "mediationServices");
        wh.p.g(u2Var, "adUnitTools");
        wh.p.g(u1Var, "adUnitData");
        wh.p.g(pdVar, "fullscreenListener");
        wh.p.g(ztVar, "taskScheduler");
        wh.p.g(p9Var, "currentTimeProvider");
        this.a = qmVar;
        this.b = u2Var;
        this.c = u1Var;
        this.d = pdVar;
        this.e = qVar;
        this.f = ztVar;
        this.g = p9Var;
        this.j = a(fwVar);
    }

    public /* synthetic */ md(qm qmVar, u2 u2Var, u1 u1Var, pd pdVar, fw fwVar, vh.q qVar, zt ztVar, p9 p9Var, int i, wh.i iVar) {
        this(qmVar, u2Var, u1Var, pdVar, (i & 16) != 0 ? null : fwVar, (i & 32) != 0 ? null : qVar, (i & 64) != 0 ? new pe(qe.a(u2Var.a())) : ztVar, (i & 128) != 0 ? new p9.a() : p9Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ed a(a0 a0Var, g0 g0Var, fd fdVar) {
        return new ed(new u2(this.b, c2.b.b), a0Var, g0Var, fdVar);
    }

    private final ew a(fw fwVar) {
        lw lwVarA = a();
        return fwVar != null ? fwVar.a(lwVarA) : new ew(this.b, this.c, lwVarA);
    }

    private final lw a() {
        return new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z a(md mdVar, a0 a0Var, g0 g0Var) {
        wh.p.g(mdVar, "this$0");
        wh.p.g(a0Var, "instanceData");
        wh.p.g(g0Var, "adInstancePayload");
        vh.q dVar = mdVar.e;
        if (dVar == null) {
            dVar = new d(mdVar);
        }
        return (z) dVar.invoke(a0Var, g0Var, mdVar);
    }

    private final LevelPlay.AdFormat b() {
        return this.c.b().e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String c() {
        return this.c.l();
    }

    private final vl<ih.s> f() {
        if (!this.j.d()) {
            return new vl.a(new IronSourceError(509, "show called while ad unit is not ready to show"));
        }
        if (this.a.y().a(c(), b()).d()) {
            return new vl.a(new IronSourceError(524, "placement " + c() + " is capped"));
        }
        if (!this.a.u().a(this.c.b().c()).d()) {
            return new vl.b(ih.s.a);
        }
        return new vl.a(new IronSourceError(530, "adUnitId " + this.c.b().c() + " is capped"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        zt.a aVar = this.k;
        if (aVar != null) {
            aVar.a();
        }
        long jB = this.b.b(b());
        zt ztVar = this.f;
        l00 l00Var = new l00(this);
        gi.b.a aVar2 = gi.b.b;
        this.k = ztVar.a(l00Var, gi.d.t(jB, DurationUnit.MILLISECONDS));
    }

    private final void h() {
        String strC = c();
        if (strC.length() > 0) {
            this.a.a().b(strC, b());
            k8 k8VarA = this.a.y().a(strC, b());
            if (k8VarA.d()) {
                this.b.e().a().b(strC, k8VarA.e());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(md mdVar) {
        wh.p.g(mdVar, "this$0");
        b bVar = mdVar.h;
        if (bVar != null) {
            bVar.a(mdVar);
        }
        mdVar.j.b();
    }

    public final void a(Activity activity, a aVar) {
        wh.p.g(activity, "activity");
        wh.p.g(aVar, "displayListener");
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m1.a(this.b, null, null, 3, null));
        this.i = aVar;
        this.b.e().a().a(activity, c());
        vl<ih.s> vlVarF = f();
        if (vlVarF instanceof vl.a) {
            IronSourceError ironSourceErrorB = ((vl.a) vlVarF).b();
            ironLog.verbose(m1.a(this.b, ironSourceErrorB.getErrorMessage(), null, 2, null));
            this.b.e().a().a(c(), ironSourceErrorB.getErrorCode(), ironSourceErrorB.getErrorMessage(), VersionInfo.MAVEN_GROUP);
            aVar.a(this, ironSourceErrorB);
            return;
        }
        zt.a aVar2 = this.k;
        if (aVar2 != null) {
            aVar2.a();
        }
        this.j.a(new gd(activity));
    }

    @Override // com.ironsource.fd
    public void a(ed edVar) {
        wh.p.g(edVar, "fullscreenInstance");
        this.b.e().a().l(c());
        a aVar = this.i;
        if (aVar != null) {
            aVar.b(this);
        }
        h();
        this.a.w().b(this.c.b().c());
    }

    @Override // com.ironsource.fd
    public void a(ed edVar, IronSourceError ironSourceError) {
        wh.p.g(edVar, "fullscreenInstance");
        wh.p.g(ironSourceError, "error");
        IronLog.INTERNAL.verbose(m1.a(this.b, ironSourceError.toString(), null, 2, null));
        this.b.e().a().a(c(), ironSourceError.getErrorCode(), ironSourceError.getErrorMessage(), VersionInfo.MAVEN_GROUP);
        a aVar = this.i;
        if (aVar != null) {
            aVar.a(this, ironSourceError);
        }
    }

    @Override // com.ironsource.fd
    public void a(ed edVar, LevelPlayReward levelPlayReward) {
        wh.p.g(edVar, "fullscreenInstance");
        wh.p.g(levelPlayReward, "reward");
        IronLog.INTERNAL.verbose(m1.a(this.b, edVar.p(), null, 2, null));
        this.d.a(levelPlayReward);
    }

    public final void a(b bVar) {
        wh.p.g(bVar, "loadListener");
        IronLog.INTERNAL.verbose(m1.a(this.b, null, null, 3, null));
        this.h = bVar;
        this.l = Long.valueOf(this.g.a());
        this.b.a(new p1(this.c.b()));
        k00 k00Var = new k00(this);
        this.b.e().e().a(this.c.u());
        this.j.a(k00Var);
    }

    public final void a(pd pdVar) {
        wh.p.g(pdVar, "<set-?>");
        this.d = pdVar;
    }

    public void a(z zVar) {
        wh.p.g(zVar, l5.p);
        this.b.e().a().a(c());
        this.d.c();
    }

    @Override // com.ironsource.fd
    public void b(ed edVar) {
        wh.p.g(edVar, "fullscreenInstance");
        this.b.e().a().b(c());
        this.d.onClosed();
    }

    public void b(z zVar) {
        wh.p.g(zVar, l5.p);
        this.j.b(zVar);
        this.b.e().a().g(c());
        this.a.e().b(com.unity3d.mediation.a.a(b()));
    }

    public final pd d() {
        return this.d;
    }

    public final LevelPlayAdInfo e() {
        z zVarC = this.j.c();
        if (zVarC != null) {
            return zVarC.e();
        }
        return null;
    }
}
