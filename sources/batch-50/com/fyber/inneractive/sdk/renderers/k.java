package com.fyber.inneractive.sdk.renderers;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.AdError;
import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.config.L;
import com.fyber.inneractive.sdk.config.S;
import com.fyber.inneractive.sdk.config.T;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdViewUnitController;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenUnitController;
import com.fyber.inneractive.sdk.flow.A;
import com.fyber.inneractive.sdk.flow.O;
import com.fyber.inneractive.sdk.flow.x;
import com.fyber.inneractive.sdk.mraid.F;
import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;
import com.fyber.inneractive.sdk.ui.IFyberAdIdentifier;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h0;
import com.fyber.inneractive.sdk.util.y;
import com.fyber.inneractive.sdk.util.z;
import com.fyber.inneractive.sdk.web.I;
import com.fyber.inneractive.sdk.web.j0;
import com.iab.omid.library.fyber.adsession.AdSession;
import com.safedk.android.internal.partials.DTExchangeNetworkBridge;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class k extends A implements com.fyber.inneractive.sdk.interfaces.d, z {
    public InneractiveAdViewUnitController l;
    public IAmraidWebViewController m;
    public g n;
    public ViewGroup p;
    public i q;
    public h s;
    public d y;
    public long k = 0L;
    public boolean o = false;
    public long r = 0L;
    public int t = 0;
    public long u = 0L;
    public boolean v = false;
    public boolean w = true;
    public boolean x = false;

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final boolean a(x xVar) {
        return xVar instanceof O;
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final int d() {
        return ((I) this.m).d0;
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final void l() {
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final void q() {
    }

    public final void G() {
        if (this.s != null) {
            IAlog.a("%scancelling refreen runnable", IAlog.a(this));
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(this.s);
            this.s = null;
        }
    }

    public final void H() {
        d dVar = this.y;
        if (dVar != null) {
            dVar.g = false;
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(dVar.j);
        }
        if (this.m != null) {
            G();
            x xVar = ((A) this).b;
            if (xVar != null) {
                ((O) xVar).a();
            }
            this.m = null;
            ((A) this).b = null;
            ViewGroup viewGroup = this.p;
            if (viewGroup != null) {
                viewGroup.removeView(this.q);
            }
            i iVar = this.q;
            if (iVar != null) {
                iVar.removeAllViews();
                this.q = null;
            }
        }
        this.v = false;
    }

    public final int I() {
        L l;
        int iIntValue;
        int i = this.t;
        if (i == -1) {
            IAlog.a("%sreturning disable value for banner refresh", IAlog.a(this));
            return 0;
        }
        if (i <= 0) {
            T t = ((A) this).a.getAdContent().d;
            if (t != null && (l = ((S) t).c) != null) {
                Integer num = l.a;
                IAlog.a("%sreturning refreshConfig = %d", IAlog.a(this), num);
                if (num != null) {
                    iIntValue = num.intValue();
                }
            }
            IAlog.a("%sgetRefreshInterval: returning 0. Refresh is disabled", IAlog.a(this));
            return 0;
        }
        IAlog.a("%sreturning overriden refresh interval = %d", IAlog.a(this), Integer.valueOf(this.t));
        iIntValue = this.t;
        return iIntValue * AdError.NETWORK_ERROR_CODE;
    }

    public final void J() {
        InneractiveAdViewUnitController inneractiveAdViewUnitController;
        IAmraidWebViewController iAmraidWebViewController = this.m;
        if (iAmraidWebViewController == null || ((com.fyber.inneractive.sdk.web.i) iAmraidWebViewController).b == null) {
            return;
        }
        IAlog.a("%srefreshing ad", IAlog.a(this));
        if ((!this.m.p() || ((I) this.m).N == F.RESIZED) && (inneractiveAdViewUnitController = this.l) != null) {
            this.r = 0L;
            inneractiveAdViewUnitController.refreshAd();
        }
    }

    public final void K() {
        com.fyber.inneractive.sdk.web.m mVar;
        IAmraidWebViewController iAmraidWebViewController = this.m;
        if (iAmraidWebViewController == null || (mVar = ((com.fyber.inneractive.sdk.web.i) iAmraidWebViewController).b) == null || !mVar.getIsVisible() || this.r == 0 || this.m.p() || ((I) this.m).N == F.RESIZED) {
            return;
        }
        if (!this.w) {
            if (this.k < System.currentTimeMillis() - this.r) {
                this.u = 1L;
            } else {
                this.u = this.k - (System.currentTimeMillis() - this.r);
            }
        }
        IAlog.a("%sresuming refresh runnable mRefreshTimeStamp %d", IAlog.a(this), Long.valueOf(this.u));
        a(false, this.u);
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final void a(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        i iVar;
        L l;
        UnitDisplayType unitDisplayType;
        InneractiveAdSpot inneractiveAdSpot = ((A) this).a;
        if (inneractiveAdSpot == null) {
            IAlog.f("%sYou must set the spot to render before calling renderAd", IAlog.a(this));
            return;
        }
        this.o = false;
        ((A) this).e = false;
        if (viewGroup != null) {
            this.p = viewGroup;
            this.l = (InneractiveAdViewUnitController) inneractiveAdSpot.getSelectedUnitController();
        } else if (!this.x) {
            H();
            if (!(((A) this).a.getAdContent() instanceof O)) {
                IAlog.f("InneractiveAdViewMraidAdRenderer.renderAd: Spot ad content is not the right content :( %s", ((A) this).a.getAdContent());
                return;
            }
            ((A) this).b = (O) ((A) this).a.getAdContent();
        }
        x xVar = ((A) this).b;
        IAmraidWebViewController iAmraidWebViewController = xVar != null ? ((O) xVar).i : null;
        this.m = iAmraidWebViewController;
        if (iAmraidWebViewController != null) {
            if (this.n == null) {
                this.n = new g(this);
            }
            iAmraidWebViewController.setListener(this.n);
            O o = (O) ((A) this).b;
            InneractiveAdRequest inneractiveAdRequest = ((x) o).a;
            T t = ((x) o).d;
            if (t == null || (l = ((S) t).c) == null || (unitDisplayType = l.b) == null || !unitDisplayType.isFullscreenUnit()) {
                this.q = new i(this.p.getContext(), 0.0f);
                O o2 = (O) ((A) this).b;
                com.fyber.inneractive.sdk.response.f fVar = (com.fyber.inneractive.sdk.response.f) ((x) o2).b;
                h0 h0VarA = a(((com.fyber.inneractive.sdk.response.e) fVar).e, ((com.fyber.inneractive.sdk.response.e) fVar).f, ((x) o2).d);
                this.m.setAdDefaultSize(h0VarA.a, h0VarA.b);
                IAmraidWebViewController iAmraidWebViewController2 = this.m;
                com.fyber.inneractive.sdk.web.m mVar = ((com.fyber.inneractive.sdk.web.i) iAmraidWebViewController2).b;
                if (mVar != null || com.fyber.inneractive.sdk.util.o.a == null) {
                    ViewParent parent = mVar != null ? mVar.getParent() : null;
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(mVar);
                    }
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(h0VarA.a, h0VarA.b);
                    layoutParams.addRule(new int[]{13}[0]);
                    this.m.a(this.q, layoutParams);
                    this.p.addView(this.q);
                    i iVar2 = this.q;
                    ViewGroup.LayoutParams layoutParams2 = iVar2.getLayoutParams();
                    layoutParams2.width = -2;
                    layoutParams2.height = -2;
                    iVar2.setLayoutParams(layoutParams2);
                    InneractiveAdSpot inneractiveAdSpot2 = ((A) this).a;
                    if (inneractiveAdSpot2 != null && inneractiveAdSpot2.getAdContent() != null && (viewGroup2 = this.p) != null) {
                        Context context = viewGroup2.getContext();
                        com.fyber.inneractive.sdk.flow.g gVar = new com.fyber.inneractive.sdk.flow.g(context, false, ((A) this).a.getAdContent().a, ((A) this).a.getAdContent().c(), ((A) this).a.getAdContent().c);
                        ViewGroup viewGroup4 = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.ia_layout_fyber_ad_identifier_relative, this.p, false);
                        IFyberAdIdentifier.Corner corner = IFyberAdIdentifier.Corner.BOTTOM_LEFT;
                        IFyberAdIdentifier iFyberAdIdentifier = gVar.d;
                        iFyberAdIdentifier.k = corner;
                        iFyberAdIdentifier.a(viewGroup4);
                        viewGroup4.setVisibility(0);
                        IAmraidWebViewController iAmraidWebViewController3 = this.m;
                        if (iAmraidWebViewController3 == null) {
                            viewGroup3 = null;
                        } else {
                            viewGroup3 = ((com.fyber.inneractive.sdk.web.i) iAmraidWebViewController3).b;
                            if (viewGroup3 != null && viewGroup3.getParent() != null) {
                                viewGroup3 = (ViewGroup) viewGroup3.getParent();
                            }
                        }
                        if (viewGroup3 != null && x() != null) {
                            ViewGroup.LayoutParams layoutParams3 = x().getLayoutParams();
                            IAmraidWebViewController iAmraidWebViewController4 = this.m;
                            viewGroup3.addView(viewGroup4, layoutParams3);
                            iAmraidWebViewController4.a(viewGroup4, com.fyber.inneractive.sdk.measurement.tracker.e.IdentifierView);
                        }
                    }
                } else if (this.x) {
                    FrameLayout frameLayout = new FrameLayout(this.p.getContext());
                    frameLayout.setBackgroundResource(R.color.ia_blank_background);
                    this.p.removeAllViews();
                    this.p.addView(frameLayout, new FrameLayout.LayoutParams(h0VarA.a, h0VarA.b, 17));
                } else {
                    this.x = true;
                    ((com.fyber.inneractive.sdk.web.i) iAmraidWebViewController2).b = iAmraidWebViewController2.a(((x) ((O) ((A) this).b)).c);
                    try {
                        iAmraidWebViewController2.h();
                        DTExchangeNetworkBridge.webviewLoadDataWithBaseURL(((com.fyber.inneractive.sdk.web.i) iAmraidWebViewController2).b, ((com.fyber.inneractive.sdk.web.i) iAmraidWebViewController2).p, ((com.fyber.inneractive.sdk.web.i) iAmraidWebViewController2).q, "text/html", "utf-8", null);
                    } catch (Throwable unused) {
                        FrameLayout frameLayout2 = new FrameLayout(this.p.getContext());
                        frameLayout2.setBackgroundResource(R.color.ia_blank_background);
                        this.p.removeAllViews();
                        this.p.addView(frameLayout2, new FrameLayout.LayoutParams(h0VarA.a, h0VarA.b, 17));
                    }
                }
            } else {
                i iVar3 = new i(this.p.getContext(), 1.5f);
                this.q = iVar3;
                this.m.a(iVar3, new ViewGroup.LayoutParams(-1, -1));
                this.p.addView(this.q, new ViewGroup.LayoutParams(-2, -2));
            }
            x xVar2 = ((A) this).b;
            com.fyber.inneractive.sdk.response.f fVar2 = xVar2 != null ? (com.fyber.inneractive.sdk.response.f) ((x) ((O) xVar2)).b : null;
            if (fVar2 != null && (iVar = this.q) != null) {
                d dVar = new d(fVar2, iVar, new f(this));
                this.y = dVar;
                dVar.h = false;
                dVar.d = 1;
                dVar.e = 0.0f;
                int i = ((com.fyber.inneractive.sdk.response.e) fVar2).v;
                if (i >= 1) {
                    dVar.d = Math.min(i, 100);
                }
                float f = ((com.fyber.inneractive.sdk.response.e) fVar2).w;
                if (f >= -1.0f) {
                    dVar.e = f;
                }
                if (dVar.e >= 0.0f) {
                    IAlog.a("IAVisibilityTracker: startTrackingVisibility", new Object[0]);
                    dVar.c = 0.0f;
                    dVar.f = System.currentTimeMillis();
                    dVar.g = true;
                    dVar.a();
                }
            }
        } else {
            IAlog.f("InneractiveAdViewMraidAdRenderer.renderAd: Spot ad content is not the right content :( %s", xVar);
        }
        com.fyber.inneractive.sdk.util.A a = y.a;
        if (a.a.contains(this)) {
            return;
        }
        a.a.add(this);
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final boolean b(View view) {
        return view.equals(this.p);
    }

    public final void c(boolean z) {
        if (this.s != null) {
            this.w = z;
            G();
            this.u = this.k - (System.currentTimeMillis() - this.r);
            IAlog.a("%sPause refresh time : time remaning:%d ,refreshInterval: %d", IAlog.a(this), Long.valueOf(this.u), Long.valueOf(this.k));
        }
    }

    public final boolean canRefreshAd() {
        IAmraidWebViewController iAmraidWebViewController = this.m;
        if (iAmraidWebViewController != null) {
            return (iAmraidWebViewController.p() || ((I) this.m).N == F.RESIZED) ? false : true;
        }
        return true;
    }

    public final void e(View view) {
        com.fyber.inneractive.sdk.measurement.tracker.f fVar;
        IAmraidWebViewController iAmraidWebViewController = this.m;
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

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final int n() {
        return ((I) this.m).e0;
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final void s() {
        d dVar = this.y;
        if (dVar != null) {
            dVar.g = false;
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(dVar.j);
        }
        i iVar = this.q;
        if (iVar != null) {
            iVar.removeAllViews();
            this.q = null;
        }
        ViewGroup viewGroup = this.p;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            this.p = null;
        }
    }

    public final View x() {
        IAmraidWebViewController iAmraidWebViewController = this.m;
        if (iAmraidWebViewController != null) {
            return ((com.fyber.inneractive.sdk.web.i) iAmraidWebViewController).b;
        }
        return null;
    }

    public final int y() {
        IAmraidWebViewController iAmraidWebViewController = this.m;
        if (iAmraidWebViewController != null) {
            return (((com.fyber.inneractive.sdk.web.i) iAmraidWebViewController).b == null || !iAmraidWebViewController.p()) ? com.fyber.inneractive.sdk.util.o.b(((I) this.m).e0) : com.fyber.inneractive.sdk.util.o.b(((com.fyber.inneractive.sdk.web.i) this.m).b.getHeight());
        }
        return -1;
    }

    public final int z() {
        IAmraidWebViewController iAmraidWebViewController = this.m;
        if (iAmraidWebViewController != null) {
            return (((com.fyber.inneractive.sdk.web.i) iAmraidWebViewController).b == null || !iAmraidWebViewController.p()) ? com.fyber.inneractive.sdk.util.o.b(((I) this.m).d0) : com.fyber.inneractive.sdk.util.o.b(((com.fyber.inneractive.sdk.web.i) this.m).b.getWidth());
        }
        return -1;
    }

    public final void d(View view) {
        IAmraidWebViewController iAmraidWebViewController = this.m;
        if (iAmraidWebViewController != null) {
            iAmraidWebViewController.a(view, com.fyber.inneractive.sdk.measurement.tracker.e.ProgressOverlay);
        }
    }

    public final void destroy() {
        G();
        H();
        this.n = null;
        y.a.a.remove(this);
        h hVar = this.s;
        if (hVar != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(hVar);
        }
        super.destroy();
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final void p() {
        com.fyber.inneractive.sdk.web.m mVar;
        IAlog.a("%sgot onAdRefreshFailed", IAlog.a(this));
        IAmraidWebViewController iAmraidWebViewController = this.m;
        if (iAmraidWebViewController != null && (mVar = ((com.fyber.inneractive.sdk.web.i) iAmraidWebViewController).b) != null) {
            if (mVar.getIsVisible() && !y.a.b && !this.m.p() && ((I) this.m).N != F.RESIZED) {
                IAlog.a("%sview is visible and screen is unlocked: refreshing ad and webView is not expanded", IAlog.a(this));
                long jI = I();
                this.k = jI;
                if (jI != 0) {
                    a(false, 10000L);
                    return;
                }
                return;
            }
            IAlog.a("%sview is not visible or screen is locked or webView is Expanded or web is Resised. Waiting for visibility change", IAlog.a(this));
            this.u = 1L;
        }
    }

    public final void a(boolean z, long j) {
        IAmraidWebViewController iAmraidWebViewController;
        com.fyber.inneractive.sdk.web.m mVar;
        if (!TextUtils.isEmpty(((A) this).a.getMediationNameString()) || j == 0 || (((A) this).a.getSelectedUnitController() instanceof InneractiveFullscreenUnitController) || this.t == -1 || (iAmraidWebViewController = this.m) == null || (mVar = ((com.fyber.inneractive.sdk.web.i) iAmraidWebViewController).b) == null) {
            return;
        }
        if (!mVar.getIsVisible()) {
            IAlog.a("%sstartRefreshTimer called but ad is not visible", IAlog.a(this));
            return;
        }
        this.r = System.currentTimeMillis();
        this.k = z ? this.k : j;
        IAlog.a("%sstartRefreshTimer in %d msec, mRefreshInterval = %d", IAlog.a(this), Long.valueOf(j), Long.valueOf(this.k));
        if (j > 1) {
            h hVar = this.s;
            if (hVar != null) {
                com.fyber.inneractive.sdk.util.r.b.removeCallbacks(hVar);
            }
            G();
            h hVar2 = new h(this);
            this.s = hVar2;
            com.fyber.inneractive.sdk.util.r.b.postDelayed(hVar2, j);
            return;
        }
        J();
    }

    public static h0 a(int i, int i2, T t) {
        int iA;
        int iA2;
        L l;
        IAlog.a("View layout params: response width and height: %d, %d", Integer.valueOf(i), Integer.valueOf(i2));
        if (i > 0 && i2 > 0) {
            iA = com.fyber.inneractive.sdk.util.o.a(i);
            iA2 = com.fyber.inneractive.sdk.util.o.a(i2);
        } else {
            UnitDisplayType unitDisplayType = UnitDisplayType.BANNER;
            if (t != null && (l = ((S) t).c) != null) {
                unitDisplayType = l.b;
            }
            if (unitDisplayType.equals(UnitDisplayType.MRECT)) {
                iA = com.fyber.inneractive.sdk.util.o.a(j.RECTANGLE_WIDTH.value);
                iA2 = com.fyber.inneractive.sdk.util.o.a(j.RECTANGLE_HEIGHT.value);
            } else if (com.fyber.inneractive.sdk.util.k.n()) {
                iA = com.fyber.inneractive.sdk.util.o.a(j.BANNER_TABLET_WIDTH.value);
                iA2 = com.fyber.inneractive.sdk.util.o.a(j.BANNER_TABLET_HEIGHT.value);
            } else {
                iA = com.fyber.inneractive.sdk.util.o.a(j.BANNER_WIDTH.value);
                iA2 = com.fyber.inneractive.sdk.util.o.a(j.BANNER_HEIGHT.value);
            }
        }
        IAlog.e("View layout params: final scaled width and height: %d, %d", Integer.valueOf(iA), Integer.valueOf(iA2));
        return new h0(iA, iA2);
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final void a(int i) {
        this.t = i;
    }
}
