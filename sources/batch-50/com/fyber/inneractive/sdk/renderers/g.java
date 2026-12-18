package com.fyber.inneractive.sdk.renderers;

import android.content.Context;
import android.view.ViewGroup;
import com.fyber.inneractive.sdk.activities.InneractiveRichMediaVideoPlayerActivityCore;
import com.fyber.inneractive.sdk.config.L;
import com.fyber.inneractive.sdk.config.S;
import com.fyber.inneractive.sdk.config.T;
import com.fyber.inneractive.sdk.config.enums.Orientation;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.WebViewRendererProcessHasGoneError;
import com.fyber.inneractive.sdk.flow.A;
import com.fyber.inneractive.sdk.flow.O;
import com.fyber.inneractive.sdk.flow.x;
import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;
import com.fyber.inneractive.sdk.util.C;
import com.fyber.inneractive.sdk.util.F;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.g0;
import com.fyber.inneractive.sdk.web.B;
import com.safedk.android.internal.special.SpecialsBridge;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class g implements B {
    public final /* synthetic */ k a;

    public final C a(String str, g0 g0Var) {
        T t;
        L l;
        k kVar = this.a;
        kVar.getClass();
        IAlog.a("%sweb view callback: onClicked", IAlog.a(kVar));
        ViewGroup viewGroup = this.a.p;
        Context context = (viewGroup == null || viewGroup.getContext() == null) ? com.fyber.inneractive.sdk.util.o.a : this.a.p.getContext();
        if (context != null) {
            k kVar2 = this.a;
            if (((A) kVar2).f) {
                x xVar = ((A) kVar2).b;
                com.fyber.inneractive.sdk.response.e eVar = xVar != null ? ((x) ((O) xVar)).b : null;
                if (eVar != null) {
                    A.a(eVar);
                }
                x xVar2 = ((A) this.a).b;
                if (xVar2 != null && (t = ((x) ((O) xVar2)).d) != null && (l = ((S) t).c) != null) {
                    A.a(com.fyber.inneractive.sdk.cache.session.enums.a.CLICK, l.b == UnitDisplayType.MRECT ? com.fyber.inneractive.sdk.cache.session.enums.c.RECTANGLE_DISPLAY : com.fyber.inneractive.sdk.cache.session.enums.c.BANNER_DISPLAY);
                }
                return this.a.a(context, str, g0Var, com.fyber.inneractive.sdk.util.g.DISPLAY);
            }
        }
        return new C(F.FAILED, new Exception("No context or no native click detected"));
    }

    public final void a(boolean z, Orientation orientation) {
    }

    public final void b(boolean z) {
    }

    public g(k kVar) {
        this.a = kVar;
    }

    public final void b() {
        this.a.c(true);
        k kVar = this.a;
        kVar.getClass();
        IAlog.a("%sweb view callback: onResize", IAlog.a(kVar));
        k kVar2 = this.a;
        InneractiveUnitController.EventsListener eventsListener = ((A) kVar2).c;
        if (eventsListener != null) {
            ((InneractiveAdViewEventsListener) eventsListener).onAdResized(((A) kVar2).a);
        }
    }

    public final void c() {
        k kVar = this.a;
        kVar.getClass();
        IAlog.a("%sweb view callback: onExpand", IAlog.a(kVar));
        k kVar2 = this.a;
        InneractiveUnitController.EventsListener eventsListener = ((A) kVar2).c;
        if (eventsListener != null) {
            SpecialsBridge.fyberOnAdExpanded((InneractiveAdViewEventsListener) eventsListener, ((A) kVar2).a);
        }
        k kVar3 = this.a;
        kVar3.getClass();
        IAlog.a("%sweb view callback: onExpand", IAlog.a(kVar3));
        this.a.c(true);
    }

    public final void d() {
        k kVar = this.a;
        kVar.a(kVar.w(), Float.NaN, Float.NaN);
        this.a.D();
    }

    public final void onClose() {
        k kVar = this.a;
        kVar.getClass();
        IAlog.a("%sweb view callback: onClose", IAlog.a(kVar));
        k kVar2 = this.a;
        InneractiveUnitController.EventsListener eventsListener = ((A) kVar2).c;
        if (eventsListener != null) {
            ((InneractiveAdViewEventsListener) eventsListener).onAdCollapsed(((A) kVar2).a);
        }
        this.a.K();
        k kVar3 = this.a;
        kVar3.getClass();
        IAlog.a("%sweb view callback: onClose", IAlog.a(kVar3));
    }

    public final void a() {
        this.a.a(new WebViewRendererProcessHasGoneError());
    }

    public final void a(String str, String str2) {
        k kVar = this.a;
        kVar.getClass();
        IAlog.a("%sweb view callback: onSuspiciousNoUserWebActionDetected", IAlog.a(kVar));
        ViewGroup viewGroup = this.a.p;
        if (viewGroup == null || viewGroup.getContext() == null) {
            return;
        }
        k kVar2 = this.a;
        if (!kVar2.v) {
            com.fyber.inneractive.sdk.network.B.a(kVar2.p.getContext(), str, str2, ((A) this.a).b);
            k kVar3 = this.a;
            kVar3.v = true;
            IAlog.a("%sreporting auto redirect", IAlog.a(kVar3));
            return;
        }
        IAlog.a("%sredirect already reported for this ad", IAlog.a(kVar2));
    }

    public final void a(boolean z) {
        T t;
        L l;
        com.fyber.inneractive.sdk.cache.session.enums.c cVar;
        k kVar = this.a;
        kVar.getClass();
        IAlog.a("%sweb view callback: onVisibilityChanged: %s", IAlog.a(kVar), Boolean.valueOf(z));
        if (z) {
            k kVar2 = this.a;
            if (!kVar2.o) {
                IAlog.a("%sonShownForTheFirstTime called", IAlog.a(kVar2));
                x xVar = ((A) kVar2).b;
                com.fyber.inneractive.sdk.response.e eVar = xVar != null ? ((x) ((O) xVar)).b : null;
                if (eVar != null) {
                    IAmraidWebViewController iAmraidWebViewController = kVar2.m;
                    if (iAmraidWebViewController != null) {
                        iAmraidWebViewController.l();
                    }
                    kVar2.b(eVar);
                    kVar2.C();
                }
                long jI = kVar2.I();
                kVar2.k = jI;
                if (jI != 0) {
                    kVar2.a(true, jI);
                }
                x xVar2 = ((A) kVar2).b;
                if (xVar2 != null && (t = ((x) ((O) xVar2)).d) != null && (l = ((S) t).c) != null) {
                    com.fyber.inneractive.sdk.cache.session.enums.a aVar = com.fyber.inneractive.sdk.cache.session.enums.a.IMPRESSION;
                    if (l.b == UnitDisplayType.MRECT) {
                        cVar = com.fyber.inneractive.sdk.cache.session.enums.c.RECTANGLE_DISPLAY;
                    } else {
                        cVar = com.fyber.inneractive.sdk.cache.session.enums.c.BANNER_DISPLAY;
                    }
                    A.a(aVar, cVar);
                }
                this.a.o = true;
                return;
            }
            d dVar = kVar2.y;
            if (dVar != null && !dVar.h && !dVar.g && dVar.f != 0) {
                dVar.f = 0L;
                dVar.g = true;
                dVar.a();
            }
            this.a.K();
            return;
        }
        d dVar2 = this.a.y;
        if (dVar2 != null && dVar2.g) {
            dVar2.g = false;
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(dVar2.j);
        }
        this.a.c(false);
    }

    public final boolean a(String str) {
        Context contextA = com.fyber.inneractive.sdk.util.o.a(this.a.x());
        boolean zStartRichMediaIntent = InneractiveRichMediaVideoPlayerActivityCore.startRichMediaIntent(contextA, str);
        if (zStartRichMediaIntent) {
            k kVar = this.a;
            if (((A) kVar).c != null) {
                kVar.a(contextA, Float.NaN, Float.NaN);
            }
        }
        return zStartRichMediaIntent;
    }

    public final void a(IAmraidWebViewController.MraidVideoFailedToDisplayError mraidVideoFailedToDisplayError) {
        k kVar = this.a;
        InneractiveUnitController.EventsListener eventsListener = ((A) kVar).c;
        if (eventsListener != null) {
            ((InneractiveAdViewEventsListener) eventsListener).onAdEnteredErrorState(((A) kVar).a, mraidVideoFailedToDisplayError);
        }
    }
}
