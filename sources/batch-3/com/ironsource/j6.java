package com.ironsource;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBindAdViewInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.BannerAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class j6 extends p7<q1> implements BannerAdListener {
    public static final String t = "bannerLayout";
    public static final String u = "bannerSize";
    private final IronSourceBannerLayout r;
    private final boolean s;

    public class a extends lr {
        public final /* synthetic */ View a;
        public final /* synthetic */ FrameLayout.LayoutParams b;

        public a(View view, FrameLayout.LayoutParams layoutParams) {
            this.a = view;
            this.b = layoutParams;
        }

        public void a() {
            j6.this.a(this.a, this.b);
        }
    }

    public class b extends lr {
        public b() {
        }

        public void a() {
            j6.this.J();
        }
    }

    public j6(xp xpVar, k1 k1Var, BaseAdAdapter<?, AdapterAdViewListener> baseAdAdapter, IronSourceBannerLayout ironSourceBannerLayout, Placement placement, boolean z, l5 l5Var, q1 q1Var) {
        super(xpVar, k1Var, baseAdAdapter, new a3(k1Var.g(), k1Var.g().getBannerSettings(), IronSource.AD_UNIT.BANNER), l5Var, q1Var);
        this.r = ironSourceBannerLayout;
        ((p7) this).g = placement;
        this.s = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(d());
        if (y()) {
            super.onAdOpened();
        } else {
            if (((p7) this).e == p7.h.g) {
                return;
            }
            ironLog.error(String.format("unexpected onAdOpened for %s, state - %s", k(), ((p7) this).e));
            if (((p7) this).d != null) {
                ((p7) this).d.k.p(String.format("unexpected onAdOpened, state - %s", ((p7) this).e));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view, FrameLayout.LayoutParams layoutParams) {
        p2 p2Var;
        super.onAdLoadSuccess();
        if (!y() || (p2Var = ((p7) this).b) == null) {
            return;
        }
        ((q1) p2Var).a(this, view, layoutParams);
    }

    public void G() {
        Object obj = ((p7) this).c;
        if (obj instanceof AdapterBannerInterface) {
            ((AdapterBannerInterface) obj).loadAd(((p7) this).k, ContextProvider.getInstance().getCurrentActiveActivity(), this.r.getSize(), this);
        } else {
            IronLog.INTERNAL.error(a("adapter not instance of AdapterBannerInterface"));
        }
    }

    public boolean O() {
        return false;
    }

    public void P() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(k());
        a(p7.h.a);
        Object obj = ((p7) this).c;
        if (obj == null) {
            ironLog.warning("mAdapter == null");
            return;
        }
        try {
            if (obj instanceof AdapterBannerInterface) {
                ((AdapterBannerInterface) obj).destroyAd(((p7) this).k);
            } else {
                ironLog.error(a("adapter not instance of AdapterBannerInterface"));
            }
        } catch (Throwable th) {
            n9.d().a(th);
            String str = "destroyBanner - exception = " + th.getLocalizedMessage() + " state = " + ((p7) this).e;
            IronLog.INTERNAL.error(a(str));
            c2 c2Var = ((p7) this).d;
            if (c2Var != null) {
                c2Var.k.g(str);
            }
        }
        c2 c2Var2 = ((p7) this).d;
        if (c2Var2 != null) {
            c2Var2.g.a(r().intValue());
        }
    }

    public void Q() {
        Object obj = ((p7) this).c;
        if (obj instanceof AdapterBindAdViewInterface) {
            ((AdapterBindAdViewInterface) obj).onAdViewBound(((p7) this).k);
        }
    }

    public void R() {
        Object obj = ((p7) this).c;
        if (obj instanceof AdapterBindAdViewInterface) {
            ((AdapterBindAdViewInterface) obj).onAdViewWillBind(((p7) this).k);
        }
    }

    public AdData a(String str, Map<String, Object> map) {
        return new AdData(str, q(), a(map));
    }

    public Map<String, Object> a(z1 z1Var) {
        Map<String, Object> mapA = super.a(z1Var);
        IronSourceBannerLayout ironSourceBannerLayout = this.r;
        if (ironSourceBannerLayout != null && !ironSourceBannerLayout.isDestroyed()) {
            com.ironsource.mediationsdk.l.a(mapA, this.r.getSize());
        }
        if (((p7) this).g != null) {
            mapA.put("placement", j());
        }
        return mapA;
    }

    public Map<String, Object> a(Map<String, Object> map) {
        Map<String, Object> mapA = super.a(map);
        k1 k1Var = ((p7) this).a;
        if (k1Var != null && this.r != null && TextUtils.isEmpty(k1Var.g().getCustomNetwork())) {
            mapA.put(t, this.r);
        }
        return mapA;
    }

    public void onAdLeftApplication() {
        c2 c2Var;
        Placement placement = ((p7) this).g;
        if (placement != null && (c2Var = ((p7) this).d) != null) {
            c2Var.j.f(placement.getPlacementName());
        }
        p2 p2Var = ((p7) this).b;
        if (p2Var != null) {
            ((q1) p2Var).d(this);
        }
    }

    public void onAdLoadSuccess(View view, FrameLayout.LayoutParams layoutParams) {
        if (u().c()) {
            u().a(new a(view, layoutParams));
        } else {
            a(view, layoutParams);
        }
    }

    public void onAdOpened() {
        if (u().c()) {
            u().a(new b());
        } else {
            J();
        }
    }

    public void onAdScreenDismissed() {
        c2 c2Var;
        Placement placement = ((p7) this).g;
        if (placement != null && (c2Var = ((p7) this).d) != null) {
            c2Var.j.c(placement.getPlacementName());
        }
        p2 p2Var = ((p7) this).b;
        if (p2Var != null) {
            ((q1) p2Var).c(this);
        }
    }

    public void onAdScreenPresented() {
        c2 c2Var;
        Placement placement = ((p7) this).g;
        if (placement != null && (c2Var = ((p7) this).d) != null) {
            c2Var.j.h(placement.getPlacementName());
        }
        p2 p2Var = ((p7) this).b;
        if (p2Var != null) {
            ((q1) p2Var).a(this);
        }
    }

    public boolean v() {
        return this.s;
    }
}
