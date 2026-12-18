package com.ironsource;

import android.app.Activity;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class in extends p7<p2> implements NativeAdListener {
    private AdapterNativeAdData r;
    private AdapterNativeAdViewBinder s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public in(xp xpVar, k1 k1Var, BaseAdAdapter<?, AdapterAdListener> baseAdAdapter, Placement placement, l5 l5Var, p2 p2Var) {
        super(xpVar, k1Var, baseAdAdapter, new a3(k1Var.g(), k1Var.g().getNativeAdSettings(), IronSource.AD_UNIT.NATIVE_AD), l5Var, p2Var);
        wh.p.g(xpVar, "threadInterface");
        wh.p.g(k1Var, "adSmashData");
        wh.p.g(l5Var, "item");
        this.g = placement;
    }

    private final void J() {
        kv kvVar;
        IronLog.INTERNAL.verbose(d());
        if (y()) {
            super.onAdOpened();
            return;
        }
        if (this.e != p7.h.FAILED) {
            wh.v vVar = wh.v.a;
            String str = String.format("unexpected onAdOpened for %s, state - %s", Arrays.copyOf(new Object[]{k(), this.e}, 2));
            wh.p.f(str, "format(format, *args)");
            c2 c2Var = this.d;
            if (c2Var == null || (kvVar = c2Var.k) == null) {
                return;
            }
            kvVar.p(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(in inVar) {
        wh.p.g(inVar, "this$0");
        inVar.J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(in inVar, AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder adapterNativeAdViewBinder) {
        wh.p.g(inVar, "this$0");
        wh.p.g(adapterNativeAdData, "$adapterNativeAdData");
        wh.p.g(adapterNativeAdViewBinder, "$nativeAdViewBinder");
        inVar.a(adapterNativeAdData, adapterNativeAdViewBinder);
    }

    private final void a(AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder adapterNativeAdViewBinder) {
        this.r = adapterNativeAdData;
        this.s = adapterNativeAdViewBinder;
        super.onAdLoadSuccess();
    }

    @Override // com.ironsource.p7
    public void G() {
        kv kvVar;
        if (!(this.c instanceof AdapterNativeAdInterface)) {
            IronLog.INTERNAL.error(a("adapter not instance of AdapterNativeAdInterface"));
            return;
        }
        if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
            IronLog.INTERNAL.error(a("activity must not be null"));
            c2 c2Var = this.d;
            if (c2Var == null || (kvVar = c2Var.k) == null) {
                return;
            }
            kvVar.g("activity must not be null");
            return;
        }
        Object obj = this.c;
        wh.p.e(obj, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface<com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener>");
        AdData adData = this.k;
        wh.p.f(adData, "mCurrentAdData");
        Activity currentActiveActivity = ContextProvider.getInstance().getCurrentActiveActivity();
        wh.p.f(currentActiveActivity, "getInstance().currentActiveActivity");
        ((AdapterNativeAdInterface) obj).loadAd(adData, currentActiveActivity, this);
    }

    public final void P() {
        kv kvVar;
        dm dmVar;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(k());
        a(p7.h.NONE);
        Object obj = this.c;
        if (obj == null) {
            ironLog.warning("mAdapter == null");
            return;
        }
        try {
            if (obj instanceof AdapterNativeAdInterface) {
                wh.p.e(obj, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface<*>");
                AdData adData = this.k;
                wh.p.f(adData, "mCurrentAdData");
                ((AdapterNativeAdInterface) obj).destroyAd(adData);
            } else {
                ironLog.error(a("adapter not instance of AdapterNativeAdInterface"));
            }
        } catch (Throwable th) {
            n9.d().a(th);
            String str = "destroyNativeAd - exception = " + th.getLocalizedMessage();
            IronLog.INTERNAL.error(a(str));
            c2 c2Var = this.d;
            if (c2Var != null && (kvVar = c2Var.k) != null) {
                kvVar.g(str);
            }
        }
        c2 c2Var2 = this.d;
        if (c2Var2 == null || (dmVar = c2Var2.g) == null) {
            return;
        }
        Integer numR = r();
        wh.p.f(numR, "sessionDepth");
        dmVar.a(numR.intValue());
    }

    public final AdapterNativeAdData Q() {
        return this.r;
    }

    public final AdapterNativeAdViewBinder R() {
        return this.s;
    }

    @Override // com.ironsource.p7
    public Map<String, Object> a(z1 z1Var) {
        wh.p.g(z1Var, "event");
        Map<String, Object> mapA = super.a(z1Var);
        if (this.g != null) {
            wh.p.f(mapA, vi.a);
            mapA.put("placement", j());
        }
        wh.p.f(mapA, vi.a);
        return mapA;
    }

    public void onAdLoadSuccess(final AdapterNativeAdData adapterNativeAdData, final AdapterNativeAdViewBinder adapterNativeAdViewBinder) {
        wh.p.g(adapterNativeAdData, "adapterNativeAdData");
        wh.p.g(adapterNativeAdViewBinder, "nativeAdViewBinder");
        if (u().c()) {
            u().a(new Runnable() { // from class: com.ironsource.fz
                @Override // java.lang.Runnable
                public final void run() {
                    in.a(this.a, adapterNativeAdData, adapterNativeAdViewBinder);
                }
            });
        } else {
            a(adapterNativeAdData, adapterNativeAdViewBinder);
        }
    }

    @Override // com.ironsource.p7
    public void onAdOpened() {
        if (u().c()) {
            u().a(new Runnable() { // from class: com.ironsource.gz
                @Override // java.lang.Runnable
                public final void run() {
                    in.a(this.a);
                }
            });
        } else {
            J();
        }
    }
}
