package com.fyber.inneractive.sdk.renderers;

import android.content.Context;
import com.fyber.inneractive.sdk.activities.InneractiveRichMediaVideoPlayerActivityCore;
import com.fyber.inneractive.sdk.config.enums.Orientation;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.WebViewRendererProcessHasGoneError;
import com.fyber.inneractive.sdk.flow.A;
import com.fyber.inneractive.sdk.flow.L;
import com.fyber.inneractive.sdk.flow.N;
import com.fyber.inneractive.sdk.flow.O;
import com.fyber.inneractive.sdk.flow.x;
import com.fyber.inneractive.sdk.network.B;
import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;
import com.fyber.inneractive.sdk.util.C;
import com.fyber.inneractive.sdk.util.F;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.g0;
import com.fyber.inneractive.sdk.util.u0;
import com.fyber.inneractive.sdk.util.w0;
import com.fyber.inneractive.sdk.web.G;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class r implements G {
    public final /* synthetic */ s a;

    public final C a(String str, g0 g0Var) {
        s sVar = this.a;
        sVar.getClass();
        IAlog.a("%sweb view callback: onClicked", IAlog.a(sVar));
        Context contextW = this.a.w();
        s sVar2 = this.a;
        com.fyber.inneractive.sdk.interfaces.e eVar = ((N) sVar2).k;
        if (eVar != null) {
            contextW = sVar2.c(eVar.getLayout());
        }
        s sVar3 = this.a;
        if (!((A) sVar3).f) {
            return new C(F.FAILED, new Exception("No context or no native click detected"));
        }
        x xVar = ((A) sVar3).b;
        com.fyber.inneractive.sdk.response.e eVar2 = xVar == null ? null : ((x) ((O) xVar)).b;
        if (eVar2 != null) {
            A.a(eVar2);
        }
        A.a(com.fyber.inneractive.sdk.cache.session.enums.a.CLICK, this.a.F == UnitDisplayType.REWARDED ? com.fyber.inneractive.sdk.cache.session.enums.c.REWARDED_DISPLAY : com.fyber.inneractive.sdk.cache.session.enums.c.INTERSTITIAL_DISPLAY);
        return this.a.a(contextW, str, g0Var, com.fyber.inneractive.sdk.util.g.DISPLAY);
    }

    public final void b() {
        s sVar = this.a;
        sVar.getClass();
        IAlog.a("%sweb view callback: onResize", IAlog.a(sVar));
    }

    public r(s sVar) {
        this.a = sVar;
    }

    public final void c() {
        s sVar = this.a;
        sVar.getClass();
        IAlog.a("%sweb view callback: onExpand", IAlog.a(sVar));
        s sVar2 = this.a;
        sVar2.C = true;
        sVar2.N();
    }

    public final void d() {
        s sVar = this.a;
        sVar.a(sVar.w(), Float.NaN, Float.NaN);
    }

    public final void onClose() {
        s sVar = this.a;
        sVar.getClass();
        IAlog.a("%sweb view callback: onClose", IAlog.a(sVar));
        s sVar2 = this.a;
        if (sVar2.C) {
            sVar2.C = false;
            sVar2.N();
            return;
        }
        if (sVar2.F == UnitDisplayType.REWARDED) {
            sVar2.M();
        }
        com.fyber.inneractive.sdk.interfaces.e eVar = ((N) this.a).k;
        if (eVar != null) {
            eVar.dismissAd(true);
        }
    }

    public final void b(boolean z) {
        if (z) {
            s sVar = this.a;
            if (!((N) sVar).s) {
                ((N) sVar).s = true;
                com.fyber.inneractive.sdk.interfaces.e eVar = ((N) sVar).k;
                if (eVar != null) {
                    sVar.c(eVar.isCloseButtonDisplay());
                }
            }
            s sVar2 = this.a;
            if (!((N) sVar2).q) {
                ((N) sVar2).q = true;
                w0 w0Var = new w0(TimeUnit.MILLISECONDS, ((N) sVar2).r);
                ((N) sVar2).m = w0Var;
                w0Var.e = new L(sVar2);
                u0 u0Var = new u0(w0Var);
                w0Var.c = u0Var;
                w0Var.d = false;
                u0Var.sendEmptyMessage(1932593528);
            }
            com.fyber.inneractive.sdk.interfaces.e eVar2 = ((N) this.a).k;
            if (eVar2 == null || !eVar2.isCloseButtonDisplay()) {
                return;
            }
            s sVar3 = this.a;
            ((N) sVar3).p = false;
            com.fyber.inneractive.sdk.interfaces.e eVar3 = ((N) sVar3).k;
            if (eVar3 != null) {
                eVar3.disableCloseButton();
            }
            com.fyber.inneractive.sdk.util.a aVar = ((N) sVar3).u;
            aVar.d = 0L;
            aVar.e = 0L;
            aVar.f = 0L;
            aVar.b = false;
        }
    }

    public final void a() {
        this.a.a(new WebViewRendererProcessHasGoneError());
        this.a.destroy();
    }

    public final void a(String str, String str2) {
        s sVar = this.a;
        sVar.getClass();
        IAlog.a("%sweb view callback: onSuspiciousNoUserWebActionDetected", IAlog.a(sVar));
        com.fyber.inneractive.sdk.interfaces.e eVar = ((N) this.a).k;
        if (eVar == null || eVar.getLayout() == null) {
            return;
        }
        s sVar2 = this.a;
        if (!sVar2.D) {
            B.a(((N) sVar2).k.getLayout().getContext(), str, str2, ((A) this.a).b);
            s sVar3 = this.a;
            sVar3.D = true;
            IAlog.a("%sreporting auto redirect", IAlog.a(sVar3));
            return;
        }
        IAlog.a("%sredirect already reported for this ad", IAlog.a(sVar2));
    }

    public final void a(boolean z) {
        if (z) {
            s sVar = this.a;
            if (!sVar.x) {
                sVar.x = true;
                s.a(sVar);
            }
        }
        s sVar2 = this.a;
        sVar2.getClass();
        IAlog.a("%sweb view callback: onVisibilityChanged: %s", IAlog.a(sVar2), Boolean.valueOf(z));
    }

    public final void a(boolean z, Orientation orientation) {
        com.fyber.inneractive.sdk.interfaces.e eVar = ((N) this.a).k;
        if (eVar != null) {
            eVar.setActivityOrientation(z, orientation);
        }
    }

    public final boolean a(String str) {
        com.fyber.inneractive.sdk.interfaces.e eVar = ((N) this.a).k;
        if (eVar == null || eVar.getLayout() == null) {
            return false;
        }
        s sVar = this.a;
        Context contextC = sVar.c(((N) sVar).k.getLayout());
        boolean zStartRichMediaIntent = InneractiveRichMediaVideoPlayerActivityCore.startRichMediaIntent(contextC, str);
        if (!zStartRichMediaIntent) {
            return zStartRichMediaIntent;
        }
        this.a.a(contextC, Float.NaN, Float.NaN);
        return zStartRichMediaIntent;
    }

    public final void a(IAmraidWebViewController.MraidVideoFailedToDisplayError mraidVideoFailedToDisplayError) {
        this.a.d(false);
        s sVar = this.a;
        InneractiveUnitController.EventsListener eventsListener = ((A) sVar).c;
        if (eventsListener != null) {
            ((InneractiveFullscreenAdEventsListener) eventsListener).onAdEnteredErrorState(((A) sVar).a, mraidVideoFailedToDisplayError);
        }
    }
}
