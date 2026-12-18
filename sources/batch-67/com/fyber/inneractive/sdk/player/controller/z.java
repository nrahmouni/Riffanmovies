package com.fyber.inneractive.sdk.player.controller;

import android.app.Application;
import android.content.Context;
import android.media.AudioManager;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.applinks.R$styleable;
import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.S;
import com.fyber.inneractive.sdk.config.T;
import com.fyber.inneractive.sdk.config.U;
import com.fyber.inneractive.sdk.config.X;
import com.fyber.inneractive.sdk.config.Y;
import com.fyber.inneractive.sdk.config.enums.Skip;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.player.enums.VideoClickOrigin;
import com.fyber.inneractive.sdk.util.AbstractC0022o;
import com.fyber.inneractive.sdk.util.AbstractC0026t;
import com.fyber.inneractive.sdk.util.EnumC0014g;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.g0;
import com.fyber.inneractive.sdk.web.j0;
import com.iab.omid.library.fyber.adsession.AdSession;
import com.iab.omid.library.fyber.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.fyber.adsession.media.InteractionType;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class z implements InterfaceC0003b, p, o, com.fyber.inneractive.sdk.player.ui.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.f f151a;
    public final T b;
    public final com.fyber.inneractive.sdk.config.global.r c;
    public final com.fyber.inneractive.sdk.player.ui.t d;
    public x e;
    public F g;
    public Runnable j;
    public boolean k;
    public u m;
    public final boolean n;
    public com.fyber.inneractive.sdk.player.ui.g u;
    public final String v;
    public int f = 0;
    public boolean h = false;
    public float i = -0.1f;
    public boolean l = false;
    public boolean o = false;
    public boolean p = false;
    public boolean q = false;
    public boolean r = false;
    public boolean s = false;
    public com.fyber.inneractive.sdk.ignite.m t = com.fyber.inneractive.sdk.ignite.m.NONE;
    public boolean x = false;
    public final Skip w = null;

    public void a() {
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00ba */
    public final void a(com.fyber.inneractive.sdk.flow.endcard.b bVar) {
        j0 j0Var;
        IAlog.a("IAVideoUIControllerBase: showEndCard: dismiss time: %d sec.", new Object[]{Integer.valueOf(bVar.f)});
        if (bVar instanceof com.fyber.inneractive.sdk.flow.endcard.c) {
            com.fyber.inneractive.sdk.flow.endcard.c cVar = (com.fyber.inneractive.sdk.flow.endcard.c) bVar;
            com.fyber.inneractive.sdk.player.ui.b bVar2 = new com.fyber.inneractive.sdk.player.ui.b(a(cVar.d()));
            if (bVar2.f203a) {
                w wVar = new w(this);
                com.fyber.inneractive.sdk.flow.endcard.a aVar = (com.fyber.inneractive.sdk.flow.endcard.a) cVar.f();
                if ((aVar instanceof com.fyber.inneractive.sdk.flow.endcard.t) && (j0Var = ((com.fyber.inneractive.sdk.flow.endcard.t) aVar).d().f134a) != null) {
                    j0Var.setListener(wVar);
                }
                this.d.e(false);
                this.d.a(cVar, bVar2);
                ViewGroup viewGroup = this.d.l;
                if (viewGroup != null) {
                    viewGroup.setVisibility(4);
                    return;
                }
                return;
            }
            return;
        }
        if (bVar instanceof com.fyber.inneractive.sdk.flow.endcard.o) {
            com.fyber.inneractive.sdk.flow.endcard.o oVar = (com.fyber.inneractive.sdk.flow.endcard.o) bVar;
            com.fyber.inneractive.sdk.player.ui.b bVar3 = new com.fyber.inneractive.sdk.player.ui.b(a(oVar.d()));
            if (bVar3.f203a) {
                w wVar2 = new w(this);
                j0 j0Var2 = ((com.fyber.inneractive.sdk.flow.endcard.p) oVar.f()).d().f134a;
                if (j0Var2 != null) {
                    j0Var2.setListener(wVar2);
                }
                this.d.a(oVar, bVar3);
                return;
            }
            return;
        }
        if (bVar instanceof com.fyber.inneractive.sdk.flow.endcard.d) {
            com.fyber.inneractive.sdk.flow.endcard.d dVar = (com.fyber.inneractive.sdk.flow.endcard.d) bVar;
            com.fyber.inneractive.sdk.player.ui.c cVarD = dVar.d();
            String str = this.v;
            if (str == null) {
                com.fyber.inneractive.sdk.config.global.r rVar = this.c;
                if (rVar != null) {
                    com.fyber.inneractive.sdk.config.global.features.d dVar2 = (com.fyber.inneractive.sdk.config.global.features.d) rVar.a(com.fyber.inneractive.sdk.config.global.features.d.class);
                    dVar2.d(IAConfigManager.O.o);
                    com.fyber.inneractive.sdk.model.vast.a aVar2 = dVar2.e;
                    if (aVar2 == null || !aVar2.d) {
                        str = null;
                    } else {
                        str = aVar2.a;
                    }
                } else {
                    str = null;
                }
            }
            cVarD.e = str;
            com.fyber.inneractive.sdk.player.ui.b bVar4 = new com.fyber.inneractive.sdk.player.ui.b(a(cVarD));
            if (bVar4.f203a) {
                this.d.e(false);
                this.d.a(dVar, bVar4);
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.player.controller.p
    public final void a(com.fyber.inneractive.sdk.player.mediaplayer.o oVar) {
    }

    public abstract void b(g0 g0Var);

    @Override // com.fyber.inneractive.sdk.player.controller.InterfaceC0003b
    public boolean b() {
        com.fyber.inneractive.sdk.player.ui.t tVar;
        com.fyber.inneractive.sdk.player.f fVar = this.f151a;
        if (fVar == null) {
            return false;
        }
        if (!this.h && fVar.a != null && ((tVar = this.d) == null || !tVar.i())) {
            int iC = this.f151a.a.c();
            com.fyber.inneractive.sdk.player.f fVar2 = this.f151a;
            if (!com.fyber.inneractive.sdk.player.f.a(iC, com.fyber.inneractive.sdk.player.f.a(fVar2), ((com.fyber.inneractive.sdk.player.n) fVar2).s) || this.h || this.f != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.p
    public final void c(boolean z) {
    }

    @Override // com.fyber.inneractive.sdk.player.controller.p
    public final void d() {
        if (this.o && !this.l) {
            this.l = true;
        }
    }

    public final void e(boolean z) {
        q qVar;
        com.fyber.inneractive.sdk.player.f fVar = this.f151a;
        if (fVar != null && (qVar = fVar.a) != null) {
            qVar.b(z);
        }
        this.d.setMuteButtonState(true);
    }

    public void f() {
        if (this.u != null) {
            IAlog.a("%sdestroyTextureView", new Object[]{IAlog.a(this)});
        }
    }

    public void g(boolean z) {
        q qVar;
        com.fyber.inneractive.sdk.player.f fVar = this.f151a;
        if (fVar != null) {
            if (!fVar.g) {
                y();
                return;
            }
            if (z && (qVar = fVar.a) != null) {
                qVar.a(0, true);
                return;
            }
            q qVar2 = fVar.a;
            if (qVar2 != null) {
                com.fyber.inneractive.sdk.player.enums.b bVar = qVar2.e;
                if (bVar == com.fyber.inneractive.sdk.player.enums.b.Completed || bVar == com.fyber.inneractive.sdk.player.enums.b.Prepared) {
                    qVar2.a(1, true);
                } else {
                    qVar2.j();
                }
            }
        }
    }

    public abstract int h();

    public abstract int l();

    public abstract void n();

    public abstract void o();

    public abstract void q();

    public void r() {
    }

    public abstract boolean v();

    public static int j() {
        int i;
        try {
            i = Integer.parseInt(IAConfigManager.O.u.b.a("max_rv_tsec", Integer.toString(30)));
        } catch (Throwable unused) {
            i = 30;
        }
        if (i < 1) {
            return 30;
        }
        return i;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.InterfaceC0003b
    public void destroy() {
        q qVar;
        Application application;
        u uVar = this.m;
        if (uVar != null && (application = AbstractC0022o.f237a) != null) {
            application.unregisterActivityLifecycleCallbacks(uVar);
        }
        IAlog.a("%sdestroy called", new Object[]{IAlog.a(this)});
        com.fyber.inneractive.sdk.player.f fVar = this.f151a;
        if (fVar != null && (qVar = fVar.a) != null) {
            qVar.b.remove(this);
            this.f151a.a.c.remove(this);
        }
        f();
        Runnable runnable = this.j;
        if (runnable != null) {
            this.d.removeCallbacks(runnable);
            this.j = null;
        }
        this.g = null;
    }

    public final com.fyber.inneractive.sdk.flow.endcard.j i() {
        com.fyber.inneractive.sdk.player.f fVar = this.f151a;
        if (fVar != null) {
            return ((com.fyber.inneractive.sdk.player.n) fVar).t;
        }
        return null;
    }

    public final float k() {
        try {
            return ((AudioManager) this.d.getContext().getSystemService("audio")).getStreamVolume(3);
        } catch (Throwable unused) {
            return 1.0f;
        }
    }

    public final boolean m() {
        q qVar;
        com.fyber.inneractive.sdk.player.f fVar = this.f151a;
        if (fVar == null || (qVar = fVar.a) == null) {
            return false;
        }
        return qVar.g() || ((double) k()) == 0.0d;
    }

    public void p() {
        Runnable runnable = this.j;
        if (runnable != null) {
            this.d.removeCallbacks(runnable);
            this.j = null;
        }
        this.d.a(false);
        y();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0064 */
    /* JADX WARN: Code duplicated, block: B:25:0x0068 */
    public void s() {
        q qVar;
        this.d.a(false);
        this.d.e(false);
        Runnable runnable = this.j;
        if (runnable != null) {
            this.d.removeCallbacks(runnable);
            this.j = null;
        }
        if (this.f151a != null && v() && !this.h) {
            int iC = this.f151a.a.c();
            com.fyber.inneractive.sdk.player.f fVar = this.f151a;
            if (com.fyber.inneractive.sdk.player.f.a(iC, com.fyber.inneractive.sdk.player.f.a(fVar), ((com.fyber.inneractive.sdk.player.n) fVar).s)) {
                if (this.f <= 0) {
                    this.d.g(true);
                    g();
                } else {
                    com.fyber.inneractive.sdk.player.f fVar2 = this.f151a;
                    if (fVar2 == null || (qVar = fVar2.a) == null) {
                        if (!this.p) {
                            this.d.g(true);
                            b(this.f);
                            this.p = true;
                        }
                    } else if (this.f >= qVar.c() / 1000) {
                        this.d.g(false);
                    } else if (!this.p) {
                        this.d.g(true);
                        b(this.f);
                        this.p = true;
                    }
                }
            }
        }
        F f = this.g;
        if (f != null && !this.k) {
            this.k = true;
            f.j();
        }
        this.q = false;
    }

    public final void t() {
        com.fyber.inneractive.sdk.player.ui.g gVar;
        com.fyber.inneractive.sdk.player.ui.t tVar = this.d;
        if (tVar != null) {
            tVar.o();
        }
        com.fyber.inneractive.sdk.player.f fVar = this.f151a;
        if (fVar != null && fVar.a != null && (gVar = this.u) != null) {
            gVar.invalidate();
            this.u.requestLayout();
        }
        com.fyber.inneractive.sdk.player.ui.t tVar2 = this.d;
        if (tVar2 != null) {
            tVar2.invalidate();
            this.d.requestLayout();
        }
    }

    public void u() {
        q qVar;
        com.fyber.inneractive.sdk.player.f fVar = this.f151a;
        if (fVar == null || (qVar = fVar.a) == null) {
            return;
        }
        if (qVar.e == com.fyber.inneractive.sdk.player.enums.b.Paused) {
            IAlog.a("%spauseVideo called in bad state! %s", new Object[]{IAlog.a(this), qVar.e});
            return;
        }
        IAlog.a("%spauseVideo %s", new Object[]{IAlog.a(this), this.d});
        TextureView textureView = qVar.j;
        if (textureView == null || textureView.getParent() == null || textureView.getParent() != this.d.getTextureHost()) {
            return;
        }
        qVar.i();
    }

    public final void w() {
        Boolean boolC;
        com.fyber.inneractive.sdk.config.global.r rVar = this.c;
        com.fyber.inneractive.sdk.config.global.features.w wVar = rVar != null ? (com.fyber.inneractive.sdk.config.global.features.w) rVar.a(com.fyber.inneractive.sdk.config.global.features.w.class) : null;
        boolean zBooleanValue = (wVar == null || (boolC = wVar.c("show_cta")) == null) ? true : boolC.booleanValue();
        F f = this.g;
        if (f != null) {
            this.t = f.o();
        }
        com.fyber.inneractive.sdk.ignite.m mVar = this.t;
        this.d.a(mVar == com.fyber.inneractive.sdk.ignite.m.NONE ? zBooleanValue : true, mVar);
    }

    public final void x() {
        com.fyber.inneractive.sdk.flow.endcard.b bVarA;
        String str;
        com.fyber.inneractive.sdk.flow.storepromo.controller.c cVar;
        boolean z;
        com.fyber.inneractive.sdk.flow.storepromo.ui.c cVar2;
        com.fyber.inneractive.sdk.flow.storepromo.ui.c cVar3;
        View view;
        View view2;
        com.fyber.inneractive.sdk.flow.endcard.b bVar;
        com.fyber.inneractive.sdk.model.vast.o oVar;
        this.d.g();
        com.fyber.inneractive.sdk.flow.endcard.j jVarI = i();
        boolean z2 = false;
        if (jVarI != null) {
            bVarA = jVarI.a();
            com.fyber.inneractive.sdk.flow.endcard.g gVar = jVarI.f;
            com.fyber.inneractive.sdk.flow.endcard.k kVar = jVarI.b;
            gVar.getClass();
            if (kVar.a.size() >= 1) {
                com.fyber.inneractive.sdk.flow.endcard.b bVarA2 = kVar.a();
                com.fyber.inneractive.sdk.model.vast.i iVar = com.fyber.inneractive.sdk.model.vast.i.FMP_End_Card;
                Iterator it = kVar.a.iterator();
                do {
                    if (!it.hasNext()) {
                        bVar = null;
                        break;
                    }
                    bVar = (com.fyber.inneractive.sdk.flow.endcard.b) it.next();
                } while (bVar.h() != iVar);
                if (bVarA2 != null && bVarA2.h() != com.fyber.inneractive.sdk.model.vast.i.FMP_End_Card && bVarA2.h() != com.fyber.inneractive.sdk.model.vast.i.Default_End_Card && bVarA2.k() && (oVar = bVarA2.c.e.f) != null && oVar.d && bVar != null && bVar.k()) {
                    gVar.a(bVarA2, bVar.k());
                    gVar.a(bVar, true, bVarA2.j());
                } else if (bVarA2 == bVar || bVarA2 == null || bVarA2.g() == EnumC0014g.DEFAULT_ENDCARD) {
                    gVar.a(bVarA2, false, false);
                } else {
                    gVar.a(bVarA2, false);
                }
            }
        } else {
            bVarA = null;
        }
        if (bVarA == null) {
            com.fyber.inneractive.sdk.flow.endcard.j jVarI2 = i();
            if (jVarI2 != null) {
                com.fyber.inneractive.sdk.response.g gVar2 = jVarI2.a.d;
                if (gVar2 != null && (str = ((com.fyber.inneractive.sdk.response.e) gVar2).E) != null && TextUtils.equals(str, "1")) {
                    z2 = true;
                }
                if (!z2) {
                    return;
                }
            }
            F f = this.g;
            if (f != null) {
                f.i();
                return;
            }
            return;
        }
        a(bVarA);
        com.fyber.inneractive.sdk.player.f fVar = this.f151a;
        if ((fVar != null ? ((com.fyber.inneractive.sdk.player.n) fVar).v : null) != null) {
            com.fyber.inneractive.sdk.flow.storepromo.b bVar2 = fVar != null ? ((com.fyber.inneractive.sdk.player.n) fVar).v : null;
            com.fyber.inneractive.sdk.player.ui.t tVar = this.d;
            com.fyber.inneractive.sdk.flow.storepromo.controller.b bVar3 = bVar2.d;
            if (bVar3 == null || (cVar = bVar3.c) == null || !(z = cVar.e)) {
                bVar2.a.a();
                bVar2.a();
                bVar2.a((bVar2.d == null ? com.fyber.inneractive.sdk.flow.storepromo.events.a.CONTROLLER_NOT_INITIALIZED : com.fyber.inneractive.sdk.flow.storepromo.events.a.TEMPLATE_NOT_LOADED).name(), null, null);
                return;
            }
            bVar3.i = jVarI;
            if (!z || (cVar2 = bVar3.d) == null || bVar3.g) {
                return;
            }
            if (cVar2.b == null || (view2 = cVar2.a) == null || view2.getParent() == null || cVar2.b.getVisibility() != 0) {
                com.fyber.inneractive.sdk.flow.storepromo.ui.c cVar4 = bVar3.d;
                if (cVar4.b == null || cVar4.a == null) {
                    IAlog.f("StorePromoView: show: missing container or content", new Object[0]);
                    return;
                }
                cVar4.a();
                AbstractC0026t.a(cVar4.b);
                tVar.addView(cVar4.b);
                cVar4.a.setAnimation(cVar4.c);
                cVar4.b.setVisibility(0);
                com.fyber.inneractive.sdk.flow.storepromo.b bVar4 = cVar4.f;
                if (bVar4 != null) {
                    com.fyber.inneractive.sdk.flow.storepromo.controller.b bVar5 = bVar4.d;
                    com.fyber.inneractive.sdk.flow.storepromo.observer.b bVar6 = new com.fyber.inneractive.sdk.flow.storepromo.observer.b((bVar5 == null || (cVar3 = bVar5.d) == null || cVar3.b == null || (view = cVar3.a) == null || view.getParent() == null || cVar3.b.getVisibility() != 0) ? false : true, bVar4.i);
                    Iterator it2 = bVar4.h.iterator();
                    while (it2.hasNext()) {
                        ((com.fyber.inneractive.sdk.flow.storepromo.observer.a) it2.next()).a(bVar6);
                    }
                    JSONObject jSONObject = new JSONObject();
                    Integer numValueOf = Integer.valueOf(bVar4.g);
                    try {
                        jSONObject.put("screenshots", numValueOf);
                    } catch (Exception unused) {
                        IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{"screenshots", numValueOf});
                    }
                    com.fyber.inneractive.sdk.network.u uVar = com.fyber.inneractive.sdk.network.u.VAST_EVENT_SP_IMPRESSION;
                    InneractiveAdRequest inneractiveAdRequest = bVar4.c;
                    com.fyber.inneractive.sdk.response.e eVar = bVar4.b;
                    String str2 = bVar4.f;
                    com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(uVar, inneractiveAdRequest, eVar);
                    try {
                        jSONObject.put("templateURL", str2);
                    } catch (Exception unused2) {
                        IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{"templateURL", str2});
                    }
                    wVar.f.put(jSONObject);
                    wVar.a(null);
                }
            }
        }
    }

    public void y() {
        boolean z;
        q qVar;
        q qVar2;
        com.fyber.inneractive.sdk.measurement.g gVar;
        com.fyber.inneractive.sdk.player.f fVar = this.f151a;
        boolean z2 = true;
        if (fVar != null && ((((qVar2 = fVar.a) != null && qVar2.e == com.fyber.inneractive.sdk.player.enums.b.Completed) || this.q) && (gVar = fVar.e) != null)) {
            if (gVar.a != null) {
                IAlog.a("%s destroy", new Object[]{"OMVideo"});
                try {
                    gVar.a.finish();
                } catch (Throwable th) {
                    gVar.a(th);
                }
            }
            gVar.b = null;
            gVar.a = null;
            gVar.c = null;
        }
        boolean zA = IAConfigManager.O.u.b.a("endcard").a();
        com.fyber.inneractive.sdk.player.ui.t tVar = this.d;
        com.fyber.inneractive.sdk.player.f fVar2 = this.f151a;
        if ((fVar2 != null && (qVar = fVar2.a) != null && qVar.e == com.fyber.inneractive.sdk.player.enums.b.Completed) || (((z = this.q) && !zA) || this.r || (z && zA))) {
            z2 = false;
        }
        tVar.e(z2);
    }

    public z(com.fyber.inneractive.sdk.player.f fVar, com.fyber.inneractive.sdk.player.ui.i iVar, T t, com.fyber.inneractive.sdk.config.global.r rVar, boolean z, String str) {
        q qVar;
        this.f151a = fVar;
        this.b = t;
        this.c = rVar;
        this.d = iVar;
        this.n = z;
        this.v = str;
        iVar.setListener(this);
        if (fVar != null && (qVar = fVar.a) != null) {
            if (!qVar.b.contains(this)) {
                qVar.b.add(this);
            }
            q qVar2 = fVar.a;
            if (!qVar2.c.contains(this)) {
                qVar2.c.add(this);
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.n
    public void c() {
        IAlog.a("%sonVideoViewDetachedFromWindow", new Object[]{IAlog.a(this)});
        f();
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00da */
    public final void d(boolean z) {
        com.fyber.inneractive.sdk.player.f fVar;
        q qVar;
        q qVar2;
        U u;
        F f;
        com.fyber.inneractive.sdk.player.f fVar2;
        q qVar3;
        q qVar4;
        com.fyber.inneractive.sdk.measurement.g gVar;
        T t;
        U u2;
        this.q = true;
        Y y = IAConfigManager.O.x;
        if (z && y != null && (t = this.b) != null && (u2 = ((S) t).f) != null) {
            y.a(u2.j, "LAST_VAST_SKIPED", "1");
        }
        com.fyber.inneractive.sdk.player.f fVar3 = this.f151a;
        if (fVar3 != null && (qVar4 = fVar3.a) != null) {
            qVar4.k();
            this.f151a.a.i();
            if (z && (gVar = this.f151a.e) != null && gVar.c != null) {
                IAlog.a("%s skipped", new Object[]{"OMVideo"});
                try {
                    gVar.c.skipped();
                } catch (Throwable th) {
                    gVar.a(th);
                }
            }
        }
        if (!this.d.h()) {
            this.d.a(false);
            Runnable runnable = this.j;
            if (runnable != null) {
                this.d.removeCallbacks(runnable);
                this.j = null;
            }
            this.k = false;
            this.h = true;
            T t2 = this.b;
            if (t2 != null && (u = ((S) t2).f) != null && u.j == UnitDisplayType.REWARDED && (f = this.g) != null) {
                if (this.q && (fVar2 = this.f151a) != null && (qVar3 = fVar2.a) != null) {
                    int iB = qVar3.b();
                    int iC = qVar3.c() - iB;
                    int iJ = j() * 1000;
                    if (iC > 0 && iB < iJ) {
                        this.x = true;
                    } else {
                        this.g.onCompleted();
                    }
                } else {
                    f.onCompleted();
                }
            }
        }
        if (z) {
            boolean zA = IAConfigManager.O.u.b.a("endcard").a();
            com.fyber.inneractive.sdk.player.f fVar4 = this.f151a;
            if ((fVar4 != null && (qVar2 = fVar4.a) != null && qVar2.e == com.fyber.inneractive.sdk.player.enums.b.Completed) || ((this.q && !zA) || this.r)) {
                x();
            }
        } else {
            x();
        }
        F f2 = this.g;
        if (f2 != null && (this.f <= 0 || this.h || ((fVar = this.f151a) != null && (qVar = fVar.a) != null && qVar.e == com.fyber.inneractive.sdk.player.enums.b.Completed))) {
            f2.a(z);
        }
        f();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0071 */
    public final void f(boolean z) {
        com.fyber.inneractive.sdk.player.f fVar;
        q qVar;
        com.fyber.inneractive.sdk.config.global.features.c cVar;
        U u;
        T t = this.b;
        boolean z2 = (t == null || (u = ((S) t).f) == null || u.j != UnitDisplayType.REWARDED) ? false : true;
        if (InneractiveAdManager.isCurrentUserAChild() && z2 && this.d != null && (fVar = this.f151a) != null && (qVar = fVar.a) != null) {
            int iB = qVar.b() / 1000;
            int iJ = j();
            if ((this.f151a.a.c() / 1000) - iB <= 0 || iB < iJ) {
                Context context = this.d.getContext();
                com.fyber.inneractive.sdk.config.global.r rVar = this.c;
                if (rVar != null) {
                    com.fyber.inneractive.sdk.config.global.features.c cVar2 = (com.fyber.inneractive.sdk.config.global.features.c) rVar.a(com.fyber.inneractive.sdk.config.global.features.c.class);
                    cVar2.getClass();
                    if (new ArrayList(cVar2.c.values()).size() > 0) {
                        cVar = (com.fyber.inneractive.sdk.config.global.features.c) this.c.a(com.fyber.inneractive.sdk.config.global.features.c.class);
                    } else {
                        cVar = null;
                    }
                } else {
                    cVar = null;
                }
                new E(context, cVar, new v(this, z)).b.show();
                return;
            }
        }
        d(z);
    }

    public void e() {
        q qVar;
        q qVar2;
        com.fyber.inneractive.sdk.measurement.g gVar;
        if (this.u == null) {
            com.fyber.inneractive.sdk.player.ui.g gVar2 = new com.fyber.inneractive.sdk.player.ui.g(this.d);
            this.u = gVar2;
            gVar2.setId(R.id.ia_inn_texture_view);
            com.fyber.inneractive.sdk.player.f fVar = this.f151a;
            if (fVar != null && (gVar = fVar.e) != null) {
                com.fyber.inneractive.sdk.player.ui.t tVar = this.d;
                View[] trackingFriendlyView = tVar.getTrackingFriendlyView();
                AdSession adSession = gVar.a;
                if (adSession != null) {
                    try {
                        adSession.registerAdView(tVar);
                    } catch (Throwable th) {
                        gVar.a(th);
                    }
                }
                if (gVar.a != null && trackingFriendlyView != null) {
                    for (View view : trackingFriendlyView) {
                        if (view != null) {
                            try {
                                gVar.a.addFriendlyObstruction(view, FriendlyObstructionPurpose.VIDEO_CONTROLS, null);
                            } catch (Throwable th2) {
                                gVar.a(th2);
                            }
                        }
                    }
                }
                View[] trackingFriendlyViewObstructionPurposeOther = this.d.getTrackingFriendlyViewObstructionPurposeOther();
                if (gVar.a != null) {
                    for (View view2 : trackingFriendlyViewObstructionPurposeOther) {
                        if (view2 != null) {
                            try {
                                gVar.a.addFriendlyObstruction(view2, FriendlyObstructionPurpose.OTHER, null);
                            } catch (Throwable th3) {
                                gVar.a(th3);
                            }
                        }
                    }
                }
            }
        }
        IAlog.a("%sconnectToTextureView called %s", new Object[]{IAlog.a(this), this.d.getTextureHost()});
        if (this.u != null && this.d.getTextureHost().equals(this.u.getParent())) {
            IAlog.a("%sconnectToTextureView called but already connected", new Object[]{IAlog.a(this)});
            return;
        }
        com.fyber.inneractive.sdk.player.f fVar2 = this.f151a;
        if (fVar2 != null && (qVar2 = fVar2.a) != null) {
            qVar2.a(this.u);
        }
        com.fyber.inneractive.sdk.player.ui.g gVar3 = this.u;
        if (gVar3 != null && gVar3.getParent() == null) {
            IAlog.a("%supdateView adding texture to parent", new Object[]{IAlog.a(this)});
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            this.d.getTextureHost().addView(this.u, layoutParams);
        }
        this.l = false;
        x xVar = new x(this);
        this.e = xVar;
        com.fyber.inneractive.sdk.player.f fVar3 = this.f151a;
        if (fVar3 == null || (qVar = fVar3.a) == null) {
            return;
        }
        qVar.d = xVar;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.InterfaceC0003b
    public void b(boolean z) {
        IAlog.a("%sinitUI", new Object[]{IAlog.a(this)});
        com.fyber.inneractive.sdk.player.f fVar = this.f151a;
        if (fVar == null || fVar.a == null) {
            return;
        }
        this.d.setUnitConfig(this.b);
        this.d.a(this.n, this.f151a.a.f(), this.f151a.a.e());
        if (v()) {
            this.f = l();
        } else {
            this.d.g(false);
        }
        if (!z) {
            a(this.f151a.a.b());
            a(this.f151a.a.e, false);
        }
        this.d.setMuteButtonState(m());
    }

    public final void g() {
        if (v()) {
            com.fyber.inneractive.sdk.config.global.r rVar = this.c;
            String str = null;
            com.fyber.inneractive.sdk.config.global.features.d dVar = rVar != null ? (com.fyber.inneractive.sdk.config.global.features.d) rVar.a(com.fyber.inneractive.sdk.config.global.features.d.class) : null;
            if (dVar != null) {
                dVar.d(IAConfigManager.O.o);
                com.fyber.inneractive.sdk.model.vast.a aVar = dVar.e;
                if (aVar != null && aVar.d) {
                    str = aVar.b;
                }
            }
            if (TextUtils.isEmpty(this.v) && str != null) {
                this.d.setSkipText(str);
            } else {
                com.fyber.inneractive.sdk.player.ui.t tVar = this.d;
                tVar.setSkipText(tVar.getContext().getString(R.string.ia_video_skip_text));
            }
            this.d.f();
            this.f = 0;
            F f = this.g;
            if (f != null) {
                f.c();
            }
        }
    }

    public final void b(int i) {
        if (this.d != null) {
            com.fyber.inneractive.sdk.config.global.r rVar = this.c;
            String str = null;
            com.fyber.inneractive.sdk.config.global.features.d dVar = rVar != null ? (com.fyber.inneractive.sdk.config.global.features.d) rVar.a(com.fyber.inneractive.sdk.config.global.features.d.class) : null;
            if (dVar != null) {
                dVar.d(IAConfigManager.O.o);
                com.fyber.inneractive.sdk.model.vast.a aVar = dVar.e;
                if (aVar != null && aVar.d) {
                    str = aVar.c;
                }
            }
            if (TextUtils.isEmpty(this.v) && str != null) {
                this.d.setSkipText(str.replaceFirst("\\[TIME\\]", Integer.toString(i)));
            } else {
                this.d.setSkipText(String.valueOf(i));
            }
        }
    }

    public final void b(com.fyber.inneractive.sdk.flow.storepromo.observer.a aVar) {
        com.fyber.inneractive.sdk.flow.storepromo.b bVar;
        com.fyber.inneractive.sdk.player.f fVar = this.f151a;
        if (fVar != null && (bVar = ((com.fyber.inneractive.sdk.player.n) fVar).v) != null) {
            bVar.getClass();
            synchronized (com.fyber.inneractive.sdk.flow.storepromo.b.k) {
                bVar.h.remove(aVar);
            }
            return;
        }
        IAlog.f("Unable to remove store promo observer, promo manager is unavailable", new Object[0]);
    }

    public final com.fyber.inneractive.sdk.player.ui.c a(com.fyber.inneractive.sdk.player.ui.c cVar) {
        String string;
        cVar.l = this.f151a != null && com.fyber.inneractive.sdk.player.f.a(this.c, this.t);
        com.fyber.inneractive.sdk.config.global.r rVar = this.c;
        com.fyber.inneractive.sdk.config.global.features.o oVar = rVar != null ? (com.fyber.inneractive.sdk.config.global.features.o) rVar.a(com.fyber.inneractive.sdk.config.global.features.o.class) : null;
        if (oVar != null) {
            string = oVar.a("app_info_button_text", "App Info");
            if (string != null && string.length() > 30) {
                string = string.substring(0, 30);
            }
        } else {
            string = this.d.getContext().getString(R.string.ia_video_app_info_text);
        }
        cVar.m = string;
        cVar.k = this.t;
        return cVar;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.p
    public final void a(com.fyber.inneractive.sdk.player.enums.b bVar) {
        IAlog.a("%sonPlayerStateChanged with %s", new Object[]{IAlog.a(this), bVar});
        a(bVar, true);
    }

    public final void a(com.fyber.inneractive.sdk.player.enums.b bVar, boolean z) {
        F f;
        String str;
        com.fyber.inneractive.sdk.player.ui.t tVar;
        switch (y.f150a[bVar.ordinal()]) {
            case 1:
                if (this.o) {
                    y();
                    r();
                }
                break;
            case 2:
                if (this.o) {
                    this.d.a(true);
                    this.d.e(false);
                    Runnable runnable = this.j;
                    if (runnable == null) {
                        if (runnable == null) {
                            this.j = new t(this);
                        }
                        int iH = h();
                        IAlog.a("%s Starting buffering timeout with %d", new Object[]{IAlog.a(this), Integer.valueOf(iH)});
                        this.d.postDelayed(this.j, iH);
                    }
                }
                break;
            case 3:
                if (this.o) {
                    s();
                }
                break;
            case 4:
                p();
                break;
            case 5:
                if (!this.o) {
                    com.fyber.inneractive.sdk.flow.endcard.j jVarI = i();
                    if (jVarI != null) {
                        com.fyber.inneractive.sdk.response.g gVar = jVarI.a.d;
                        if (!((gVar == null || (str = ((com.fyber.inneractive.sdk.response.e) gVar).E) == null || !TextUtils.equals(str, "1")) ? false : true)) {
                        }
                    }
                    if (this.s) {
                    }
                }
                this.s = true;
                if (!this.d.h()) {
                    this.d.a(false);
                    Runnable runnable2 = this.j;
                    if (runnable2 != null) {
                        this.d.removeCallbacks(runnable2);
                        this.j = null;
                    }
                    y();
                    x();
                    this.k = false;
                    this.h = true;
                }
                if (z && (f = this.g) != null) {
                    f.onCompleted();
                    break;
                }
                break;
            case 6:
                if (this.o || ((tVar = this.d) != null && tVar.isShown())) {
                    f(false);
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00cb */
    @Override // com.fyber.inneractive.sdk.player.controller.o
    public final void a(int i) {
        T t;
        U u;
        q qVar;
        q qVar2;
        com.fyber.inneractive.sdk.player.f fVar = this.f151a;
        if (fVar == null || fVar.a == null) {
            return;
        }
        float fK = k();
        com.fyber.inneractive.sdk.player.f fVar2 = this.f151a;
        if (fVar2 != null && (qVar = fVar2.a) != null && qVar.h()) {
            float f = this.i;
            if (fK != f) {
                if (fK > 0.0f && f >= 0.0f && m()) {
                    com.fyber.inneractive.sdk.player.f fVar3 = this.f151a;
                    if (fVar3 != null && (qVar2 = fVar3.a) != null) {
                        qVar2.d(true);
                    }
                    this.d.setMuteButtonState(false);
                } else if (fK == 0.0d) {
                    e(true);
                }
            }
            this.d.setMuteButtonState(m());
        }
        this.i = fK;
        int iC = this.f151a.a.c();
        int iB = this.f151a.a.b();
        int i2 = iB / 1000;
        int i3 = iC / 1000;
        int i4 = i3 - i2;
        if (i4 < 0 || (!this.f151a.a.h() && iB == iC)) {
            i4 = 0;
        }
        if (this.d.l()) {
            return;
        }
        this.d.setRemainingTime(Integer.toString(i4));
        if (this.f < i3) {
            if (v()) {
                int iC2 = this.f151a.a.c();
                com.fyber.inneractive.sdk.player.f fVar4 = this.f151a;
                if (com.fyber.inneractive.sdk.player.f.a(iC2, com.fyber.inneractive.sdk.player.f.a(fVar4), ((com.fyber.inneractive.sdk.player.n) fVar4).s) && !this.h) {
                    int i5 = this.f;
                    if (i2 < i5) {
                        b(i5 - i2);
                    } else {
                        this.f = 0;
                        g();
                    }
                    this.d.g(true);
                } else {
                    this.d.g(false);
                }
            } else {
                this.d.g(false);
            }
        } else {
            this.d.g(false);
            b(i4);
        }
        if (this.f151a.a.e != com.fyber.inneractive.sdk.player.enums.b.Paused) {
            this.d.a(iC, iB);
            int iJ = j();
            if (i3 > iJ && i2 > iJ && (t = this.b) != null && (u = ((S) t).f) != null && u.j == UnitDisplayType.REWARDED) {
                g();
                this.d.g(true);
            }
        }
        F f2 = this.g;
        if (f2 != null) {
            f2.onProgress(iC, iB);
        }
    }

    public void a(boolean z) {
        com.fyber.inneractive.sdk.player.f fVar;
        q qVar;
        x xVar;
        com.fyber.inneractive.sdk.player.ui.t tVar;
        Application application;
        if (this.o == z || (fVar = this.f151a) == null || fVar.a == null) {
            return;
        }
        IAlog.a("%sonVisibilityChanged: %s my video view is%s", new Object[]{IAlog.a(this), Boolean.valueOf(z), this.d});
        if (z) {
            this.o = true;
            com.fyber.inneractive.sdk.player.enums.b bVar = this.f151a.a.e;
            if (bVar != com.fyber.inneractive.sdk.player.enums.b.Completed && !this.d.h()) {
                if (bVar != com.fyber.inneractive.sdk.player.enums.b.Error) {
                    if (bVar == com.fyber.inneractive.sdk.player.enums.b.Idle) {
                        this.f151a.getClass();
                    } else {
                        if (bVar == com.fyber.inneractive.sdk.player.enums.b.Start_in_progress || bVar == com.fyber.inneractive.sdk.player.enums.b.Playing) {
                            s();
                        }
                        com.fyber.inneractive.sdk.player.f fVar2 = this.f151a;
                        if (!fVar2.j) {
                            com.fyber.inneractive.sdk.player.n nVar = (com.fyber.inneractive.sdk.player.n) fVar2;
                            nVar.a(nVar.p, VideoClickOrigin.InvalidOrigin, new com.fyber.inneractive.sdk.model.vast.x[]{com.fyber.inneractive.sdk.model.vast.x.EVENT_CREATIVE_VIEW});
                            fVar2.j = true;
                        }
                        e();
                        if (this.m != null || (application = AbstractC0022o.f237a) == null) {
                            return;
                        }
                        u uVar = new u(this);
                        this.m = uVar;
                        application.registerActivityLifecycleCallbacks(uVar);
                        return;
                    }
                }
                f(false);
                return;
            }
            if (!this.s) {
                this.s = true;
                if (!this.x) {
                    if (!this.d.h()) {
                        this.d.a(false);
                        Runnable runnable = this.j;
                        if (runnable != null) {
                            this.d.removeCallbacks(runnable);
                            this.j = null;
                        }
                        y();
                        x();
                        this.k = false;
                        this.h = true;
                    }
                    F f = this.g;
                    if (f != null) {
                        f.onCompleted();
                    }
                }
            }
            com.fyber.inneractive.sdk.player.ui.t tVar2 = this.d;
            if (tVar2 != null) {
                tVar2.k();
                return;
            }
            return;
        }
        this.o = false;
        com.fyber.inneractive.sdk.player.f fVar3 = this.f151a;
        if (fVar3 != null && (qVar = fVar3.a) != null && (xVar = qVar.d) != null && xVar.equals(this.e)) {
            IAlog.a("%sonVisibilityChanged pausing video", new Object[]{IAlog.a(this)});
            u();
            if (this.f151a.a.e == com.fyber.inneractive.sdk.player.enums.b.Completed || ((tVar = this.d) != null && tVar.h())) {
                this.d.j();
            }
        }
        com.fyber.inneractive.sdk.player.ui.t tVar3 = this.d;
        if (tVar3 == null || !tVar3.h) {
            f();
        }
    }

    public final void a(String str) {
        U u;
        Y y = IAConfigManager.O.x;
        T t = this.b;
        if (t == null || (u = ((S) t).f) == null) {
            return;
        }
        y.a(u.j, "LAST_VAST_CLICKED_TYPE", str);
    }

    public final void a(int i, g0 g0Var) {
        q qVar;
        IAlog.a("onClicked called with %d", new Object[]{Integer.valueOf(i)});
        switch (i) {
            case 1:
                if (m()) {
                    com.fyber.inneractive.sdk.player.f fVar = this.f151a;
                    if (fVar != null && (qVar = fVar.a) != null) {
                        qVar.d(true);
                    }
                    this.d.setMuteButtonState(false);
                    com.fyber.inneractive.sdk.player.f fVar2 = this.f151a;
                    if (fVar2 != null) {
                        com.fyber.inneractive.sdk.player.n nVar = (com.fyber.inneractive.sdk.player.n) fVar2;
                        nVar.a(nVar.p, VideoClickOrigin.MUTE, new com.fyber.inneractive.sdk.model.vast.x[]{com.fyber.inneractive.sdk.model.vast.x.EVENT_UNMUTE});
                    }
                } else {
                    e(true);
                    com.fyber.inneractive.sdk.player.f fVar3 = this.f151a;
                    if (fVar3 != null) {
                        com.fyber.inneractive.sdk.player.n nVar2 = (com.fyber.inneractive.sdk.player.n) fVar3;
                        nVar2.a(nVar2.p, VideoClickOrigin.MUTE, new com.fyber.inneractive.sdk.model.vast.x[]{com.fyber.inneractive.sdk.model.vast.x.EVENT_MUTE});
                    }
                }
                this.d.setMuteButtonState(m());
                break;
            case 2:
                q();
                break;
            case 3:
                a(X.CTA_BUTTON.a());
                a(false, VideoClickOrigin.CTA, g0Var);
                break;
            case 4:
                a(X.COMPANION.a());
                com.fyber.inneractive.sdk.player.f fVar4 = this.f151a;
                String str = null;
                if (fVar4 != null) {
                    com.fyber.inneractive.sdk.player.n nVar3 = (com.fyber.inneractive.sdk.player.n) fVar4;
                    com.fyber.inneractive.sdk.flow.endcard.b bVarA = nVar3.t.b.a();
                    if (bVarA instanceof com.fyber.inneractive.sdk.flow.endcard.c) {
                        com.fyber.inneractive.sdk.flow.endcard.c cVar = (com.fyber.inneractive.sdk.flow.endcard.c) bVarA;
                        String str2 = cVar.g.g;
                        if (TextUtils.isEmpty(str2)) {
                            com.fyber.inneractive.sdk.model.vast.b bVar = nVar3.p;
                            if (bVar != null) {
                                str = bVar.b;
                            }
                        } else {
                            str = str2;
                        }
                        fVar4.a(cVar, VideoClickOrigin.COMPANION, new com.fyber.inneractive.sdk.model.vast.x[]{com.fyber.inneractive.sdk.model.vast.x.EVENT_CLICK});
                    }
                }
                com.fyber.inneractive.sdk.player.ui.t tVar = this.d;
                if (tVar != null) {
                    tVar.e();
                }
                F f = this.g;
                if (f != null) {
                    f.a(str, g0Var, false);
                }
                break;
            case 5:
                o();
                break;
            case 6:
                f(true);
                break;
            case 7:
                b(g0Var);
                break;
            case 8:
                a(X.COMPANION.a());
                a(true, VideoClickOrigin.COMPANION, g0Var);
                break;
            case 9:
                com.fyber.inneractive.sdk.player.f fVar5 = this.f151a;
                if (fVar5 != null && !this.d.h) {
                    fVar5.g = true;
                    g(false);
                    break;
                }
                break;
            case R$styleable.GradientColor_android_endX /* 10 */:
                a(X.APP_INFO.a());
                a(false, VideoClickOrigin.APP_INFO, g0Var);
                break;
            case R$styleable.GradientColor_android_endY /* 11 */:
                a(X.STORE_PROMO.a());
                a(false, VideoClickOrigin.STORE_PROMO, g0Var);
                break;
        }
    }

    public final boolean a(boolean z, VideoClickOrigin videoClickOrigin, g0 g0Var) {
        EnumC0014g enumC0014g;
        com.fyber.inneractive.sdk.player.ui.t tVar = this.d;
        if (tVar != null) {
            tVar.e();
        }
        F f = this.g;
        boolean z2 = false;
        if (f != null) {
            if (z) {
                com.fyber.inneractive.sdk.player.f fVar = this.f151a;
                if (fVar != null) {
                    com.fyber.inneractive.sdk.model.vast.b bVar = ((com.fyber.inneractive.sdk.player.n) fVar).p;
                    f.a(bVar != null ? bVar.b : null, g0Var, true);
                    com.fyber.inneractive.sdk.player.n nVar = (com.fyber.inneractive.sdk.player.n) this.f151a;
                    nVar.a(nVar.p, videoClickOrigin, new com.fyber.inneractive.sdk.model.vast.x[]{com.fyber.inneractive.sdk.model.vast.x.EVENT_CLICK});
                }
            } else {
                int i = y.b[videoClickOrigin.ordinal()];
                if (i == 1) {
                    enumC0014g = EnumC0014g.STORE_PROMO_CTA;
                } else if (i == 2) {
                    enumC0014g = EnumC0014g.VIDEO_CLICK;
                } else if (i != 3) {
                    enumC0014g = EnumC0014g.VIDEO_CTA;
                } else {
                    enumC0014g = EnumC0014g.VIDEO_APP_INFO;
                }
                com.fyber.inneractive.sdk.util.C cA = this.g.a(g0Var, enumC0014g);
                com.fyber.inneractive.sdk.player.f fVar2 = this.f151a;
                if (fVar2 != null) {
                    com.fyber.inneractive.sdk.player.n nVar2 = (com.fyber.inneractive.sdk.player.n) fVar2;
                    nVar2.a(nVar2.p, videoClickOrigin, new com.fyber.inneractive.sdk.model.vast.x[]{com.fyber.inneractive.sdk.model.vast.x.EVENT_CLICK});
                    com.fyber.inneractive.sdk.measurement.g gVar = this.f151a.e;
                    if (gVar != null && gVar.c != null) {
                        IAlog.a("%s click", new Object[]{"OMVideo"});
                        try {
                            gVar.c.adUserInteraction(InteractionType.CLICK);
                        } catch (Throwable th) {
                            gVar.a(th);
                        }
                    }
                }
                if (cA.f217a != com.fyber.inneractive.sdk.util.F.FAILED) {
                    z2 = true;
                }
            }
        }
        if (videoClickOrigin == VideoClickOrigin.VIDEO) {
            a(X.VIDEO.a());
        }
        return z2;
    }

    public final boolean a(com.fyber.inneractive.sdk.flow.storepromo.observer.a aVar) {
        com.fyber.inneractive.sdk.flow.storepromo.b bVar;
        com.fyber.inneractive.sdk.player.f fVar = this.f151a;
        if (fVar != null && (bVar = ((com.fyber.inneractive.sdk.player.n) fVar).v) != null) {
            bVar.getClass();
            synchronized (com.fyber.inneractive.sdk.flow.storepromo.b.k) {
                bVar.h.add(aVar);
            }
            return true;
        }
        IAlog.f("Unable to add store promo observer, promo manager is unavailable", new Object[0]);
        return false;
    }
}
