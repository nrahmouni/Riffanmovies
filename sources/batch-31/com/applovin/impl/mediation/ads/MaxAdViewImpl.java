package com.applovin.impl.mediation.ads;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.applovin.impl.a7;
import com.applovin.impl.f6;
import com.applovin.impl.g3;
import com.applovin.impl.k0;
import com.applovin.impl.l2;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.q2;
import com.applovin.impl.r5;
import com.applovin.impl.r7;
import com.applovin.impl.s2;
import com.applovin.impl.s7;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.t7;
import com.applovin.impl.y1;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxAdViewConfiguration;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class MaxAdViewImpl extends com.applovin.impl.mediation.ads.a implements com.applovin.impl.sdk.f.a, t7.a, com.applovin.impl.i.b {
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private final Context a;
    private final MaxAdView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final View f106d;
    private long e;
    private s2 f;
    private String g;
    private String h;
    private final MaxAdViewConfiguration i;
    private final b j;
    private final d k;
    private final com.applovin.impl.sdk.f l;
    private final s7 m;
    private final t7 n;
    private final Object o;
    private final Object p;
    private s2 q;
    private MaxAd r;
    private boolean s;
    private boolean t;
    private boolean u;
    private final AtomicBoolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private boolean z;

    public class b extends c {
        private b() {
            super();
        }

        public void onAdLoadFailed(String str, MaxError maxError) {
            com.applovin.impl.sdk.o oVar = ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).logger;
            if (com.applovin.impl.sdk.o.a()) {
                MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                ((com.applovin.impl.mediation.ads.a) maxAdViewImpl).logger.a(((com.applovin.impl.mediation.ads.a) maxAdViewImpl).tag, "MaxAdListener.onAdLoadFailed(adUnitId=" + str + ", error=" + maxError + "), listener=" + ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).adListener);
            }
            l2.a(((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).adListener, str, maxError, true);
            MaxAdViewImpl.this.a(maxError);
        }

        public void onAdLoaded(MaxAd maxAd) {
            if (MaxAdViewImpl.this.a()) {
                com.applovin.impl.sdk.o oVar = ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).logger;
                if (com.applovin.impl.sdk.o.a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    ((com.applovin.impl.mediation.ads.a) maxAdViewImpl).logger.a(((com.applovin.impl.mediation.ads.a) maxAdViewImpl).tag, "Precache ad with ad unit ID '" + ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).adUnitId + "' loaded after MaxAdView was destroyed. Destroying the ad.");
                }
                ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).sdk.X().destroyAd(maxAd);
                return;
            }
            s2 s2Var = (s2) maxAd;
            s2Var.g(MaxAdViewImpl.this.g);
            s2Var.f(MaxAdViewImpl.this.h);
            if (s2Var.y() == null) {
                ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).sdk.X().destroyAd(s2Var);
                onAdLoadFailed(s2Var.getAdUnitId(), new MaxErrorImpl(-5001, "Ad view not fully loaded"));
                return;
            }
            if (s2Var.p0()) {
                long jK0 = s2Var.k0();
                ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).sdk.O();
                if (com.applovin.impl.sdk.o.a()) {
                    ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).sdk.O().a(((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).tag, "Scheduling banner ad refresh " + jK0 + " milliseconds from now for '" + ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).adUnitId + "'...");
                }
                MaxAdViewImpl.this.l.a(jK0);
                if (MaxAdViewImpl.this.l.g() || MaxAdViewImpl.this.u) {
                    com.applovin.impl.sdk.o oVar2 = ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).logger;
                    if (com.applovin.impl.sdk.o.a()) {
                        MaxAdViewImpl maxAdViewImpl2 = MaxAdViewImpl.this;
                        ((com.applovin.impl.mediation.ads.a) maxAdViewImpl2).logger.a(((com.applovin.impl.mediation.ads.a) maxAdViewImpl2).tag, "Pausing ad refresh for publisher");
                    }
                    MaxAdViewImpl.this.l.j();
                }
            }
            com.applovin.impl.sdk.o oVar3 = ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).logger;
            if (com.applovin.impl.sdk.o.a()) {
                MaxAdViewImpl maxAdViewImpl3 = MaxAdViewImpl.this;
                ((com.applovin.impl.mediation.ads.a) maxAdViewImpl3).logger.a(((com.applovin.impl.mediation.ads.a) maxAdViewImpl3).tag, "MaxAdListener.onAdLoaded(ad=" + maxAd + "), listener=" + ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).adListener);
            }
            l2.f(((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).adListener, maxAd, true);
            MaxAdViewImpl.this.d(s2Var);
        }
    }

    public abstract class c implements MaxAdListener, MaxAdViewAdListener, MaxAdRevenueListener, com.applovin.impl.mediation.ads.a.a {
        private c() {
        }

        public void onAdClicked(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.q)) {
                com.applovin.impl.sdk.o oVar = ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).logger;
                if (com.applovin.impl.sdk.o.a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    ((com.applovin.impl.mediation.ads.a) maxAdViewImpl).logger.a(((com.applovin.impl.mediation.ads.a) maxAdViewImpl).tag, "MaxAdListener.onAdClicked(ad=" + maxAd + "), listener=" + ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).adListener);
                }
                l2.a(((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).adListener, maxAd, true);
            }
        }

        public void onAdCollapsed(MaxAd maxAd) {
            if (maxAd.equals(((Boolean) ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).sdk.a(g3.y7)).booleanValue() ? MaxAdViewImpl.this.r : MaxAdViewImpl.this.q)) {
                MaxAdViewImpl.this.r = null;
                if ((MaxAdViewImpl.this.q.q0() || MaxAdViewImpl.this.B) && MaxAdViewImpl.this.s) {
                    MaxAdViewImpl.this.s = false;
                    MaxAdViewImpl.this.startAutoRefresh();
                }
                com.applovin.impl.sdk.o oVar = ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).logger;
                if (com.applovin.impl.sdk.o.a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    ((com.applovin.impl.mediation.ads.a) maxAdViewImpl).logger.a(((com.applovin.impl.mediation.ads.a) maxAdViewImpl).tag, "MaxAdViewAdListener.onAdCollapsed(ad=" + maxAd + "), listener=" + ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).adListener);
                }
                l2.b(((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).adListener, maxAd, true);
            }
        }

        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            if (maxAd.equals(MaxAdViewImpl.this.q)) {
                com.applovin.impl.sdk.o oVar = ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).logger;
                if (com.applovin.impl.sdk.o.a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    ((com.applovin.impl.mediation.ads.a) maxAdViewImpl).logger.a(((com.applovin.impl.mediation.ads.a) maxAdViewImpl).tag, "MaxAdListener.onAdDisplayFailed(ad=" + maxAd + ", error=" + maxError + "), listener=" + ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).adListener);
                }
                l2.a(((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).adListener, maxAd, maxError, true);
            }
        }

        public void onAdDisplayed(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.q)) {
                com.applovin.impl.sdk.o oVar = ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).logger;
                if (com.applovin.impl.sdk.o.a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    ((com.applovin.impl.mediation.ads.a) maxAdViewImpl).logger.a(((com.applovin.impl.mediation.ads.a) maxAdViewImpl).tag, "MaxAdListener.onAdDisplayed(ad=" + maxAd + "), listener=" + ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).adListener);
                }
                l2.c(((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).adListener, maxAd, true);
            }
        }

        public void onAdExpanded(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.q)) {
                if (((Boolean) ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).sdk.a(g3.y7)).booleanValue()) {
                    MaxAdViewImpl.this.r = maxAd;
                }
                if ((MaxAdViewImpl.this.q.q0() || MaxAdViewImpl.this.B) && !MaxAdViewImpl.this.l.g()) {
                    MaxAdViewImpl.this.s = true;
                    MaxAdViewImpl.this.stopAutoRefresh();
                }
                com.applovin.impl.sdk.o oVar = ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).logger;
                if (com.applovin.impl.sdk.o.a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    ((com.applovin.impl.mediation.ads.a) maxAdViewImpl).logger.a(((com.applovin.impl.mediation.ads.a) maxAdViewImpl).tag, "MaxAdViewAdListener.onAdExpanded(ad=" + maxAd + "), listener=" + ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).adListener);
                }
                l2.d(((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).adListener, maxAd, true);
            }
        }

        public void onAdHidden(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.q)) {
                com.applovin.impl.sdk.o oVar = ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).logger;
                if (com.applovin.impl.sdk.o.a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    ((com.applovin.impl.mediation.ads.a) maxAdViewImpl).logger.a(((com.applovin.impl.mediation.ads.a) maxAdViewImpl).tag, "MaxAdListener.onAdHidden(ad=" + maxAd + "), listener=" + ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).adListener);
                }
                l2.e(((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).adListener, maxAd, true);
            }
        }

        public void onAdRequestStarted(String str) {
            com.applovin.impl.sdk.o oVar = ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).logger;
            if (com.applovin.impl.sdk.o.a()) {
                MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                ((com.applovin.impl.mediation.ads.a) maxAdViewImpl).logger.a(((com.applovin.impl.mediation.ads.a) maxAdViewImpl).tag, "MaxAdRequestListener.onAdRequestStarted(adUnitId=" + str + "), listener=" + ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).requestListener);
            }
            l2.a(((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).requestListener, str, true);
        }

        public void onAdRevenuePaid(MaxAd maxAd) {
            com.applovin.impl.sdk.o oVar = ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).logger;
            if (com.applovin.impl.sdk.o.a()) {
                MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                ((com.applovin.impl.mediation.ads.a) maxAdViewImpl).logger.a(((com.applovin.impl.mediation.ads.a) maxAdViewImpl).tag, "MaxAdRevenueListener.onAdRevenuePaid(ad=" + maxAd + "), listener=" + ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).revenueListener);
            }
            l2.a(((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).revenueListener, maxAd, true);
        }
    }

    public class d extends c {
        private d() {
            super();
        }

        public void onAdLoadFailed(String str, MaxError maxError) {
            com.applovin.impl.sdk.o oVar = ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).logger;
            if (com.applovin.impl.sdk.o.a()) {
                MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                ((com.applovin.impl.mediation.ads.a) maxAdViewImpl).logger.a(((com.applovin.impl.mediation.ads.a) maxAdViewImpl).tag, "Failed to precache ad for refresh with error code: " + maxError.getCode());
            }
            MaxAdViewImpl.this.a(maxError);
        }

        public void onAdLoaded(MaxAd maxAd) {
            if (!MaxAdViewImpl.this.x) {
                com.applovin.impl.sdk.o oVar = ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).logger;
                if (com.applovin.impl.sdk.o.a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    ((com.applovin.impl.mediation.ads.a) maxAdViewImpl).logger.a(((com.applovin.impl.mediation.ads.a) maxAdViewImpl).tag, "Successfully precached ad for refresh");
                }
                if (((Boolean) ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).sdk.a(g3.e7)).booleanValue()) {
                    MaxAdViewImpl.this.b(maxAd);
                    return;
                } else {
                    MaxAdViewImpl.this.a(maxAd);
                    return;
                }
            }
            com.applovin.impl.sdk.o oVar2 = ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).logger;
            if (com.applovin.impl.sdk.o.a()) {
                MaxAdViewImpl maxAdViewImpl2 = MaxAdViewImpl.this;
                ((com.applovin.impl.mediation.ads.a) maxAdViewImpl2).logger.a(((com.applovin.impl.mediation.ads.a) maxAdViewImpl2).tag, "Ad with ad unit ID '" + ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).adUnitId + "' loaded after MaxAdView was destroyed. Destroying the ad.");
            }
            ((com.applovin.impl.mediation.ads.a) MaxAdViewImpl.this).sdk.X().destroyAd(maxAd);
        }
    }

    public void loadAd() {
        loadAd(com.applovin.impl.h.b);
    }

    public void setPublisherBackgroundColor(int i) {
        this.e = i;
    }

    public void startAutoRefresh() {
        this.u = false;
        if (!this.l.g()) {
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Ignoring call to startAutoRefresh() - ad refresh is not paused");
                return;
            }
            return;
        }
        this.l.m();
        if (com.applovin.impl.sdk.o.a()) {
            ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Resumed auto-refresh with remaining time: " + this.l.b() + "ms");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(s2 s2Var) {
        AppLovinSdkUtils.runOnUiThread(new f(this, s2Var));
    }

    private void e() {
        this.v.set(false);
        if (this.f != null) {
            i();
            return;
        }
        if (!b()) {
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Refreshing ad from network...");
            }
            loadAd(com.applovin.impl.h.d);
        } else if (this.t) {
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Refreshing ad from network due to viewability requirements not met for refresh request...");
            }
            loadAd(com.applovin.impl.h.d);
        } else {
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.b(((com.applovin.impl.mediation.ads.a) this).tag, "Ignoring attempt to refresh ad - either still waiting for precache or did not attempt request due to visibility requirement not met");
            }
            this.v.set(true);
        }
    }

    private void f() {
        boolean z;
        boolean z2;
        synchronized (this.p) {
            z = false;
            this.v.set(false);
            z2 = this.f != null;
            if (!z2) {
                if (b()) {
                    if (!this.t) {
                        if (com.applovin.impl.sdk.o.a()) {
                            ((com.applovin.impl.mediation.ads.a) this).logger.b(((com.applovin.impl.mediation.ads.a) this).tag, "Ignoring attempt to refresh ad - either still waiting for precache or did not attempt request due to visibility requirement not met");
                        }
                        this.v.set(true);
                    } else if (com.applovin.impl.sdk.o.a()) {
                        ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Refreshing ad from network due to viewability requirements not met for refresh request...");
                    }
                } else if (com.applovin.impl.sdk.o.a()) {
                    ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Refreshing ad from network...");
                }
                z = true;
            }
        }
        if (z2) {
            i();
        } else if (z) {
            loadAd(com.applovin.impl.h.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        h();
        if (this.f != null) {
            ((com.applovin.impl.mediation.ads.a) this).sdk.X().destroyAd(this.f);
        }
        synchronized (this.o) {
            this.x = true;
        }
        this.l.a();
        ((com.applovin.impl.mediation.ads.a) this).sdk.j().b(this);
        if (((com.applovin.impl.mediation.ads.a) this).sdk.R() != null) {
            ((com.applovin.impl.mediation.ads.a) this).sdk.R().c(((com.applovin.impl.mediation.ads.a) this).adUnitId, this.f105c);
        } else {
            ((com.applovin.impl.mediation.ads.a) this).sdk.Q().c(((com.applovin.impl.mediation.ads.a) this).adUnitId, this.f105c);
        }
        super.destroy();
    }

    private void h() {
        s2 s2Var;
        MaxAdView maxAdView = this.b;
        if (maxAdView != null) {
            com.applovin.impl.r.a(maxAdView, this.f106d);
        }
        this.n.b();
        synchronized (this.o) {
            s2Var = this.q;
        }
        MaxAd maxAd = this.r;
        if (maxAd != null && maxAd.equals(s2Var)) {
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Collapsing ad manually for removed ad.");
            }
            l2.b(this.j, maxAd);
        }
        if (s2Var != null) {
            ((com.applovin.impl.mediation.ads.a) this).sdk.X().destroyAd(s2Var);
        }
    }

    private void i() {
        if (com.applovin.impl.sdk.o.a()) {
            ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Rendering for cached ad: " + this.f + "...");
        }
        this.j.onAdLoaded(this.f);
        this.f = null;
    }

    public void destroy() {
        if (((Boolean) ((com.applovin.impl.mediation.ads.a) this).sdk.a(g3.f7)).booleanValue()) {
            AppLovinSdkUtils.runOnUiThread(new com.applovin.impl.mediation.ads.d(this));
        } else {
            g();
        }
    }

    public MaxAdFormat getAdFormat() {
        return ((com.applovin.impl.mediation.ads.a) this).adFormat;
    }

    public String getPlacement() {
        return this.g;
    }

    public void loadAd(com.applovin.impl.h hVar) {
        if (com.applovin.impl.sdk.o.a()) {
            ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "" + this + " Loading ad for " + ((com.applovin.impl.mediation.ads.a) this).adUnitId + "...");
        }
        boolean z = this.y || ((Boolean) ((com.applovin.impl.mediation.ads.a) this).sdk.a(g3.d7)).booleanValue();
        if (z && !this.l.g() && this.l.h()) {
            com.applovin.impl.sdk.o.h(((com.applovin.impl.mediation.ads.a) this).tag, "Unable to load a new ad. An ad refresh has already been scheduled in " + TimeUnit.MILLISECONDS.toSeconds(this.l.b()) + " seconds.");
            return;
        }
        if (!z) {
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Loading ad...");
            }
            a(hVar, this.j);
        } else if (this.f != null) {
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Rendering cached ad");
            }
            i();
        } else if (this.w) {
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Waiting for precache ad to load to render");
            }
            this.v.set(true);
        } else {
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Loading ad...");
            }
            a(hVar, this.j);
        }
    }

    public void onAdRefresh() {
        if (((Boolean) ((com.applovin.impl.mediation.ads.a) this).sdk.a(g3.e7)).booleanValue()) {
            f();
        } else {
            e();
        }
    }

    public void onCreativeIdGenerated(String str, String str2) {
        s2 s2Var = this.q;
        if (s2Var != null && s2Var.O().equalsIgnoreCase(str)) {
            this.q.h(str2);
            l2.b(((com.applovin.impl.mediation.ads.a) this).adReviewListener, str2, this.q);
            return;
        }
        s2 s2Var2 = this.f;
        if (s2Var2 == null || !s2Var2.O().equalsIgnoreCase(str)) {
            return;
        }
        this.f.h(str2);
    }

    public void onLogVisibilityImpression() {
        a(this.q, this.m.a(this.q));
    }

    public void onWindowVisibilityChanged(int i) {
        if (((Boolean) ((com.applovin.impl.mediation.ads.a) this).sdk.a(g3.b7)).booleanValue() && this.l.h()) {
            if (r7.b(i)) {
                if (com.applovin.impl.sdk.o.a()) {
                    ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Ad view visible");
                }
                this.l.d();
            } else {
                if (com.applovin.impl.sdk.o.a()) {
                    ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Ad view hidden");
                }
                this.l.c();
            }
        }
    }

    public void setCustomData(String str) {
        if (this.q != null && com.applovin.impl.sdk.o.a()) {
            ((com.applovin.impl.mediation.ads.a) this).logger.k(((com.applovin.impl.mediation.ads.a) this).tag, "Setting custom data (" + str + ") for Ad Unit ID (" + ((com.applovin.impl.mediation.ads.a) this).adUnitId + ") after an ad has been loaded already.");
        }
        a7.b(str, ((com.applovin.impl.mediation.ads.a) this).tag);
        this.h = str;
    }

    public void setPlacement(String str) {
        if (this.q != null && com.applovin.impl.sdk.o.a()) {
            ((com.applovin.impl.mediation.ads.a) this).logger.k(((com.applovin.impl.mediation.ads.a) this).tag, "Setting placement (" + str + ") for Ad Unit ID (" + ((com.applovin.impl.mediation.ads.a) this).adUnitId + ") after an ad has been loaded already.");
        }
        this.g = str;
    }

    public void stopAutoRefresh() {
        if (this.q == null) {
            if (this.y || ((Boolean) ((com.applovin.impl.mediation.ads.a) this).sdk.a(g3.d7)).booleanValue()) {
                this.u = true;
                return;
            } else {
                com.applovin.impl.sdk.o.j(((com.applovin.impl.mediation.ads.a) this).tag, "Stopping auto-refresh has no effect until after the first ad has been loaded.");
                return;
            }
        }
        if (com.applovin.impl.sdk.o.a()) {
            ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Pausing auto-refresh with remaining time: " + this.l.b() + "ms");
        }
        this.l.j();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("MaxAdView{adUnitId='");
        sb.append(((com.applovin.impl.mediation.ads.a) this).adUnitId);
        sb.append('\'');
        sb.append(", adListener=");
        Object obj = ((com.applovin.impl.mediation.ads.a) this).adListener;
        if (obj == this.b) {
            obj = "this";
        }
        sb.append(obj);
        sb.append(", isDestroyed=");
        sb.append(a());
        sb.append('}');
        return sb.toString();
    }

    public MaxAdViewImpl(String str, MaxAdFormat maxAdFormat, MaxAdViewConfiguration maxAdViewConfiguration, MaxAdView maxAdView, View view, Context context) {
        super(str, maxAdFormat, "MaxAdView", AppLovinSdk.getInstance(context).a());
        this.f105c = UUID.randomUUID().toString().toLowerCase(Locale.US);
        this.e = Long.MAX_VALUE;
        this.o = new Object();
        this.p = new Object();
        this.q = null;
        this.r = null;
        this.v = new AtomicBoolean();
        this.x = false;
        this.a = context.getApplicationContext();
        this.b = maxAdView;
        this.f106d = view;
        this.j = new b();
        this.k = new d();
        this.l = new com.applovin.impl.sdk.f(((com.applovin.impl.mediation.ads.a) this).sdk, this);
        this.m = new s7(maxAdView, ((com.applovin.impl.mediation.ads.a) this).sdk);
        this.n = new t7(maxAdView, ((com.applovin.impl.mediation.ads.a) this).sdk, this);
        this.i = maxAdViewConfiguration;
        ((com.applovin.impl.mediation.ads.a) this).sdk.j().a(this);
        if (maxAdViewConfiguration != null && maxAdViewConfiguration.getAdaptiveType() != MaxAdViewConfiguration.AdaptiveType.NONE) {
            setExtraParameter("adaptive_banner", Boolean.toString(true));
            setLocalExtraParameter("adaptive_banner_type", maxAdViewConfiguration.getAdaptiveType().toString());
            int adaptiveWidth = maxAdViewConfiguration.getAdaptiveWidth();
            if (adaptiveWidth > 0) {
                setLocalExtraParameter("adaptive_banner_width", Integer.valueOf(adaptiveWidth));
            }
            int inlineMaximumHeight = maxAdViewConfiguration.getInlineMaximumHeight();
            if (inlineMaximumHeight > 0) {
                setLocalExtraParameter("inline_adaptive_banner_max_height", Integer.valueOf(inlineMaximumHeight));
            }
        }
        if (com.applovin.impl.sdk.o.a()) {
            ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Created new MaxAdView (" + this + ")");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(s2 s2Var) {
        View viewY = s2Var.y();
        String str = viewY == null ? "MaxAdView does not have a loaded ad view" : null;
        MaxAdView maxAdView = this.b;
        if (maxAdView == null) {
            str = "MaxAdView does not have a parent view";
        }
        if (str != null) {
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.b(((com.applovin.impl.mediation.ads.a) this).tag, str);
            }
            MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-1, str);
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "MaxAdListener.onAdDisplayFailed(ad=" + s2Var + ", error=" + maxErrorImpl + "), listener=" + ((com.applovin.impl.mediation.ads.a) this).adListener);
            }
            l2.a(((com.applovin.impl.mediation.ads.a) this).adListener, s2Var, maxErrorImpl, true);
            ((com.applovin.impl.mediation.ads.a) this).sdk.X().processAdDisplayErrorPostbackForUserError(maxErrorImpl, s2Var);
            return;
        }
        h();
        a((q2) s2Var);
        if (s2Var.j0()) {
            this.n.a(s2Var);
        }
        maxAdView.setDescendantFocusability(393216);
        if (s2Var.l0() != Long.MAX_VALUE) {
            this.f106d.setBackgroundColor((int) s2Var.l0());
        } else {
            long j = this.e;
            if (j != Long.MAX_VALUE) {
                this.f106d.setBackgroundColor((int) j);
            } else {
                this.f106d.setBackgroundColor(0);
            }
        }
        maxAdView.addView(viewY);
        a(viewY, s2Var);
        ((com.applovin.impl.mediation.ads.a) this).sdk.z().d(s2Var);
        c(s2Var);
        synchronized (this.o) {
            this.q = s2Var;
        }
        if (com.applovin.impl.sdk.o.a()) {
            ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Scheduling impression for ad manually...");
        }
        ((com.applovin.impl.mediation.ads.a) this).sdk.X().processRawAdImpression(s2Var, this.j);
        if (StringUtils.isValidString(this.q.getAdReviewCreativeId())) {
            l2.a(((com.applovin.impl.mediation.ads.a) this).adReviewListener, this.q.getAdReviewCreativeId(), this.q, true);
        }
        AppLovinSdkUtils.runOnUiThreadDelayed(new e(this, s2Var), s2Var.n0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        if (com.applovin.impl.sdk.o.a()) {
            ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Loading ad for precache request...");
        }
        a(com.applovin.impl.h.c, this.k);
    }

    private void d() {
        if (b()) {
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Scheduling refresh precache request now");
            }
            this.w = true;
            ((com.applovin.impl.mediation.ads.a) this).sdk.q0().a(new f6(((com.applovin.impl.mediation.ads.a) this).sdk, "loadMaxAdForPrecacheRequest", new g(this)), r5.b.c);
        }
    }

    public void setExtraParameter(String str, String str2) {
        super.setExtraParameter(str, str2);
        a(str, str2);
    }

    private void c(s2 s2Var) {
        int height = this.b.getHeight();
        int width = this.b.getWidth();
        if (height > 0 || width > 0) {
            int iPxToDp = AppLovinSdkUtils.pxToDp(this.a, height);
            int iPxToDp2 = AppLovinSdkUtils.pxToDp(this.a, width);
            MaxAdFormat format = s2Var.getFormat();
            int height2 = (this.D ? format.getAdaptiveSize(iPxToDp2, this.b.getContext()) : format.getSize()).getHeight();
            int iMin = Math.min(format.getSize().getWidth(), k0.b(this.a).x);
            if (iPxToDp < height2 || iPxToDp2 < iMin) {
                StringBuilder sb = new StringBuilder();
                sb.append("\n**************************************************\n`MaxAdView` size ");
                sb.append(iPxToDp2);
                sb.append("x");
                sb.append(iPxToDp);
                sb.append(" dp smaller than required ");
                sb.append(this.D ? "adaptive " : "");
                sb.append("size: ");
                sb.append(iMin);
                sb.append("x");
                sb.append(height2);
                sb.append(" dp\nSome mediated networks (e.g. Google Ad Manager) may not render correctly\n**************************************************\n");
                String string = sb.toString();
                if (com.applovin.impl.sdk.o.a()) {
                    ((com.applovin.impl.mediation.ads.a) this).logger.b("AppLovinSdk", string);
                }
            }
        }
    }

    private void a(com.applovin.impl.h hVar, com.applovin.impl.mediation.ads.a.a aVar) {
        if (a()) {
            boolean zC = a7.c(((com.applovin.impl.mediation.ads.a) this).sdk);
            ((com.applovin.impl.mediation.ads.a) this).sdk.E().a(y1.w0, "attemptingToLoadDestroyedAdView", CollectionUtils.hashMap("details", "debug=" + zC));
            if (!zC) {
                com.applovin.impl.sdk.o.h(((com.applovin.impl.mediation.ads.a) this).tag, "Failed to load new ad - this instance is already destroyed");
                return;
            }
            throw new IllegalStateException("Failed to load new ad - this instance is already destroyed for ad unit ID: " + ((com.applovin.impl.mediation.ads.a) this).adUnitId);
        }
        AppLovinSdkUtils.runOnUiThread(true, new com.applovin.impl.mediation.ads.c(this, aVar, hVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.applovin.impl.mediation.ads.a.a aVar, com.applovin.impl.h hVar) {
        int adaptiveWidth;
        s2 s2Var = this.q;
        if (s2Var != null) {
            long jA = this.m.a(s2Var);
            ((com.applovin.impl.mediation.ads.a) this).extraParameters.put("visible_ad_ad_unit_id", this.q.getAdUnitId());
            ((com.applovin.impl.mediation.ads.a) this).extraParameters.put("viewability_flags", Long.valueOf(jA));
        } else {
            ((com.applovin.impl.mediation.ads.a) this).extraParameters.remove("visible_ad_ad_unit_id");
            ((com.applovin.impl.mediation.ads.a) this).extraParameters.remove("viewability_flags");
        }
        int iPxToDp = AppLovinSdkUtils.pxToDp(this.b.getContext(), this.b.getWidth());
        int iPxToDp2 = AppLovinSdkUtils.pxToDp(this.b.getContext(), this.b.getHeight());
        ((com.applovin.impl.mediation.ads.a) this).extraParameters.put("viewport_width", Integer.valueOf(iPxToDp));
        ((com.applovin.impl.mediation.ads.a) this).extraParameters.put("viewport_height", Integer.valueOf(iPxToDp2));
        ((com.applovin.impl.mediation.ads.a) this).extraParameters.put("auto_refresh_stopped", Boolean.valueOf(this.l.g() || this.u));
        ((com.applovin.impl.mediation.ads.a) this).extraParameters.put("auto_retries_disabled", Boolean.valueOf(this.z));
        MaxAdViewConfiguration maxAdViewConfiguration = this.i;
        if (maxAdViewConfiguration != null && (adaptiveWidth = maxAdViewConfiguration.getAdaptiveWidth()) > 0 && iPxToDp != adaptiveWidth) {
            com.applovin.impl.sdk.o.j(((com.applovin.impl.mediation.ads.a) this).tag, "The requested adaptive ad view width (" + adaptiveWidth + " dp) is different from the MaxAdView width (" + iPxToDp + " dp).");
        }
        if (com.applovin.impl.sdk.o.a()) {
            ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Loading " + ((com.applovin.impl.mediation.ads.a) this).adFormat.getLabel().toLowerCase(Locale.ENGLISH) + " ad for '" + ((com.applovin.impl.mediation.ads.a) this).adUnitId + "' and notifying " + aVar + "...");
        }
        ((com.applovin.impl.mediation.ads.a) this).sdk.X().loadAd(((com.applovin.impl.mediation.ads.a) this).adUnitId, this.f105c, ((com.applovin.impl.mediation.ads.a) this).adFormat, hVar, ((com.applovin.impl.mediation.ads.a) this).localExtraParameters, ((com.applovin.impl.mediation.ads.a) this).extraParameters, this.a, aVar);
    }

    private void a(String str, String str2) {
        if ("allow_pause_auto_refresh_immediately".equalsIgnoreCase(str)) {
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Updated allow immediate auto-refresh pause and ad load to: " + str2);
            }
            this.y = Boolean.parseBoolean(str2);
            return;
        }
        if ("disable_auto_retries".equalsIgnoreCase(str)) {
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Updated disable auto-retries to: " + str2);
            }
            this.z = Boolean.parseBoolean(str2);
            return;
        }
        if ("disable_precache".equalsIgnoreCase(str)) {
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Updated precached disabled to: " + str2);
            }
            this.A = Boolean.parseBoolean(str2);
            return;
        }
        if ("should_stop_auto_refresh_on_ad_expand".equals(str)) {
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Updated should stop auto-refresh on ad expand to: " + str2);
            }
            this.B = Boolean.parseBoolean(str2);
            return;
        }
        if ("force_precache".equals(str)) {
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Updated force precache to: " + str2);
            }
            this.C = Boolean.parseBoolean(str2);
            return;
        }
        if ("adaptive_banner".equalsIgnoreCase(str)) {
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Updated is adaptive banner to: " + str2);
            }
            if (this.i == null) {
                com.applovin.impl.sdk.o.h(((com.applovin.impl.mediation.ads.a) this).tag, "You configured adaptive banners incorrectly by setting extra parameters to the MaxAdView! Please configure adaptive banners via MaxAdViewConfiguration instead. Learn more: https://developers.applovin.com/en/max/android/ad-formats/banner-and-mrec-ads#adaptive-banners");
            }
            this.D = Boolean.parseBoolean(str2);
            setLocalExtraParameter(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(MaxAd maxAd) {
        boolean zCompareAndSet;
        this.w = false;
        synchronized (this.p) {
            zCompareAndSet = this.v.compareAndSet(true, false);
            if (!zCompareAndSet) {
                if (com.applovin.impl.sdk.o.a()) {
                    ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Saving precache ad...");
                }
                s2 s2Var = (s2) maxAd;
                this.f = s2Var;
                s2Var.g(this.g);
                this.f.f(this.h);
            }
        }
        if (zCompareAndSet) {
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Rendering precache request ad: " + maxAd.getAdUnitId() + "...");
            }
            this.j.onAdLoaded(maxAd);
        }
    }

    private boolean b() {
        if (this.A) {
            return false;
        }
        return ((Boolean) ((com.applovin.impl.mediation.ads.a) this).sdk.a(g3.k7)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(s2 s2Var) {
        long jA = this.m.a(s2Var);
        if (!s2Var.j0()) {
            a(s2Var, jA);
        }
        a(jA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(MaxError maxError) {
        if (a()) {
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Ad load failure with ad unit ID '" + ((com.applovin.impl.mediation.ads.a) this).adUnitId + "' occured after MaxAdView was destroyed.");
                return;
            }
            return;
        }
        if (((com.applovin.impl.mediation.ads.a) this).sdk.c(g3.X6).contains(String.valueOf(maxError.getCode()))) {
            ((com.applovin.impl.mediation.ads.a) this).sdk.O();
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).sdk.O().a(((com.applovin.impl.mediation.ads.a) this).tag, "Ignoring banner ad refresh for error code " + maxError.getCode());
                return;
            }
            return;
        }
        if (!this.u && !this.l.g()) {
            this.t = true;
            this.w = false;
            long jLongValue = ((Long) ((com.applovin.impl.mediation.ads.a) this).sdk.a(g3.W6)).longValue();
            if (jLongValue >= 0) {
                ((com.applovin.impl.mediation.ads.a) this).sdk.O();
                if (com.applovin.impl.sdk.o.a()) {
                    ((com.applovin.impl.mediation.ads.a) this).sdk.O().a(((com.applovin.impl.mediation.ads.a) this).tag, "Scheduling failed banner ad refresh " + jLongValue + " milliseconds from now for '" + ((com.applovin.impl.mediation.ads.a) this).adUnitId + "'...");
                }
                this.l.a(jLongValue);
                return;
            }
            return;
        }
        if (this.w) {
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Refresh precache failed when auto-refresh is stopped");
            }
            this.w = false;
        }
        if (this.v.get()) {
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Refresh precache failed - MaxAdListener.onAdLoadFailed(adUnitId=" + ((com.applovin.impl.mediation.ads.a) this).adUnitId + ", error=" + maxError + "), listener=" + ((com.applovin.impl.mediation.ads.a) this).adListener);
            }
            l2.a(((com.applovin.impl.mediation.ads.a) this).adListener, ((com.applovin.impl.mediation.ads.a) this).adUnitId, maxError, true);
        }
    }

    private void a(View view, s2 s2Var) {
        int iO0 = s2Var.o0();
        int iM0 = s2Var.m0();
        int iDpToPx = iO0 == -1 ? -1 : AppLovinSdkUtils.dpToPx(view.getContext(), iO0);
        int iDpToPx2 = iM0 != -1 ? AppLovinSdkUtils.dpToPx(view.getContext(), iM0) : -1;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(iDpToPx, iDpToPx2);
        } else {
            layoutParams.width = iDpToPx;
            layoutParams.height = iDpToPx2;
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Pinning ad view to MAX ad view with width: " + iDpToPx + " and height: " + iDpToPx2 + ".");
            }
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            for (int i : r7.a(this.b.getGravity(), 10, 14)) {
                layoutParams2.addRule(i);
            }
        }
        view.setLayoutParams(layoutParams);
    }

    private void a(s2 s2Var, long j) {
        if (com.applovin.impl.sdk.o.a()) {
            ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Scheduling viewability impression for ad...");
        }
        ((com.applovin.impl.mediation.ads.a) this).sdk.X().processViewabilityAdImpressionPostback(s2Var, j, this.j);
    }

    private void a(long j) {
        if (a7.a(j, ((Long) ((com.applovin.impl.mediation.ads.a) this).sdk.a(g3.j7)).longValue()) && !this.C) {
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Undesired flags matched - current: " + Long.toBinaryString(j) + ", undesired: " + Long.toBinaryString(j));
            }
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Waiting for refresh timer to manually fire request");
            }
            this.t = true;
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "No undesired viewability flags matched or forcing precache - scheduling viewability");
        }
        this.t = false;
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(MaxAd maxAd) {
        this.w = false;
        if (this.v.compareAndSet(true, false)) {
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Rendering precache request ad: " + maxAd.getAdUnitId() + "...");
            }
            this.j.onAdLoaded(maxAd);
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Saving precache ad...");
        }
        s2 s2Var = (s2) maxAd;
        this.f = s2Var;
        s2Var.g(this.g);
        this.f.f(this.h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a() {
        boolean z;
        synchronized (this.o) {
            z = this.x;
        }
        return z;
    }
}
