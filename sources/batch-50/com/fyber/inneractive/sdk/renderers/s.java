package com.fyber.inneractive.sdk.renderers;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.ads.AdError;
import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.L;
import com.fyber.inneractive.sdk.config.S;
import com.fyber.inneractive.sdk.config.T;
import com.fyber.inneractive.sdk.config.enums.CreativeType;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveFullScreenAdRewardedListener;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.flow.A;
import com.fyber.inneractive.sdk.flow.G;
import com.fyber.inneractive.sdk.flow.N;
import com.fyber.inneractive.sdk.flow.O;
import com.fyber.inneractive.sdk.flow.Q;
import com.fyber.inneractive.sdk.flow.x;
import com.fyber.inneractive.sdk.network.Z;
import com.fyber.inneractive.sdk.network.w;
import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;
import com.fyber.inneractive.sdk.ui.IFyberAdIdentifier;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.a0;
import com.fyber.inneractive.sdk.util.u0;
import com.fyber.inneractive.sdk.util.w0;
import com.fyber.inneractive.sdk.web.I;
import com.fyber.inneractive.sdk.web.j0;
import com.iab.omid.library.fyber.adsession.AdSession;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class s extends N {
    public w0 E;
    public com.fyber.inneractive.sdk.external.g I;
    public a0 J;
    public r w;
    public IAmraidWebViewController y;
    public boolean x = false;
    public boolean z = false;
    public boolean A = false;
    public boolean B = false;
    public boolean C = false;
    public boolean D = false;
    public UnitDisplayType F = UnitDisplayType.INTERSTITIAL;
    public boolean G = false;
    public boolean H = false;

    public final boolean L() {
        return false;
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void a(com.fyber.inneractive.sdk.interfaces.e eVar, Activity activity) throws InneractiveUnitController.AdDisplayError {
        T t;
        super.a(eVar, activity);
        x xVar = ((A) this).b;
        L l = (xVar == null || (t = ((x) ((O) xVar)).d) == null) ? null : ((S) t).c;
        if (l == null) {
            IAlog.f("%sNo display config for full screen mraid ad renderer! Cannot render", IAlog.a(this));
            throw new InneractiveUnitController.AdDisplayError("No display config for full screen mraid");
        }
        IAmraidWebViewController iAmraidWebViewController = xVar != null ? ((O) xVar).i : null;
        this.y = iAmraidWebViewController;
        if (iAmraidWebViewController == null || ((com.fyber.inneractive.sdk.web.i) iAmraidWebViewController).b == null) {
            IAlog.f("%sWeb view controller content is not valid. Web view might have crashed", IAlog.a(this));
            throw new InneractiveUnitController.AdDisplayError("Web view could not be loaded");
        }
        ((O) xVar).g();
        this.F = l.b;
        this.z = false;
        this.A = false;
        this.J = new a0(((A) this).a);
        ((N) this).k = eVar;
        IAmraidWebViewController iAmraidWebViewController2 = this.y;
        if (iAmraidWebViewController2 == null) {
            IAlog.f("InneractiveFullscreenMraidAdRenderer.renderAd: Spot ad content is not the right content :( %s", ((A) this).b);
            return;
        }
        iAmraidWebViewController2.a(eVar.getCloseButton(), com.fyber.inneractive.sdk.measurement.tracker.e.CloseButton);
        com.fyber.inneractive.sdk.response.f fVar = (com.fyber.inneractive.sdk.response.f) ((x) ((O) ((A) this).b)).b;
        int i = ((com.fyber.inneractive.sdk.response.e) fVar).e;
        int i2 = ((com.fyber.inneractive.sdk.response.e) fVar).f;
        boolean z = (i == 300 && i2 == 250) || (i == 600 && i2 == 500);
        this.B = z;
        if (z) {
            this.y.setAdDefaultSize(com.fyber.inneractive.sdk.util.o.a(i), com.fyber.inneractive.sdk.util.o.a(i2));
        }
        if (this.w == null) {
            this.w = new r(this);
        }
        this.y.setListener(this.w);
        InneractiveAdSpot inneractiveAdSpot = ((A) this).a;
        if (inneractiveAdSpot != null && inneractiveAdSpot.getAdContent() != null && activity != null) {
            x adContent = ((A) this).a.getAdContent();
            com.fyber.inneractive.sdk.flow.g gVar = new com.fyber.inneractive.sdk.flow.g(activity, false, adContent.a, adContent.c(), adContent.c);
            ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.ia_identifier_overlay);
            IFyberAdIdentifier.Corner corner = IFyberAdIdentifier.Corner.BOTTOM_LEFT;
            IFyberAdIdentifier iFyberAdIdentifier = gVar.d;
            iFyberAdIdentifier.k = corner;
            iFyberAdIdentifier.a(viewGroup);
            viewGroup.setVisibility(0);
            this.y.a(viewGroup, com.fyber.inneractive.sdk.measurement.tracker.e.IdentifierView);
        }
        N();
        IAmraidWebViewController iAmraidWebViewController3 = this.y;
        ViewGroup layout = ((N) this).k.getLayout();
        InneractiveAdRequest inneractiveAdRequest = ((x) ((O) ((A) this).b)).a;
        iAmraidWebViewController3.a(layout, null);
        this.z = true;
        if (this.F == UnitDisplayType.REWARDED) {
            w0 w0Var = new w0(TimeUnit.SECONDS, IAConfigManager.O.u.b.a("rewarded_mraid_delay", 31, 30));
            this.E = w0Var;
            w0Var.e = new q(this);
            u0 u0Var = new u0(w0Var);
            w0Var.c = u0Var;
            w0Var.d = false;
            u0Var.sendEmptyMessage(1932593528);
        }
    }

    public final /* bridge */ /* synthetic */ boolean b(x xVar) {
        return false;
    }

    public final boolean G() {
        return !this.B && ((I) this.y).X;
    }

    public final int I() {
        com.fyber.inneractive.sdk.config.global.r rVar;
        Integer numA;
        x xVar = ((A) this).b;
        if (xVar == null || (rVar = ((x) ((O) xVar)).c) == null || rVar.a(com.fyber.inneractive.sdk.config.global.features.e.class) == null || (numA = ((com.fyber.inneractive.sdk.config.global.features.e) ((x) ((O) ((A) this).b)).c.a(com.fyber.inneractive.sdk.config.global.features.e.class)).a("close_clickable_area_dp")) == null) {
            return -1;
        }
        return numA.intValue();
    }

    public final int J() {
        com.fyber.inneractive.sdk.config.global.r rVar;
        Integer numA;
        x xVar = ((A) this).b;
        if (xVar == null || (rVar = ((x) ((O) xVar)).c) == null || rVar.a(com.fyber.inneractive.sdk.config.global.features.e.class) == null || (numA = ((com.fyber.inneractive.sdk.config.global.features.e) ((x) ((O) ((A) this).b)).c.a(com.fyber.inneractive.sdk.config.global.features.e.class)).a("close_visible_size_dp")) == null) {
            return -1;
        }
        return numA.intValue();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0095 */
    public final long K() {
        int iB;
        com.fyber.inneractive.sdk.response.e eVar;
        int iMin = 5;
        if (this.F == UnitDisplayType.REWARDED) {
            iB = IAConfigManager.O.u.b.a("rewarded_mraid_delay", 31, 30);
            IAlog.a("%sGetting rewarded total delay of %d seconds", IAlog.a(this), Integer.valueOf(iB));
        } else {
            com.fyber.inneractive.sdk.config.s sVar = IAConfigManager.O.u;
            if (sVar == null) {
                iB = 5;
            } else {
                com.fyber.inneractive.sdk.config.o oVar = sVar.b;
                int iB2 = oVar.b("mraid_x_delay_v2", 5, 0);
                com.fyber.inneractive.sdk.config.l lVarA = oVar.a("int_configuration");
                if (lVarA != null && lVarA.a.containsKey("close_d")) {
                    try {
                        if (lVarA.a.containsKey("close_d")) {
                            iB = Integer.parseInt((String) lVarA.a.get("close_d"));
                        } else {
                            iB = 5;
                        }
                    } catch (Throwable unused) {
                    }
                    if (iB < 0 || iB > 30) {
                        iB = 5;
                    }
                    ((N) this).t = true;
                } else if (this.F == UnitDisplayType.INTERSTITIAL) {
                    CreativeType creativeType = CreativeType.PLAYABLE;
                    x xVar = ((A) this).b;
                    if (creativeType.equals((xVar == null || (eVar = ((x) ((O) xVar)).b) == null) ? null : ((com.fyber.inneractive.sdk.response.e) ((com.fyber.inneractive.sdk.response.f) eVar)).M)) {
                        iB = oVar.b("d_ad_int_pl", iB2, 5);
                    } else {
                        iB = iB2;
                    }
                } else {
                    iB = iB2;
                }
            }
        }
        if (InneractiveAdManager.isCurrentUserAChild()) {
            if (A()) {
                Integer numA = ((com.fyber.inneractive.sdk.config.global.features.c) ((x) ((O) ((A) this).b)).c.a(com.fyber.inneractive.sdk.config.global.features.c.class)).a("skip_time_sec");
                int iIntValue = numA != null ? numA.intValue() : 5;
                if (iIntValue >= 0 && iIntValue <= 8) {
                    iMin = iIntValue;
                }
            } else {
                iMin = Math.min(iB, 5);
            }
            iB = Math.min(iMin, iB);
        }
        return iB * AdError.NETWORK_ERROR_CODE;
    }

    public final void N() {
        IAmraidWebViewController iAmraidWebViewController;
        if (((A) this).b == null || (iAmraidWebViewController = this.y) == null) {
            IAlog.a("updateWebViewLayoutParams called, but web view is invalid", new Object[0]);
            return;
        }
        com.fyber.inneractive.sdk.web.m mVar = ((com.fyber.inneractive.sdk.web.i) iAmraidWebViewController).b;
        if (mVar != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            mVar.setLayoutParams(layoutParams);
        }
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void b(boolean z) {
        if (!G()) {
            if (z) {
                ((N) this).u.a(null);
            } else {
                com.fyber.inneractive.sdk.util.a aVar = ((N) this).u;
                aVar.d = 0L;
                aVar.e = 0L;
                aVar.f = 0L;
                aVar.b = false;
            }
        }
        com.fyber.inneractive.sdk.interfaces.e eVar = ((N) this).k;
        if (eVar != null) {
            eVar.destroy();
        }
    }

    public final void d(View view) {
        IAmraidWebViewController iAmraidWebViewController = this.y;
        if (iAmraidWebViewController != null) {
            iAmraidWebViewController.a(view, com.fyber.inneractive.sdk.measurement.tracker.e.ProgressOverlay);
        }
    }

    public final void destroy() {
        InneractiveUnitController.EventsListener eventsListener;
        if (this.z && !this.A && (eventsListener = ((A) this).c) != null) {
            this.A = true;
            ((InneractiveFullscreenAdEventsListener) eventsListener).onAdDismissed(((A) this).a);
        }
        this.w = null;
        w0 w0Var = this.E;
        if (w0Var != null) {
            w0Var.e = null;
            this.E = null;
        }
        super.destroy();
    }

    public final void e(View view) {
        com.fyber.inneractive.sdk.measurement.tracker.f fVar;
        IAmraidWebViewController iAmraidWebViewController = this.y;
        if (iAmraidWebViewController == null || (fVar = ((j0) iAmraidWebViewController).I) == null) {
            return;
        }
        try {
            AdSession adSession = fVar.a;
            if (adSession == null || view == null) {
                return;
            }
            adSession.removeFriendlyObstruction(view);
        } catch (Throwable th) {
            fVar.a(th);
        }
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void k() {
        com.fyber.inneractive.sdk.config.global.r rVar;
        InneractiveUnitController.EventsListener eventsListener;
        if (this.F == UnitDisplayType.REWARDED && this.G) {
            M();
        }
        if (!this.A && (eventsListener = ((A) this).c) != null) {
            this.A = true;
            ((InneractiveFullscreenAdEventsListener) eventsListener).onAdDismissed(((A) this).a);
        }
        a0 a0Var = this.J;
        if (a0Var != null && a0Var.b != 0) {
            long jCurrentTimeMillis = (System.currentTimeMillis() - a0Var.b) - a0Var.d;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            long seconds = timeUnit.toSeconds(jCurrentTimeMillis);
            long millis = timeUnit.toMillis(jCurrentTimeMillis - TimeUnit.SECONDS.toMillis(seconds));
            Locale locale = Locale.US;
            String str = seconds + "." + millis;
            a0Var.b = 0L;
            a0Var.c = 0L;
            a0Var.d = 0L;
            InneractiveAdSpot inneractiveAdSpot = a0Var.a;
            x adContent = inneractiveAdSpot != null ? inneractiveAdSpot.getAdContent() : null;
            com.fyber.inneractive.sdk.network.u uVar = com.fyber.inneractive.sdk.network.u.INTERSTITIAL_VIEW_TIME;
            InneractiveAdRequest inneractiveAdRequest = adContent != null ? adContent.a : null;
            com.fyber.inneractive.sdk.response.e eVarC = adContent != null ? adContent.c() : null;
            JSONArray jSONArrayB = (adContent == null || (rVar = adContent.c) == null) ? null : rVar.b();
            w wVar = new w(eVarC);
            wVar.c = uVar;
            wVar.a = inneractiveAdRequest;
            wVar.d = jSONArrayB;
            wVar.a(new Object[]{"time", str});
            wVar.a(null);
        }
        InneractiveAdSpot inneractiveAdSpot2 = ((A) this).a;
        if (inneractiveAdSpot2 == null || !(inneractiveAdSpot2 instanceof G)) {
            return;
        }
        ((G) inneractiveAdSpot2).a();
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final boolean t() {
        boolean z;
        if (((N) this).k == null) {
            z = true;
        } else if (this.F == UnitDisplayType.REWARDED) {
            if (this.G) {
                M();
            }
            z = this.G;
        } else {
            z = ((N) this).p;
        }
        if (!z) {
            return true;
        }
        com.fyber.inneractive.sdk.interfaces.e eVar = ((N) this).k;
        if (eVar == null) {
            return false;
        }
        eVar.dismissAd(true);
        return true;
    }

    public final Context w() {
        IAmraidWebViewController iAmraidWebViewController = this.y;
        return c(iAmraidWebViewController != null ? ((com.fyber.inneractive.sdk.web.i) iAmraidWebViewController).b : null);
    }

    public final void M() {
        IAlog.a("%sprovide reward called", IAlog.a(this));
        if (this.H) {
            IAlog.a("%sreward was already provided", IAlog.a(this));
            return;
        }
        IAlog.a("%sreward sent", IAlog.a(this));
        if (this.I != null) {
            A.a(com.fyber.inneractive.sdk.cache.session.enums.a.COMPLETION, com.fyber.inneractive.sdk.cache.session.enums.c.REWARDED_DISPLAY);
            com.fyber.inneractive.sdk.external.g gVar = this.I;
            G g = (G) com.fyber.inneractive.sdk.util.t.a(((Q) gVar.a).mAdSpot);
            InneractiveFullScreenAdRewardedListener inneractiveFullScreenAdRewardedListener = gVar.a.b;
            if (inneractiveFullScreenAdRewardedListener != null && g != null) {
                inneractiveFullScreenAdRewardedListener.onAdRewarded(g);
            }
        }
        IAmraidWebViewController iAmraidWebViewController = this.y;
        if (iAmraidWebViewController == null || !((j0) iAmraidWebViewController).D) {
            F();
        }
        this.H = true;
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void m() {
        w0 w0Var;
        super.m();
        if (this.F == UnitDisplayType.REWARDED && (w0Var = this.E) != null) {
            w0Var.d = false;
            w0Var.a(SystemClock.uptimeMillis());
        }
        a0 a0Var = this.J;
        if (a0Var != null) {
            if (a0Var.b == 0) {
                a0Var.b = System.currentTimeMillis();
            }
            if (a0Var.c > 0) {
                a0Var.d += System.currentTimeMillis() - a0Var.c;
                a0Var.c = 0L;
            }
        }
        com.fyber.inneractive.sdk.util.a aVar = ((N) this).u;
        if (aVar.b && aVar.e > 0) {
            aVar.f += System.currentTimeMillis() - aVar.e;
            aVar.e = 0L;
        }
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void r() {
        w0 w0Var;
        super.r();
        if (this.F == UnitDisplayType.REWARDED && (w0Var = this.E) != null) {
            w0Var.d = true;
            u0 u0Var = w0Var.c;
            if (u0Var != null) {
                u0Var.removeMessages(1932593528);
            }
        }
        a0 a0Var = this.J;
        if (a0Var != null) {
            a0Var.c = System.currentTimeMillis();
        }
        com.fyber.inneractive.sdk.util.a aVar = ((N) this).u;
        if (aVar.b) {
            aVar.e = System.currentTimeMillis();
        }
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void a() {
        N();
    }

    public final long a(long j) {
        if (this.F == UnitDisplayType.REWARDED) {
            return 0L;
        }
        if (((N) this).t) {
            return j;
        }
        long j2 = 13;
        try {
            j2 = Long.parseLong(IAConfigManager.O.u.b.a("mraid_x_fallback_delay", Long.toString(13L)));
        } catch (Throwable unused) {
        }
        return j2 * 1000;
    }

    public static void a(s sVar) {
        String str;
        if (((A) sVar).b == null) {
            return;
        }
        IAmraidWebViewController iAmraidWebViewController = sVar.y;
        if (iAmraidWebViewController != null) {
            iAmraidWebViewController.l();
        }
        com.fyber.inneractive.sdk.response.e eVar = ((x) ((O) ((A) sVar).b)).b;
        if (eVar != null && (str = eVar.k) != null && str.trim().length() > 0) {
            IAlog.e("%sfiring impression!", IAlog.a(sVar));
            IAlog.d("AD_IMPRESSION", new Object[0]);
            Z.b(str);
        }
        com.fyber.inneractive.sdk.web.m mVar = ((com.fyber.inneractive.sdk.web.i) sVar.y).b;
        if (mVar != null) {
            mVar.a("var forceReflow = function(elem){ elem = elem || document.documentElement; elem.style.zIndex = 2147483646; var width = elem.style.width, px = elem.offsetWidth+1; elem.style.width = px+'px'; setTimeout(function(){ elem.style.zIndex = 2147483646; elem.style.width = width; elem = null; }, 0); }; forceReflow(document.documentElement);");
        }
        A.a(com.fyber.inneractive.sdk.cache.session.enums.a.IMPRESSION, sVar.F == UnitDisplayType.REWARDED ? com.fyber.inneractive.sdk.cache.session.enums.c.REWARDED_DISPLAY : com.fyber.inneractive.sdk.cache.session.enums.c.INTERSTITIAL_DISPLAY);
        sVar.C();
        sVar.H();
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void a(com.fyber.inneractive.sdk.external.g gVar) {
        this.I = gVar;
    }
}
