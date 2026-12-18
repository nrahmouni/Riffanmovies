package com.fyber.inneractive.sdk.renderers;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.activities.InneractiveRichMediaVideoPlayerActivityCore;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.L;
import com.fyber.inneractive.sdk.config.S;
import com.fyber.inneractive.sdk.config.T;
import com.fyber.inneractive.sdk.config.U;
import com.fyber.inneractive.sdk.config.Y;
import com.fyber.inneractive.sdk.config.enums.Orientation;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.config.global.features.w;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveContentController;
import com.fyber.inneractive.sdk.external.InneractiveFullScreenAdRewardedListener;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenUnitController;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenVideoContentController;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.WebViewRendererProcessHasGoneError;
import com.fyber.inneractive.sdk.flow.A;
import com.fyber.inneractive.sdk.flow.G;
import com.fyber.inneractive.sdk.flow.K;
import com.fyber.inneractive.sdk.flow.N;
import com.fyber.inneractive.sdk.flow.Q;
import com.fyber.inneractive.sdk.flow.x;
import com.fyber.inneractive.sdk.network.B;
import com.fyber.inneractive.sdk.player.controller.F;
import com.fyber.inneractive.sdk.player.controller.z;
import com.fyber.inneractive.sdk.util.C;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.g0;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class u extends N implements F, com.fyber.inneractive.sdk.flow.storepromo.observer.a {
    public com.fyber.inneractive.sdk.external.g D;
    public v F;
    public com.fyber.inneractive.sdk.interfaces.e w;
    public com.fyber.inneractive.sdk.player.ui.m x;
    public com.fyber.inneractive.sdk.player.controller.b y;
    public WeakReference z;
    public boolean A = false;
    public boolean B = false;
    public boolean C = false;
    public UnitDisplayType E = UnitDisplayType.INTERSTITIAL;
    public boolean G = false;
    public final t H = new t(this);
    public final RelativeLayout.LayoutParams I = new RelativeLayout.LayoutParams(-1, -1);
    public boolean J = false;
    public boolean K = false;

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void a() {
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void a(com.fyber.inneractive.sdk.interfaces.e eVar, Activity activity) throws InneractiveUnitController.AdDisplayError {
        U u;
        super.a(eVar, activity);
        this.w = eVar;
        this.A = false;
        this.B = false;
        this.K = false;
        InneractiveUnitController selectedUnitController = ((A) this).a.getSelectedUnitController();
        if (selectedUnitController != null) {
            if (selectedUnitController instanceof InneractiveFullscreenUnitController) {
                InneractiveContentController selectedContentController = selectedUnitController.getSelectedContentController();
                if (selectedContentController != null) {
                    if (selectedContentController instanceof InneractiveFullscreenVideoContentController) {
                        this.z = new WeakReference((InneractiveFullscreenVideoContentController) selectedContentController);
                    } else {
                        IAlog.f("%sContent controller expected to be InneractiveFullscreenVideoContentController and is %s", IAlog.a(this), selectedContentController.getClass().getSimpleName());
                    }
                }
            } else {
                IAlog.f("%sWrong type of unit controller found. Expecting InneractiveFullscreenUnitController", IAlog.a(this));
            }
        }
        T t = ((A) this).a.getAdContent().d;
        if (t != null && (u = ((S) t).f) != null) {
            this.E = u.j;
        }
        x xVar = ((A) this).b;
        if (xVar != null) {
            ((com.fyber.inneractive.sdk.flow.S) xVar).g();
        }
        x xVar2 = ((A) this).b;
        com.fyber.inneractive.sdk.player.t tVar = xVar2 != null ? ((com.fyber.inneractive.sdk.flow.S) xVar2).i : null;
        Context context = this.w.getLayout().getContext();
        if (tVar != null) {
            com.fyber.inneractive.sdk.player.a aVar = tVar.f;
            if (aVar == null || ((com.fyber.inneractive.sdk.player.f) ((com.fyber.inneractive.sdk.player.n) aVar)).a == null) {
                IAlog.f("%sFull screen video ad renderer is not valid.", IAlog.a(this));
                throw new InneractiveUnitController.AdDisplayError("Full screen video could not be loaded");
            }
            e eVar2 = new e(tVar);
            this.F = eVar2;
            this.x = eVar2.a(context, ((x) ((com.fyber.inneractive.sdk.flow.S) ((A) this).b)).c);
            com.fyber.inneractive.sdk.player.controller.b bVarA = this.F.a(((A) this).a, (com.fyber.inneractive.sdk.flow.S) ((A) this).b);
            this.y = bVarA;
            this.F.b();
            bVarA.b(false);
            z zVar = (z) this.y;
            zVar.g = this;
            zVar.a(this);
            ((com.fyber.inneractive.sdk.player.ui.e) this.x).d();
            this.I.addRule(13);
            this.w.getLayout().addView((View) this.x, this.I);
            ((A) this).j = ((View) this.x).findViewById(R.id.ia_click_overlay);
            this.F.a(this.H);
            this.A = true;
        }
    }

    public final boolean b(x xVar) {
        boolean zBooleanValue;
        Boolean boolC;
        com.fyber.inneractive.sdk.config.global.r rVar;
        v vVar;
        IAConfigManager iAConfigManager = IAConfigManager.O;
        com.fyber.inneractive.sdk.config.o oVar = iAConfigManager.u.b;
        oVar.getClass();
        String str = iAConfigManager.d;
        if ((oVar.b.containsKey(str) ? (com.fyber.inneractive.sdk.config.m) oVar.b.get(str) : new com.fyber.inneractive.sdk.config.m()).a.containsKey("endcard")) {
            return false;
        }
        Object obj = this.y;
        if (obj == null && (vVar = this.F) != null) {
            obj = vVar.a;
        }
        w wVar = null;
        com.fyber.inneractive.sdk.flow.endcard.j jVarI = obj != null ? ((z) obj).i() : null;
        com.fyber.inneractive.sdk.flow.endcard.b bVarA = jVarI != null ? jVarI.b.a() : null;
        if (bVarA == null || bVarA.h() != com.fyber.inneractive.sdk.model.vast.i.Static) {
            return false;
        }
        x xVar2 = ((A) this).b;
        if (xVar2 != null && (rVar = ((x) ((com.fyber.inneractive.sdk.flow.S) xVar2)).c) != null) {
            wVar = (w) rVar.a(w.class);
        }
        UnitDisplayType unitDisplayType = this.E;
        wVar.getClass();
        int i = com.fyber.inneractive.sdk.config.global.features.t.a[unitDisplayType.ordinal()];
        if (i == 1) {
            Boolean boolC2 = wVar.c("countdown_rv");
            if (boolC2 == null) {
                return false;
            }
            zBooleanValue = boolC2.booleanValue();
        } else {
            if (i != 2 || (boolC = wVar.c("countdown_iv")) == null) {
                return false;
            }
            zBooleanValue = boolC.booleanValue();
        }
        return zBooleanValue;
    }

    public final void e() {
        N();
    }

    public final void f() {
        this.J = true;
        K k = ((N) this).v;
        if (k != null) {
            k.cancel();
            ((N) this).v = null;
        }
        if (!((N) this).s) {
            ((N) this).s = true;
            com.fyber.inneractive.sdk.interfaces.e eVar = this.w;
            if (eVar != null) {
                c(eVar.isCloseButtonDisplay());
            }
        }
        com.fyber.inneractive.sdk.interfaces.e eVar2 = this.w;
        if (eVar2 == null || !eVar2.isCloseButtonDisplay()) {
            return;
        }
        d(true ^ ((N) this).t);
    }

    public final boolean B() {
        com.fyber.inneractive.sdk.player.ui.m mVar = this.x;
        return mVar != null && mVar.a();
    }

    public final void E() {
        View view = ((A) this).j;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final boolean G() {
        return this.J;
    }

    public final int I() {
        com.fyber.inneractive.sdk.config.global.r rVar;
        Integer numA;
        x xVar = ((A) this).b;
        if (xVar == null || (rVar = ((x) ((com.fyber.inneractive.sdk.flow.S) xVar)).c) == null || (numA = ((com.fyber.inneractive.sdk.config.global.features.s) rVar.a(com.fyber.inneractive.sdk.config.global.features.s.class)).a("close_clickable_area_dp")) == null) {
            return -1;
        }
        return numA.intValue();
    }

    public final int J() {
        com.fyber.inneractive.sdk.config.global.r rVar;
        Integer numA;
        x xVar = ((A) this).b;
        if (xVar == null || (rVar = ((x) ((com.fyber.inneractive.sdk.flow.S) xVar)).c) == null || (numA = ((com.fyber.inneractive.sdk.config.global.features.s) rVar.a(com.fyber.inneractive.sdk.config.global.features.s.class)).a("close_visible_size_dp")) == null) {
            return -1;
        }
        return numA.intValue();
    }

    public final boolean L() {
        com.fyber.inneractive.sdk.player.ui.m mVar = this.x;
        return mVar != null && ((com.fyber.inneractive.sdk.player.ui.t) mVar).h();
    }

    public final void M() {
        if (this.B || ((A) this).c == null) {
            return;
        }
        this.B = true;
        com.fyber.inneractive.sdk.interfaces.e eVar = this.w;
        if (eVar != null && (eVar.wasDismissedByUser() || IAConfigManager.O.u.b.a("endcard").a())) {
            com.fyber.inneractive.sdk.model.vast.x xVar = com.fyber.inneractive.sdk.model.vast.x.EVENT_CLOSE;
            x xVar2 = ((A) this).b;
            if (xVar2 != null) {
                com.fyber.inneractive.sdk.flow.S s = (com.fyber.inneractive.sdk.flow.S) xVar2;
                if (s.i != null) {
                    String[] strArr = {xVar.a()};
                    com.fyber.inneractive.sdk.player.t tVar = s.i;
                    if (tVar != null) {
                        tVar.a("EVENT_TRACKING", strArr);
                    }
                }
            }
            com.fyber.inneractive.sdk.model.vast.x xVar3 = com.fyber.inneractive.sdk.model.vast.x.EVENT_CLOSE_LINEAR;
            x xVar4 = ((A) this).b;
            if (xVar4 != null) {
                com.fyber.inneractive.sdk.flow.S s2 = (com.fyber.inneractive.sdk.flow.S) xVar4;
                if (s2.i != null) {
                    String[] strArr2 = {xVar3.a()};
                    com.fyber.inneractive.sdk.player.t tVar2 = s2.i;
                    if (tVar2 != null) {
                        tVar2.a("EVENT_TRACKING", strArr2);
                    }
                }
            }
        }
        ((InneractiveFullscreenAdEventsListener) ((A) this).c).onAdDismissed(((A) this).a);
    }

    public final void N() {
        T t;
        L l;
        x xVar = ((A) this).b;
        if (xVar == null || (t = ((x) ((com.fyber.inneractive.sdk.flow.S) xVar)).d) == null || (l = ((S) t).c) == null) {
            return;
        }
        UnitDisplayType unitDisplayType = l.b;
        Y y = IAConfigManager.O.x;
        com.fyber.inneractive.sdk.cache.session.enums.c cVar = unitDisplayType == UnitDisplayType.REWARDED ? com.fyber.inneractive.sdk.cache.session.enums.c.REWARDED_VIDEO : com.fyber.inneractive.sdk.cache.session.enums.c.INTERSTITIAL_VIDEO;
        com.fyber.inneractive.sdk.cache.session.enums.a aVar = com.fyber.inneractive.sdk.cache.session.enums.a.CLICK;
        com.fyber.inneractive.sdk.cache.session.e eVar = y.a;
        if (eVar != null) {
            com.fyber.inneractive.sdk.util.r.a.execute(new com.fyber.inneractive.sdk.cache.session.d(eVar, aVar, cVar));
        }
    }

    public final void c() {
        if (!this.C) {
            ((N) this).u.a(true);
        }
        this.C = true;
    }

    public final void destroy() {
        com.fyber.inneractive.sdk.interfaces.e eVar = this.w;
        if (eVar != null) {
            eVar.destroy();
        }
        if (this.A) {
            M();
        }
        com.fyber.inneractive.sdk.player.controller.b bVar = this.y;
        if (bVar != null) {
            ((z) bVar).b(this);
            this.y.destroy();
            this.y = null;
        }
        com.fyber.inneractive.sdk.player.ui.m mVar = this.x;
        if (mVar != null) {
            mVar.destroy();
            this.x = null;
        }
        this.w = null;
        this.z = null;
        super.destroy();
    }

    public final void e(boolean z) {
        if (L() && this.J) {
            return;
        }
        if (z) {
            com.fyber.inneractive.sdk.player.controller.b bVar = this.y;
            com.fyber.inneractive.sdk.flow.endcard.j jVarI = bVar != null ? ((z) bVar).i() : null;
            com.fyber.inneractive.sdk.flow.endcard.o oVar = jVarI != null ? (com.fyber.inneractive.sdk.flow.endcard.o) jVarI.b.a(com.fyber.inneractive.sdk.model.vast.i.FMP_End_Card) : null;
            ((N) this).u.a(oVar != null ? oVar.g().toString() : null);
            return;
        }
        com.fyber.inneractive.sdk.util.a aVar = ((N) this).u;
        aVar.d = 0L;
        aVar.e = 0L;
        aVar.f = 0L;
        aVar.b = false;
    }

    public final void h() {
        com.fyber.inneractive.sdk.interfaces.e eVar = this.w;
        if (eVar != null) {
            eVar.dismissAd(false);
        }
        a(new WebViewRendererProcessHasGoneError());
    }

    public final void i() {
        com.fyber.inneractive.sdk.interfaces.e eVar = this.w;
        if (eVar != null) {
            eVar.dismissAd(true);
        }
    }

    public final void j() {
        Y y = IAConfigManager.O.x;
        com.fyber.inneractive.sdk.cache.session.enums.c cVar = this.E == UnitDisplayType.INTERSTITIAL ? com.fyber.inneractive.sdk.cache.session.enums.c.INTERSTITIAL_VIDEO : com.fyber.inneractive.sdk.cache.session.enums.c.REWARDED_VIDEO;
        com.fyber.inneractive.sdk.cache.session.enums.a aVar = com.fyber.inneractive.sdk.cache.session.enums.a.IMPRESSION;
        com.fyber.inneractive.sdk.cache.session.e eVar = y.a;
        if (eVar != null) {
            com.fyber.inneractive.sdk.util.r.a.execute(new com.fyber.inneractive.sdk.cache.session.d(eVar, aVar, cVar));
        }
        C();
    }

    public final void onCompleted() {
        InneractiveFullscreenVideoContentController inneractiveFullscreenVideoContentController = (InneractiveFullscreenVideoContentController) com.fyber.inneractive.sdk.util.t.a(this.z);
        if (inneractiveFullscreenVideoContentController != null) {
            inneractiveFullscreenVideoContentController.onCompleted();
        }
        Y y = IAConfigManager.O.x;
        UnitDisplayType unitDisplayType = this.E;
        UnitDisplayType unitDisplayType2 = UnitDisplayType.REWARDED;
        com.fyber.inneractive.sdk.cache.session.enums.c cVar = unitDisplayType == unitDisplayType2 ? com.fyber.inneractive.sdk.cache.session.enums.c.REWARDED_VIDEO : com.fyber.inneractive.sdk.cache.session.enums.c.INTERSTITIAL_VIDEO;
        com.fyber.inneractive.sdk.cache.session.enums.a aVar = com.fyber.inneractive.sdk.cache.session.enums.a.COMPLETION;
        com.fyber.inneractive.sdk.cache.session.e eVar = y.a;
        if (eVar != null) {
            com.fyber.inneractive.sdk.util.r.a.execute(new com.fyber.inneractive.sdk.cache.session.d(eVar, aVar, cVar));
        }
        if (this.E == unitDisplayType2) {
            com.fyber.inneractive.sdk.external.g gVar = this.D;
            if (gVar != null) {
                G g = (G) com.fyber.inneractive.sdk.util.t.a(((Q) gVar.a).mAdSpot);
                InneractiveFullScreenAdRewardedListener inneractiveFullScreenAdRewardedListener = gVar.a.b;
                if (inneractiveFullScreenAdRewardedListener != null && g != null) {
                    inneractiveFullScreenAdRewardedListener.onAdRewarded(g);
                }
            }
            F();
        }
        x xVar = ((A) this).b;
        if (xVar == null || ((com.fyber.inneractive.sdk.flow.S) xVar).i == null) {
            return;
        }
        H();
    }

    public final void onPlayerError() {
        InneractiveFullscreenVideoContentController inneractiveFullscreenVideoContentController = (InneractiveFullscreenVideoContentController) com.fyber.inneractive.sdk.util.t.a(this.z);
        com.fyber.inneractive.sdk.interfaces.e eVar = this.w;
        if (eVar != null) {
            eVar.dismissAd(false);
        }
        if (inneractiveFullscreenVideoContentController != null) {
            inneractiveFullscreenVideoContentController.onPlayerError();
        }
    }

    public final void onProgress(int i, int i2) {
        InneractiveFullscreenVideoContentController inneractiveFullscreenVideoContentController = (InneractiveFullscreenVideoContentController) com.fyber.inneractive.sdk.util.t.a(this.z);
        if (inneractiveFullscreenVideoContentController != null) {
            inneractiveFullscreenVideoContentController.onProgress(i, i2);
        }
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final boolean t() {
        com.fyber.inneractive.sdk.player.t tVar;
        com.fyber.inneractive.sdk.player.controller.b bVar;
        com.fyber.inneractive.sdk.interfaces.e eVar;
        com.fyber.inneractive.sdk.player.ui.m mVar;
        com.fyber.inneractive.sdk.flow.storepromo.controller.b bVar2;
        com.fyber.inneractive.sdk.flow.storepromo.ui.c cVar;
        View view;
        com.fyber.inneractive.sdk.flow.storepromo.ui.c cVar2;
        View view2;
        x xVar = ((A) this).b;
        if (xVar == null || (tVar = ((com.fyber.inneractive.sdk.flow.S) xVar).i) == null || (bVar = this.y) == null || (eVar = this.w) == null || (mVar = this.x) == null) {
            return false;
        }
        com.fyber.inneractive.sdk.player.n nVar = (com.fyber.inneractive.sdk.player.n) tVar.f;
        com.fyber.inneractive.sdk.flow.storepromo.b bVar3 = nVar.v;
        if (bVar3 != null && (bVar2 = bVar3.d) != null && (cVar = bVar2.d) != null && cVar.b != null && (view = cVar.a) != null && view.getParent() != null && cVar.b.getVisibility() == 0) {
            com.fyber.inneractive.sdk.flow.storepromo.b bVar4 = nVar.v;
            com.fyber.inneractive.sdk.flow.storepromo.controller.b bVar5 = bVar4.d;
            if (bVar5 == null || (cVar2 = bVar5.d) == null || cVar2.b == null || (view2 = cVar2.a) == null || view2.getParent() == null || cVar2.b.getVisibility() != 0) {
                IAlog.f("StorePromoManager: hidePromo: unable hide promo: controller null or not ready", new Object[0]);
            } else {
                bVar4.d.a();
            }
        } else if (((com.fyber.inneractive.sdk.player.ui.t) mVar).h()) {
            if (((N) this).p) {
                eVar.dismissAd(true);
            }
        } else if (bVar.b()) {
            ((z) bVar).f(true);
        }
        return true;
    }

    public final void v() {
        View view = ((A) this).j;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public final long K() {
        com.fyber.inneractive.sdk.flow.endcard.j jVarI;
        int iA;
        long j;
        com.fyber.inneractive.sdk.flow.endcard.j jVar;
        com.fyber.inneractive.sdk.flow.endcard.b bVarA;
        v vVar;
        int iIntValue;
        boolean z = true;
        if (InneractiveAdManager.isCurrentUserAChild()) {
            if (A()) {
                Integer numA = ((com.fyber.inneractive.sdk.config.global.features.c) ((x) ((com.fyber.inneractive.sdk.flow.S) ((A) this).b)).c.a(com.fyber.inneractive.sdk.config.global.features.c.class)).a("end_card_skip_time_sec");
                if (numA != null) {
                    iIntValue = numA.intValue();
                } else {
                    iIntValue = 0;
                }
                if (iIntValue < 0 || iIntValue > 5) {
                    iIntValue = 0;
                }
                if (iIntValue > 0) {
                    IAlog.a("%s: overriding endcard dismiss time with child mode with %d", IAlog.a(this), Integer.valueOf(iIntValue));
                    return iIntValue;
                }
            }
            IAlog.a("%s: overriding endcard dismiss time with child mode with %d", IAlog.a(this), 0);
            return 0L;
        }
        IAConfigManager iAConfigManager = IAConfigManager.O;
        com.fyber.inneractive.sdk.config.l lVarA = iAConfigManager.u.b.a("endcard");
        Object obj = this.y;
        if (obj == null && (vVar = this.F) != null) {
            obj = vVar.a;
        }
        View viewB = null;
        if (obj != null) {
            jVarI = ((z) obj).i();
        } else {
            jVarI = null;
        }
        if (jVarI != null) {
            com.fyber.inneractive.sdk.flow.endcard.b bVarA2 = jVarI.b.a();
            if (bVarA2 != null) {
                iA = bVarA2.f;
            } else {
                iA = jVarI.g;
            }
        } else {
            iA = iAConfigManager.u.b.a("vast_endcard_x_delay", 5, 0);
        }
        long j2 = iA;
        String str = "endcard_cr";
        if (lVarA.a.containsKey("endcard_cr") || lVarA.a.containsKey("endcard_ci")) {
            if (this.E != UnitDisplayType.REWARDED) {
                str = "endcard_ci";
            }
            try {
                if (lVarA.a.containsKey(str)) {
                    j = Long.parseLong((String) lVarA.a.get(str));
                } else {
                    j = j2;
                }
            } catch (Exception unused) {
            }
            if (j >= 0 && j <= 5) {
                IAlog.a("%s : overriding endcard dismiss time for type: %s with: %d sec.", IAlog.a(this), this.E, Long.valueOf(j));
                ((N) this).t = true;
                j2 = j;
            }
        }
        long j3 = j2 * 1000;
        com.fyber.inneractive.sdk.player.controller.b bVar = this.y;
        if (bVar != null) {
            z zVar = (z) bVar;
            com.fyber.inneractive.sdk.player.f fVar = zVar.a;
            if (fVar != null) {
                jVar = ((com.fyber.inneractive.sdk.player.n) fVar).t;
            } else {
                jVar = null;
            }
            if (jVar != null && (bVarA = jVar.b.a()) != null) {
                viewB = bVarA.f().b();
            }
            com.fyber.inneractive.sdk.player.ui.t tVar = zVar.d;
            if (viewB != null) {
                z = false;
            }
            tVar.a(z, j3);
        }
        return j3;
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void k() {
        M();
        InneractiveAdSpot inneractiveAdSpot = ((A) this).a;
        if (inneractiveAdSpot != null && (inneractiveAdSpot instanceof G)) {
            ((G) inneractiveAdSpot).a();
        }
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void m() {
        super.m();
        com.fyber.inneractive.sdk.util.a aVar = ((N) this).u;
        if (aVar.b && aVar.e > 0) {
            aVar.f += System.currentTimeMillis() - aVar.e;
            aVar.e = 0L;
        }
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void r() {
        super.r();
        com.fyber.inneractive.sdk.util.a aVar = ((N) this).u;
        if (aVar.b) {
            aVar.e = System.currentTimeMillis();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0040, code lost:
    
        if ((!((r2 == null || (r2 = ((com.fyber.inneractive.sdk.response.e) r2).E) == null || !android.text.TextUtils.equals(r2, "1")) ? false : true)) == false) goto L47;
     */
    @Override // com.fyber.inneractive.sdk.interfaces.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(boolean r6) {
        /*
            r5 = this;
            r5.e(r6)
            com.fyber.inneractive.sdk.player.controller.b r6 = r5.y
            r0 = 0
            if (r6 == 0) goto Lf
            com.fyber.inneractive.sdk.player.controller.z r6 = (com.fyber.inneractive.sdk.player.controller.z) r6
            com.fyber.inneractive.sdk.flow.endcard.j r6 = r6.i()
            goto L10
        Lf:
            r6 = r0
        L10:
            com.fyber.inneractive.sdk.player.ui.m r1 = r5.x
            if (r1 == 0) goto L22
            com.fyber.inneractive.sdk.player.ui.t r1 = (com.fyber.inneractive.sdk.player.ui.t) r1
            android.view.ViewGroup r1 = r1.q
            if (r1 == 0) goto L22
            int r1 = r1.getVisibility()
            if (r1 != 0) goto L22
            goto L94
        L22:
            boolean r1 = r5.G
            if (r1 != 0) goto L94
            r1 = 0
            if (r6 == 0) goto L43
            com.fyber.inneractive.sdk.flow.V r2 = r6.a
            com.fyber.inneractive.sdk.response.g r2 = r2.d
            r3 = 1
            if (r2 == 0) goto L3e
            java.lang.String r2 = r2.E
            if (r2 == 0) goto L3e
            java.lang.String r4 = "1"
            boolean r2 = android.text.TextUtils.equals(r2, r4)
            if (r2 == 0) goto L3e
            r2 = r3
            goto L3f
        L3e:
            r2 = r1
        L3f:
            r2 = r2 ^ r3
            if (r2 != 0) goto L43
            goto L94
        L43:
            if (r6 == 0) goto L4a
            com.fyber.inneractive.sdk.flow.endcard.b r6 = r6.a()
            goto L4b
        L4a:
            r6 = r0
        L4b:
            if (r6 == 0) goto L8c
            r5.J = r1
            r5.p = r1
            com.fyber.inneractive.sdk.interfaces.e r2 = r5.k
            if (r2 == 0) goto L58
            r2.disableCloseButton()
        L58:
            com.fyber.inneractive.sdk.util.a r2 = r5.u
            r3 = 0
            r2.d = r3
            r2.e = r3
            r2.f = r3
            r2.b = r1
            java.lang.Runnable r1 = r5.l
            if (r1 == 0) goto L6f
            android.os.Handler r2 = com.fyber.inneractive.sdk.util.r.b
            r2.removeCallbacks(r1)
            r5.l = r0
        L6f:
            java.lang.Runnable r1 = r5.n
            if (r1 == 0) goto L7a
            android.os.Handler r2 = com.fyber.inneractive.sdk.util.r.b
            r2.removeCallbacks(r1)
            r5.n = r0
        L7a:
            r5.H()
            com.fyber.inneractive.sdk.renderers.v r0 = r5.F
            com.fyber.inneractive.sdk.player.controller.z r0 = r0.a
            r0.a(r6)
            com.fyber.inneractive.sdk.interfaces.e r6 = r5.w
            if (r6 == 0) goto L9b
            r6.secondEndCardWasDisplayed()
            goto L9b
        L8c:
            com.fyber.inneractive.sdk.interfaces.e r6 = r5.w
            if (r6 == 0) goto L9b
            r6.destroy()
            goto L9b
        L94:
            com.fyber.inneractive.sdk.interfaces.e r6 = r5.w
            if (r6 == 0) goto L9b
            r6.destroy()
        L9b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.renderers.u.b(boolean):void");
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void a(com.fyber.inneractive.sdk.external.g gVar) {
        this.D = gVar;
    }

    public final C a(g0 g0Var, com.fyber.inneractive.sdk.util.g gVar) {
        Context context;
        com.fyber.inneractive.sdk.response.e eVar;
        com.fyber.inneractive.sdk.model.vast.b bVar;
        N();
        if (this.x.getContext() == null) {
            context = com.fyber.inneractive.sdk.util.o.a;
        } else {
            context = this.x.getContext();
        }
        x xVar = ((A) this).b;
        return a(context, (xVar == null || (eVar = ((x) ((com.fyber.inneractive.sdk.flow.S) xVar)).b) == null || (bVar = ((com.fyber.inneractive.sdk.response.g) eVar).O) == null) ? null : bVar.b, g0Var, gVar);
    }

    public final void a(boolean z, Orientation orientation) {
        com.fyber.inneractive.sdk.interfaces.e eVar = this.w;
        if (eVar != null) {
            eVar.setActivityOrientation(z, orientation);
        }
    }

    public final void a(String str, String str2) {
        IAlog.a(IAlog.a(this) + "full screen video ad renderer callback: onSuspiciousNoUserWebActionDetected", new Object[0]);
        com.fyber.inneractive.sdk.interfaces.e eVar = this.w;
        if (eVar == null || eVar.getLayout() == null || this.w.getLayout().getContext() == null) {
            return;
        }
        if (!this.K) {
            B.a(this.w.getLayout().getContext(), str, str2, ((A) this).b);
            this.K = true;
            IAlog.a(IAlog.a(this) + "reporting auto redirect", new Object[0]);
            return;
        }
        IAlog.a(IAlog.a(this) + "redirect already reported for this ad", new Object[0]);
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final boolean b(com.fyber.inneractive.sdk.flow.storepromo.observer.a aVar) {
        com.fyber.inneractive.sdk.player.controller.b bVar = this.y;
        if (bVar == null) {
            IAlog.f("Unable to register store promo observer - ui controller unavailable", new Object[0]);
            return false;
        }
        return ((z) bVar).a(aVar);
    }

    public final C a(String str, g0 g0Var, boolean z) {
        v vVar;
        if (this.E == UnitDisplayType.INTERSTITIAL) {
            this.G = true;
        }
        Object obj = this.y;
        if (obj == null && (vVar = this.F) != null) {
            obj = vVar.a;
        }
        com.fyber.inneractive.sdk.flow.endcard.j jVarI = obj != null ? ((z) obj).i() : null;
        com.fyber.inneractive.sdk.flow.endcard.b bVarA = jVarI != null ? jVarI.b.a() : null;
        if (bVarA != null) {
            N();
            C cA = a(bVarA.c.a, str, g0Var, bVarA.g());
            if (cA.a != com.fyber.inneractive.sdk.util.F.FAILED) {
                com.fyber.inneractive.sdk.flow.S s = bVarA.c.b;
                String[] strArr = {com.fyber.inneractive.sdk.model.vast.x.EVENT_CLICK.toString()};
                com.fyber.inneractive.sdk.player.t tVar = s.i;
                if (tVar != null) {
                    tVar.a("EVENT_TRACKING", strArr);
                }
            }
            return cA;
        }
        return new C(com.fyber.inneractive.sdk.util.F.FAILED, new Exception("No Companion clicked"));
    }

    public final void a(boolean z) {
        com.fyber.inneractive.sdk.player.t tVar;
        com.fyber.inneractive.sdk.interfaces.e eVar;
        if (z) {
            com.fyber.inneractive.sdk.model.vast.x xVar = com.fyber.inneractive.sdk.model.vast.x.EVENT_SKIP;
            x xVar2 = ((A) this).b;
            if (xVar2 != null) {
                com.fyber.inneractive.sdk.flow.S s = (com.fyber.inneractive.sdk.flow.S) xVar2;
                if (s.i != null) {
                    String[] strArr = {xVar.a()};
                    com.fyber.inneractive.sdk.player.t tVar2 = s.i;
                    if (tVar2 != null) {
                        tVar2.a("EVENT_TRACKING", strArr);
                    }
                }
            }
        }
        x xVar3 = ((A) this).b;
        if (xVar3 == null || (tVar = ((com.fyber.inneractive.sdk.flow.S) xVar3).i) == null) {
            return;
        }
        tVar.a("TRACKING_COMPLETED", new String[0]);
        H();
        String[] strArr2 = new String[0];
        com.fyber.inneractive.sdk.player.t tVar3 = ((com.fyber.inneractive.sdk.flow.S) ((A) this).b).i;
        if (tVar3 != null) {
            tVar3.a("TRACKING_COMPLETED", strArr2);
        }
        if (IAConfigManager.O.u.b.a("endcard").a() && z && (eVar = this.w) != null) {
            eVar.destroy();
        }
        e(z);
    }

    public final void a(View view, String str) {
        if (view != null) {
            InneractiveRichMediaVideoPlayerActivityCore.startRichMediaIntent(c(view), str);
            a(c(view), Float.NaN, Float.NaN);
        }
    }

    public final void a(View view) {
        a(c(view), Float.NaN, Float.NaN);
    }

    public final long a(long j) {
        if (((N) this).t) {
            return j;
        }
        long j2 = 12;
        try {
            j2 = Long.parseLong(IAConfigManager.O.u.b.a("vast_endcard_x_fallback_delay", Long.toString(12L)));
        } catch (Throwable unused) {
        }
        return j2 * 1000;
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void a(com.fyber.inneractive.sdk.flow.storepromo.observer.a aVar) {
        com.fyber.inneractive.sdk.player.controller.b bVar = this.y;
        if (bVar == null) {
            IAlog.f("Unable to unregister store promo observer - ui controller unavailable", new Object[0]);
        } else {
            ((z) bVar).b(aVar);
        }
    }

    public final void a(com.fyber.inneractive.sdk.flow.storepromo.observer.b bVar) {
        if (this.E == UnitDisplayType.INTERSTITIAL) {
            IAlog.a("InneractiveFullscreenVideoAdRenderer: update: StorePromo isClicked: %s", Boolean.valueOf(bVar.b));
            this.G = bVar.b;
        }
    }
}
