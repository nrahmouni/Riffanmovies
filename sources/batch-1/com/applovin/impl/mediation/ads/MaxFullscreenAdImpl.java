package com.applovin.impl.mediation.ads;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import com.applovin.impl.a7;
import com.applovin.impl.f6;
import com.applovin.impl.g3;
import com.applovin.impl.l2;
import com.applovin.impl.m3;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.o1;
import com.applovin.impl.q2;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.t2;
import com.applovin.impl.y1;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class MaxFullscreenAdImpl extends com.applovin.impl.mediation.ads.a implements com.applovin.impl.sdk.a.a, com.applovin.impl.i.b {
    private final a a;
    private final WeakReference b;
    private final b c;
    private final com.applovin.impl.mediation.b d;
    private final Object e;
    private t2 f;
    private c g;
    private final AtomicBoolean h;
    private final AtomicBoolean i;
    private boolean j;
    private boolean k;
    private String l;
    private String m;
    private WeakReference n;
    private WeakReference o;
    private WeakReference p;

    public interface a {
        Activity getActivity();
    }

    public class b implements MaxAdListener, MaxAdRevenueListener, com.applovin.impl.mediation.ads.a.a {
        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(String str, MaxError maxError) {
            com.applovin.impl.sdk.o oVar = ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).logger;
            if (com.applovin.impl.sdk.o.a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                ((com.applovin.impl.mediation.ads.a) maxFullscreenAdImpl).logger.a(((com.applovin.impl.mediation.ads.a) maxFullscreenAdImpl).tag, "MaxAdListener.onAdLoadFailed(adUnitId=" + str + ", error=" + maxError + "), listener=" + ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).adListener);
            }
            l2.a(((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).adListener, str, maxError, true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(MaxAd maxAd) {
            if (MaxFullscreenAdImpl.this.k) {
                MaxFullscreenAdImpl.this.d();
                return;
            }
            com.applovin.impl.sdk.o oVar = ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).logger;
            if (com.applovin.impl.sdk.o.a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                ((com.applovin.impl.mediation.ads.a) maxFullscreenAdImpl).logger.a(((com.applovin.impl.mediation.ads.a) maxFullscreenAdImpl).tag, "MaxAdListener.onAdLoaded(ad=" + maxAd + "), listener=" + ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).adListener);
            }
            l2.f(((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).adListener, maxAd, true);
        }

        public void onAdDisplayed(MaxAd maxAd) {
            t2 t2Var = (t2) maxAd;
            MaxFullscreenAdImpl.this.k = false;
            ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).sdk.f().a(t2Var);
            Integer num = (Integer) ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).sdk.a(g3.M7);
            if (num.intValue() > 0) {
                ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).sdk.q0().b(new f6(((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).sdk, "ReportAdHiddenCallbackNotCalled", new q(this, t2Var)), r5.b.d, TimeUnit.SECONDS.toMillis(num.intValue()));
            }
            com.applovin.impl.sdk.o oVar = ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).logger;
            if (com.applovin.impl.sdk.o.a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                ((com.applovin.impl.mediation.ads.a) maxFullscreenAdImpl).logger.a(((com.applovin.impl.mediation.ads.a) maxFullscreenAdImpl).tag, "MaxAdListener.onAdDisplayed(ad=" + maxAd + "), listener=" + ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).adListener);
            }
            l2.c(((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).adListener, maxAd, true);
        }

        public b() {
        }

        public void onAdClicked(MaxAd maxAd) {
            com.applovin.impl.sdk.o oVar = ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).logger;
            if (com.applovin.impl.sdk.o.a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                ((com.applovin.impl.mediation.ads.a) maxFullscreenAdImpl).logger.a(((com.applovin.impl.mediation.ads.a) maxFullscreenAdImpl).tag, "MaxAdListener.onAdClicked(ad=" + maxAd + "), listener=" + ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).adListener);
            }
            l2.a(((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).adListener, maxAd, true);
        }

        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            boolean z = MaxFullscreenAdImpl.this.k;
            MaxFullscreenAdImpl.this.k = false;
            MaxFullscreenAdImpl.this.a(c.IDLE, new o(this, maxAd, z, (t2) maxAd, maxError));
        }

        public void onAdHidden(MaxAd maxAd) {
            MaxFullscreenAdImpl.this.k = false;
            MaxFullscreenAdImpl.this.a(c.IDLE, new s(this, maxAd));
        }

        public void onAdLoadFailed(String str, MaxError maxError) {
            MaxFullscreenAdImpl.this.c();
            MaxFullscreenAdImpl.this.a(c.IDLE, new t(this, str, maxError));
        }

        public void onAdLoaded(MaxAd maxAd) {
            t2 t2Var;
            synchronized (MaxFullscreenAdImpl.this.e) {
                t2Var = MaxFullscreenAdImpl.this.f;
            }
            ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).sdk.I().a(((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).adUnitId);
            MaxFullscreenAdImpl.this.a((t2) maxAd);
            if (!MaxFullscreenAdImpl.this.h.compareAndSet(true, false)) {
                MaxFullscreenAdImpl.this.a(c.READY, new p(this, maxAd));
                return;
            }
            ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).extraParameters.remove("expired_ad_ad_unit_id");
            if (MaxFullscreenAdImpl.this.i.compareAndSet(true, false)) {
                MaxFullscreenAdImpl.this.d();
            }
            com.applovin.impl.sdk.o oVar = ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).logger;
            if (com.applovin.impl.sdk.o.a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                ((com.applovin.impl.mediation.ads.a) maxFullscreenAdImpl).logger.a(((com.applovin.impl.mediation.ads.a) maxFullscreenAdImpl).tag, "MaxAdListener.onExpiredAdReloaded(expiredAd=" + t2Var + ", newAd=" + maxAd + "), listener=" + ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).expirationListener);
            }
            l2.a(((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).expirationListener, t2Var, maxAd, true);
        }

        public void onAdRequestStarted(String str) {
            com.applovin.impl.sdk.o oVar = ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).logger;
            if (com.applovin.impl.sdk.o.a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                ((com.applovin.impl.mediation.ads.a) maxFullscreenAdImpl).logger.a(((com.applovin.impl.mediation.ads.a) maxFullscreenAdImpl).tag, "MaxAdRequestListener.onAdRequestStarted(adUnitId=" + str + "), listener=" + ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).requestListener);
            }
            l2.a(((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).requestListener, str, true);
        }

        public void onAdRevenuePaid(MaxAd maxAd) {
            com.applovin.impl.sdk.o oVar = ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).logger;
            if (com.applovin.impl.sdk.o.a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                ((com.applovin.impl.mediation.ads.a) maxFullscreenAdImpl).logger.a(((com.applovin.impl.mediation.ads.a) maxFullscreenAdImpl).tag, "MaxAdRevenueListener.onAdRevenuePaid(ad=" + maxAd + "), listener=" + ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).revenueListener);
            }
            l2.a(((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).revenueListener, maxAd, true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(t2 t2Var) {
            if (t2Var.w().get()) {
                return;
            }
            ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).sdk.P().a(y1.e0, t2Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(MaxAd maxAd) {
            MaxFullscreenAdImpl.this.a(maxAd);
            com.applovin.impl.sdk.o oVar = ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).logger;
            if (com.applovin.impl.sdk.o.a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                ((com.applovin.impl.mediation.ads.a) maxFullscreenAdImpl).logger.a(((com.applovin.impl.mediation.ads.a) maxFullscreenAdImpl).tag, "MaxAdListener.onAdHidden(ad=" + maxAd + "), listener=" + ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).adListener);
            }
            l2.e(((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).adListener, maxAd, true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(MaxAd maxAd, boolean z, t2 t2Var, MaxError maxError) {
            MaxFullscreenAdImpl.this.a(maxAd);
            boolean zE = ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).sdk.R() != null ? ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).sdk.R().e(((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).adUnitId) : ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).sdk.Q().d(((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).adUnitId);
            if (!z && t2Var.q0() && zE) {
                AppLovinSdkUtils.runOnUiThread(true, new r(this));
                return;
            }
            com.applovin.impl.sdk.o oVar = ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).logger;
            if (com.applovin.impl.sdk.o.a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                ((com.applovin.impl.mediation.ads.a) maxFullscreenAdImpl).logger.a(((com.applovin.impl.mediation.ads.a) maxFullscreenAdImpl).tag, "MaxAdListener.onAdDisplayFailed(ad=" + maxAd + ", error=" + maxError + "), listener=" + ((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).adListener);
            }
            l2.a(((com.applovin.impl.mediation.ads.a) MaxFullscreenAdImpl.this).adListener, maxAd, maxError, true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a() {
            MaxFullscreenAdImpl.this.k = true;
            MaxFullscreenAdImpl.this.loadAd();
        }
    }

    public enum c {
        IDLE,
        LOADING,
        READY,
        SHOWING,
        DESTROYED
    }

    public void loadAd() {
        loadAd(com.applovin.impl.h.b);
    }

    public void showAd(String str, String str2, Activity activity) {
        t2 t2Var;
        List listB = ((com.applovin.impl.mediation.ads.a) this).sdk.s0().b();
        if (!((com.applovin.impl.mediation.ads.a) this).sdk.s0().d() || listB == null || (t2Var = this.f) == null || listB.contains(t2Var.c())) {
            if (activity == null) {
                activity = ((com.applovin.impl.mediation.ads.a) this).sdk.u0();
            }
            if (a(activity, str)) {
                a(c.SHOWING, new n(this, str, str2, activity));
                return;
            }
            return;
        }
        String str3 = "Attempting to show ad from <" + this.f.c() + "> which is not in the list of selected ad networks " + listB;
        com.applovin.impl.sdk.o.h(((com.applovin.impl.mediation.ads.a) this).tag, str3);
        a(c.IDLE, new m(this, str3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        synchronized (this.e) {
            if (this.f != null) {
                if (com.applovin.impl.sdk.o.a()) {
                    ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Destroying ad for '" + ((com.applovin.impl.mediation.ads.a) this).adUnitId + "'; current ad: " + this.f + "...");
                }
                ((com.applovin.impl.mediation.ads.a) this).sdk.X().destroyAd(this.f);
            }
        }
        ((com.applovin.impl.mediation.ads.a) this).sdk.j().b(this);
        this.d.a();
        super.destroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(String str) {
        t2 t2Var = this.f;
        a((MaxAd) t2Var);
        MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-4205, str);
        if (com.applovin.impl.sdk.o.a()) {
            ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "MaxAdListener.onAdDisplayFailed(ad=" + t2Var + ", error=" + maxErrorImpl + "), listener=" + ((com.applovin.impl.mediation.ads.a) this).adListener);
        }
        l2.a(((com.applovin.impl.mediation.ads.a) this).adListener, t2Var, maxErrorImpl, true);
        ((com.applovin.impl.mediation.ads.a) this).sdk.X().processAdDisplayErrorPostbackForUserError(maxErrorImpl, t2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        Activity activityU0 = (Activity) this.n.get();
        if (activityU0 == null) {
            activityU0 = ((com.applovin.impl.mediation.ads.a) this).sdk.u0();
        }
        Activity activity = activityU0;
        if (this.j) {
            showAd(this.l, this.m, (ViewGroup) this.o.get(), (Lifecycle) this.p.get(), activity);
        } else {
            showAd(this.l, this.m, activity);
        }
    }

    public b createAdListenerWrapper() {
        return new b();
    }

    public void destroy() {
        a(c.DESTROYED, new h(this));
    }

    public boolean isReady() {
        boolean z;
        synchronized (this.e) {
            t2 t2Var = this.f;
            z = t2Var != null && t2Var.U() && this.g == c.READY;
        }
        if (!z) {
            ((com.applovin.impl.mediation.ads.a) this).sdk.I().c(((com.applovin.impl.mediation.ads.a) this).adUnitId);
        }
        return z;
    }

    public void loadAd(com.applovin.impl.h hVar) {
        if (com.applovin.impl.sdk.o.a()) {
            ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Loading ad for '" + ((com.applovin.impl.mediation.ads.a) this).adUnitId + "'...");
        }
        if (this.g == c.DESTROYED) {
            boolean zC = a7.c(((com.applovin.impl.mediation.ads.a) this).sdk);
            ((com.applovin.impl.mediation.ads.a) this).sdk.E().a(y1.w0, "attemptingToLoadDestroyedAd", CollectionUtils.hashMap("details", "debug=" + zC));
            if (zC) {
                throw new IllegalStateException("Failed to load new ad - this instance is already destroyed for ad unit ID: " + ((com.applovin.impl.mediation.ads.a) this).adUnitId);
            }
        }
        if (!isReady()) {
            a aVar = this.a;
            a(c.LOADING, new l(this, aVar != null ? aVar.getActivity() : null, (Context) this.b.get(), hVar));
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "An ad is already loaded for '" + ((com.applovin.impl.mediation.ads.a) this).adUnitId + "'");
        }
        if (com.applovin.impl.sdk.o.a()) {
            ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "MaxAdListener.onAdLoaded(ad=" + this.f + "), listener=" + ((com.applovin.impl.mediation.ads.a) this).adListener);
        }
        l2.f(((com.applovin.impl.mediation.ads.a) this).adListener, this.f, true);
    }

    public void onCreativeIdGenerated(String str, String str2) {
        t2 t2Var = this.f;
        if (t2Var == null || !t2Var.O().equalsIgnoreCase(str)) {
            return;
        }
        this.f.h(str2);
        l2.b(((com.applovin.impl.mediation.ads.a) this).adReviewListener, str2, this.f);
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(((com.applovin.impl.mediation.ads.a) this).tag);
        sb.append("{adUnitId='");
        sb.append(((com.applovin.impl.mediation.ads.a) this).adUnitId);
        sb.append('\'');
        sb.append(", adListener=");
        Object obj = ((com.applovin.impl.mediation.ads.a) this).adListener;
        if (obj == this.a) {
            obj = "this";
        }
        sb.append(obj);
        sb.append(", revenueListener=");
        sb.append(((com.applovin.impl.mediation.ads.a) this).revenueListener);
        sb.append(", requestListener");
        sb.append(((com.applovin.impl.mediation.ads.a) this).requestListener);
        sb.append(", adReviewListener");
        sb.append(((com.applovin.impl.mediation.ads.a) this).adReviewListener);
        sb.append(", isReady=");
        sb.append(isReady());
        sb.append('}');
        return sb.toString();
    }

    public MaxFullscreenAdImpl(String str, MaxAdFormat maxAdFormat, a aVar, String str2, com.applovin.impl.sdk.k kVar, Context context) {
        super(str, maxAdFormat, str2, kVar);
        this.e = new Object();
        this.f = null;
        this.g = c.IDLE;
        this.h = new AtomicBoolean();
        this.i = new AtomicBoolean();
        this.n = new WeakReference(null);
        this.o = new WeakReference(null);
        this.p = new WeakReference(null);
        this.a = aVar;
        this.c = createAdListenerWrapper();
        this.d = new com.applovin.impl.mediation.b(kVar);
        this.b = new WeakReference(context);
        kVar.j().a(this);
        com.applovin.impl.sdk.o.g(str2, "Created new " + str2 + " (" + this + ")");
    }

    public void onAdExpired(o1 o1Var) {
        Activity activityB;
        if (com.applovin.impl.sdk.o.a()) {
            ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Ad expired " + getAdUnitId());
        }
        this.h.set(true);
        a aVar = this.a;
        if (aVar != null) {
            activityB = aVar.getActivity();
        } else {
            activityB = null;
        }
        if (activityB == null && (activityB = ((com.applovin.impl.mediation.ads.a) this).sdk.e().b()) == null) {
            c();
            this.c.onAdLoadFailed(((com.applovin.impl.mediation.ads.a) this).adUnitId, MaxAdapterError.MISSING_ACTIVITY);
        } else {
            ((com.applovin.impl.mediation.ads.a) this).extraParameters.put("expired_ad_ad_unit_id", getAdUnitId());
            ((com.applovin.impl.mediation.ads.a) this).sdk.X().loadAd(((com.applovin.impl.mediation.ads.a) this).adUnitId, null, ((com.applovin.impl.mediation.ads.a) this).adFormat, com.applovin.impl.h.f, ((com.applovin.impl.mediation.ads.a) this).localExtraParameters, ((com.applovin.impl.mediation.ads.a) this).extraParameters, activityB, this.c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Activity activity, Context context, com.applovin.impl.h hVar) {
        Context context2;
        Context contextO = activity;
        if (activity != null) {
            context2 = contextO;
        } else if (context != null) {
            context2 = context;
        } else {
            if (((com.applovin.impl.mediation.ads.a) this).sdk.u0() != null) {
                contextO = ((com.applovin.impl.mediation.ads.a) this).sdk.u0();
            } else {
                contextO = com.applovin.impl.sdk.k.o();
            }
            context2 = contextO;
        }
        ((com.applovin.impl.mediation.ads.a) this).sdk.X().loadAd(((com.applovin.impl.mediation.ads.a) this).adUnitId, null, ((com.applovin.impl.mediation.ads.a) this).adFormat, hVar, ((com.applovin.impl.mediation.ads.a) this).localExtraParameters, ((com.applovin.impl.mediation.ads.a) this).extraParameters, context2, this.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        t2 t2Var;
        if (this.h.compareAndSet(true, false)) {
            synchronized (this.e) {
                t2Var = this.f;
                this.f = null;
            }
            ((com.applovin.impl.mediation.ads.a) this).sdk.X().destroyAd(t2Var);
            ((com.applovin.impl.mediation.ads.a) this).extraParameters.remove("expired_ad_ad_unit_id");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, String str2, Activity activity) {
        a(str, str2);
        this.j = false;
        this.n = new WeakReference(activity);
        ((com.applovin.impl.mediation.ads.a) this).sdk.X().showFullscreenAd(this.f, activity, this.c);
    }

    public void showAd(String str, String str2, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
        t2 t2Var;
        if (viewGroup != null && lifecycle != null) {
            if (!viewGroup.isShown() && ((Boolean) ((com.applovin.impl.mediation.ads.a) this).sdk.a(g3.H7)).booleanValue()) {
                com.applovin.impl.sdk.o.h(((com.applovin.impl.mediation.ads.a) this).tag, "Attempting to show ad when containerView and/or its ancestors are not visible");
                MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-1, "Attempting to show ad when containerView and/or its ancestors are not visible");
                l2.a(((com.applovin.impl.mediation.ads.a) this).adListener, this.f, maxErrorImpl, true);
                ((com.applovin.impl.mediation.ads.a) this).sdk.X().processAdDisplayErrorPostbackForUserError(maxErrorImpl, this.f);
                return;
            }
            List listB = ((com.applovin.impl.mediation.ads.a) this).sdk.s0().b();
            if (((com.applovin.impl.mediation.ads.a) this).sdk.s0().d() && listB != null && (t2Var = this.f) != null && !listB.contains(t2Var.c())) {
                String str3 = "Attempting to show ad from <" + this.f.c() + "> which is not in the list of selected ad networks " + listB;
                com.applovin.impl.sdk.o.h(((com.applovin.impl.mediation.ads.a) this).tag, str3);
                a(c.IDLE, new i(this, str3));
                return;
            }
            if (activity == null) {
                activity = ((com.applovin.impl.mediation.ads.a) this).sdk.u0();
            }
            Activity activity2 = activity;
            if (a(activity2, str)) {
                a(c.SHOWING, new j(this, str, str2, activity2, viewGroup, lifecycle));
                return;
            }
            return;
        }
        com.applovin.impl.sdk.o.h(((com.applovin.impl.mediation.ads.a) this).tag, "Attempting to show ad with null containerView or lifecycle.");
        MaxErrorImpl maxErrorImpl2 = new MaxErrorImpl(-1, "Attempting to show ad with null containerView or lifecycle.");
        if (com.applovin.impl.sdk.o.a()) {
            ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "MaxAdListener.onAdDisplayFailed(ad=" + this.f + ", error=" + maxErrorImpl2 + "), listener=" + ((com.applovin.impl.mediation.ads.a) this).adListener);
        }
        l2.a(((com.applovin.impl.mediation.ads.a) this).adListener, this.f, maxErrorImpl2, true);
        ((com.applovin.impl.mediation.ads.a) this).sdk.X().processAdDisplayErrorPostbackForUserError(maxErrorImpl2, this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(String str) {
        t2 t2Var = this.f;
        a((MaxAd) t2Var);
        MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-4205, str);
        if (com.applovin.impl.sdk.o.a()) {
            ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "MaxAdListener.onAdDisplayFailed(ad=" + t2Var + ", error=" + maxErrorImpl + "), listener=" + ((com.applovin.impl.mediation.ads.a) this).adListener);
        }
        l2.a(((com.applovin.impl.mediation.ads.a) this).adListener, t2Var, maxErrorImpl, true);
        ((com.applovin.impl.mediation.ads.a) this).sdk.X().processAdDisplayErrorPostbackForUserError(maxErrorImpl, t2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, String str2, Activity activity, ViewGroup viewGroup, Lifecycle lifecycle) {
        a(str, str2);
        this.j = true;
        this.n = new WeakReference(activity);
        this.o = new WeakReference(viewGroup);
        this.p = new WeakReference(lifecycle);
        ((com.applovin.impl.mediation.ads.a) this).sdk.X().showFullscreenAd(this.f, viewGroup, lifecycle, activity, this.c);
    }

    private boolean a(Activity activity, String str) {
        if (activity == null && MaxAdFormat.APP_OPEN != ((com.applovin.impl.mediation.ads.a) this).adFormat) {
            throw new IllegalArgumentException("Attempting to show ad without a valid activity.");
        }
        if (this.g == c.DESTROYED) {
            boolean zC = a7.c(((com.applovin.impl.mediation.ads.a) this).sdk);
            ((com.applovin.impl.mediation.ads.a) this).sdk.E().a(y1.w0, "attemptingToShowDestroyedAd", CollectionUtils.hashMap("details", "debug=" + zC));
            if (zC) {
                throw new IllegalStateException("Attempting to show ad that is destroyed for ad unit ID: " + ((com.applovin.impl.mediation.ads.a) this).adUnitId);
            }
        }
        if (!isReady()) {
            String str2 = "Attempting to show ad before it is ready - please check ad readiness using " + ((com.applovin.impl.mediation.ads.a) this).tag + "#isReady()";
            com.applovin.impl.sdk.o.h(((com.applovin.impl.mediation.ads.a) this).tag, str2);
            MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-24, str2);
            m3 m3Var = new m3(((com.applovin.impl.mediation.ads.a) this).adUnitId, ((com.applovin.impl.mediation.ads.a) this).adFormat, str);
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "MaxAdListener.onAdDisplayFailed(ad=" + m3Var + ", error=" + maxErrorImpl + "), listener=" + ((com.applovin.impl.mediation.ads.a) this).adListener);
            }
            l2.a(((com.applovin.impl.mediation.ads.a) this).adListener, m3Var, maxErrorImpl, true);
            if (this.f != null) {
                ((com.applovin.impl.mediation.ads.a) this).sdk.X().processAdDisplayErrorPostbackForUserError(maxErrorImpl, this.f);
            }
            return false;
        }
        Long l = (Long) ((com.applovin.impl.mediation.ads.a) this).sdk.a(g3.s7);
        Long l2 = (Long) ((com.applovin.impl.mediation.ads.a) this).sdk.a(g3.l7);
        if (l.longValue() > 0 && (this.f.getTimeToLiveMillis() < l2.longValue() || this.h.get())) {
            this.i.set(true);
            ((com.applovin.impl.mediation.ads.a) this).sdk.q0().a(new f6(((com.applovin.impl.mediation.ads.a) this).sdk, "handleShowOnLoadTimeoutError", new k(this, str)), r5.b.d, l.longValue());
            return false;
        }
        if (a7.a(com.applovin.impl.sdk.k.o()) != 0 && ((com.applovin.impl.mediation.ads.a) this).sdk.n0().shouldFailAdDisplayIfDontKeepActivitiesIsEnabled()) {
            if (!a7.c(((com.applovin.impl.mediation.ads.a) this).sdk)) {
                if (((Boolean) ((com.applovin.impl.mediation.ads.a) this).sdk.a(g3.G7)).booleanValue()) {
                    com.applovin.impl.sdk.o.h(((com.applovin.impl.mediation.ads.a) this).tag, "Ad failed to display! Please disable the \"Don't Keep Activities\" setting in your developer settings!");
                    MaxErrorImpl maxErrorImpl2 = new MaxErrorImpl(-5602, "Ad failed to display! Please disable the \"Don't Keep Activities\" setting in your developer settings!");
                    if (com.applovin.impl.sdk.o.a()) {
                        ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "MaxAdListener.onAdDisplayFailed(ad=" + this.f + ", error=" + maxErrorImpl2 + "), listener=" + ((com.applovin.impl.mediation.ads.a) this).adListener);
                    }
                    l2.a(((com.applovin.impl.mediation.ads.a) this).adListener, this.f, maxErrorImpl2, true);
                    ((com.applovin.impl.mediation.ads.a) this).sdk.X().processAdDisplayErrorPostbackForUserError(maxErrorImpl2, this.f);
                    return false;
                }
            } else {
                throw new IllegalStateException("Ad failed to display! Please disable the \"Don't Keep Activities\" setting in your developer settings!");
            }
        }
        if (!((com.applovin.impl.mediation.ads.a) this).sdk.I().d() && !((com.applovin.impl.mediation.ads.a) this).sdk.I().c()) {
            return true;
        }
        com.applovin.impl.sdk.o.h(((com.applovin.impl.mediation.ads.a) this).tag, "Attempting to show ad when another fullscreen ad is already showing");
        MaxErrorImpl maxErrorImpl3 = new MaxErrorImpl(-23, "Attempting to show ad when another fullscreen ad is already showing");
        if (com.applovin.impl.sdk.o.a()) {
            ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "MaxAdListener.onAdDisplayFailed(ad=" + this.f + ", error=" + maxErrorImpl3 + "), listener=" + ((com.applovin.impl.mediation.ads.a) this).adListener);
        }
        l2.a(((com.applovin.impl.mediation.ads.a) this).adListener, this.f, maxErrorImpl3, true);
        ((com.applovin.impl.mediation.ads.a) this).sdk.X().processAdDisplayErrorPostbackForUserError(maxErrorImpl3, this.f);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str) {
        if (this.i.compareAndSet(true, false)) {
            com.applovin.impl.sdk.o.h(((com.applovin.impl.mediation.ads.a) this).tag, "Failed to show an ad. Failed to load an ad in time to show.");
            ((com.applovin.impl.mediation.ads.a) this).sdk.I().c(((com.applovin.impl.mediation.ads.a) this).adUnitId);
            MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-24, "Failed to show an ad. Failed to load an ad in time to show.");
            m3 m3Var = new m3(((com.applovin.impl.mediation.ads.a) this).adUnitId, ((com.applovin.impl.mediation.ads.a) this).adFormat, str);
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "MaxAdListener.onAdDisplayFailed(ad=" + m3Var + ", error=" + maxErrorImpl + "), listener=" + ((com.applovin.impl.mediation.ads.a) this).adListener);
            }
            l2.a(((com.applovin.impl.mediation.ads.a) this).adListener, m3Var, maxErrorImpl, true);
            if (this.f != null) {
                ((com.applovin.impl.mediation.ads.a) this).sdk.X().processAdDisplayErrorPostbackForUserError(maxErrorImpl, this.f);
            }
        }
    }

    private void a(String str, String str2) {
        this.d.e(this.f);
        this.f.g(str);
        this.f.f(str2);
        this.l = str;
        this.m = str2;
        ((com.applovin.impl.mediation.ads.a) this).sdk.z().d(this.f);
        if (com.applovin.impl.sdk.o.a()) {
            ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Showing ad for '" + ((com.applovin.impl.mediation.ads.a) this).adUnitId + "'; loaded ad: " + this.f + "...");
        }
        a((q2) this.f);
    }

    private void a() {
        t2 t2Var;
        synchronized (this.e) {
            t2Var = this.f;
            this.f = null;
        }
        ((com.applovin.impl.mediation.ads.a) this).sdk.X().destroyAd(t2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(t2 t2Var) {
        if (((com.applovin.impl.mediation.ads.a) this).sdk.f().a(t2Var, this)) {
            if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Handle ad loaded for regular ad: " + t2Var);
            }
            this.f = t2Var;
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Loaded an expired ad, running expire logic...");
        }
        onAdExpired(t2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(c cVar, Runnable runnable) {
        boolean z;
        c cVar2 = this.g;
        synchronized (this.e) {
            c cVar3 = c.IDLE;
            if (cVar2 == cVar3) {
                if (cVar == c.LOADING || cVar == c.DESTROYED) {
                    z = true;
                } else {
                    if (cVar == c.SHOWING) {
                        com.applovin.impl.sdk.o.h(((com.applovin.impl.mediation.ads.a) this).tag, "No ad is loading or loaded");
                    } else if (com.applovin.impl.sdk.o.a()) {
                        ((com.applovin.impl.mediation.ads.a) this).logger.b(((com.applovin.impl.mediation.ads.a) this).tag, "Unable to transition to: " + cVar);
                    }
                    z = false;
                }
            } else {
                c cVar4 = c.LOADING;
                if (cVar2 == cVar4) {
                    if (cVar != cVar3) {
                        if (cVar == cVar4) {
                            com.applovin.impl.sdk.o.h(((com.applovin.impl.mediation.ads.a) this).tag, "An ad is already loading");
                        } else if (cVar != c.READY) {
                            if (cVar == c.SHOWING) {
                                com.applovin.impl.sdk.o.h(((com.applovin.impl.mediation.ads.a) this).tag, "An ad is not ready to be shown yet");
                            } else if (cVar != c.DESTROYED) {
                                if (com.applovin.impl.sdk.o.a()) {
                                    ((com.applovin.impl.mediation.ads.a) this).logger.b(((com.applovin.impl.mediation.ads.a) this).tag, "Unable to transition to: " + cVar);
                                }
                            }
                        }
                        z = false;
                    }
                    z = true;
                } else {
                    c cVar5 = c.READY;
                    if (cVar2 == cVar5) {
                        if (cVar != cVar3) {
                            if (cVar == cVar4) {
                                com.applovin.impl.sdk.o.h(((com.applovin.impl.mediation.ads.a) this).tag, "An ad is already loaded");
                            } else if (cVar == cVar5) {
                                if (com.applovin.impl.sdk.o.a()) {
                                    ((com.applovin.impl.mediation.ads.a) this).logger.b(((com.applovin.impl.mediation.ads.a) this).tag, "An ad is already marked as ready");
                                }
                            } else if (cVar != c.SHOWING && cVar != c.DESTROYED) {
                                if (com.applovin.impl.sdk.o.a()) {
                                    ((com.applovin.impl.mediation.ads.a) this).logger.b(((com.applovin.impl.mediation.ads.a) this).tag, "Unable to transition to: " + cVar);
                                }
                            }
                            z = false;
                        }
                        z = true;
                    } else {
                        c cVar6 = c.SHOWING;
                        if (cVar2 == cVar6) {
                            if (cVar != cVar3) {
                                if (cVar == cVar4) {
                                    com.applovin.impl.sdk.o.h(((com.applovin.impl.mediation.ads.a) this).tag, "Can not load another ad while the ad is showing");
                                } else if (cVar == cVar5) {
                                    if (com.applovin.impl.sdk.o.a()) {
                                        ((com.applovin.impl.mediation.ads.a) this).logger.b(((com.applovin.impl.mediation.ads.a) this).tag, "An ad is already showing, ignoring");
                                    }
                                } else if (cVar == cVar6) {
                                    com.applovin.impl.sdk.o.h(((com.applovin.impl.mediation.ads.a) this).tag, "The ad is already showing, not showing another one");
                                } else if (cVar != c.DESTROYED) {
                                    if (com.applovin.impl.sdk.o.a()) {
                                        ((com.applovin.impl.mediation.ads.a) this).logger.b(((com.applovin.impl.mediation.ads.a) this).tag, "Unable to transition to: " + cVar);
                                    }
                                }
                            }
                            z = true;
                        } else if (cVar2 == c.DESTROYED) {
                            com.applovin.impl.sdk.o.h(((com.applovin.impl.mediation.ads.a) this).tag, "No operations are allowed on a destroyed instance");
                        } else if (com.applovin.impl.sdk.o.a()) {
                            ((com.applovin.impl.mediation.ads.a) this).logger.b(((com.applovin.impl.mediation.ads.a) this).tag, "Unknown state: " + this.g);
                        }
                        z = false;
                    }
                }
            }
            if (z) {
                if (com.applovin.impl.sdk.o.a()) {
                    ((com.applovin.impl.mediation.ads.a) this).logger.a(((com.applovin.impl.mediation.ads.a) this).tag, "Transitioning from " + this.g + " to " + cVar + "...");
                }
                this.g = cVar;
            } else if (com.applovin.impl.sdk.o.a()) {
                ((com.applovin.impl.mediation.ads.a) this).logger.k(((com.applovin.impl.mediation.ads.a) this).tag, "Not allowed to transition from " + this.g + " to " + cVar);
            }
        }
        if (z) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(MaxAd maxAd) {
        ((com.applovin.impl.mediation.ads.a) this).sdk.f().a((t2) maxAd);
        this.d.a();
        a();
        ((com.applovin.impl.mediation.ads.a) this).sdk.a0().a((q2) maxAd);
    }
}
