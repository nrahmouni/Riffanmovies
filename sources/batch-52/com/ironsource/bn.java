package com.ironsource;

import android.app.Activity;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronLog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class bn extends z implements NativeAdListener {
    private AdapterNativeAdData w;
    private AdapterNativeAdViewBinder x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn(u2 u2Var, a0 a0Var, g0 g0Var, d0 d0Var) {
        super(u2Var, a0Var, g0Var, d0Var);
        wh.p.g(u2Var, "adTools");
        wh.p.g(a0Var, "instanceData");
        wh.p.g(g0Var, "adInstancePayload");
        wh.p.g(d0Var, "listener");
    }

    public final AdapterNativeAdData H() {
        return this.w;
    }

    public final AdapterNativeAdViewBinder I() {
        return this.x;
    }

    public void a(i0 i0Var) {
        wh.p.g(i0Var, "adInstancePresenter");
        i0Var.a(this);
    }

    public final void a(um umVar) {
        wh.p.g(umVar, "nativeAdBinder");
        umVar.a(this.w);
        umVar.a(this.x);
    }

    public void b() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(p());
        if (g() == null) {
            ironLog.warning("adapter == null");
            return;
        }
        try {
            if (g() instanceof AdapterNativeAdInterface) {
                Object objG = g();
                wh.p.e(objG, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface<*>");
                ((AdapterNativeAdInterface) objG).destroyAd(i());
            } else {
                ironLog.error(a("adapter not instance of AdapterNativeAdInterface"));
            }
        } catch (Throwable th) {
            n9.d().a(th);
            String str = "destroyNativeAd - exception = " + th.getLocalizedMessage();
            IronLog.INTERNAL.error(a(str));
            f().e().h().g(str);
        }
        super.b();
    }

    public void onAdLoadSuccess(AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder adapterNativeAdViewBinder) {
        wh.p.g(adapterNativeAdData, "adapterNativeAdData");
        wh.p.g(adapterNativeAdViewBinder, "nativeAdViewBinder");
        this.w = adapterNativeAdData;
        this.x = adapterNativeAdViewBinder;
        super.onAdLoadSuccess();
    }

    public void z() {
        if (!(g() instanceof AdapterNativeAdInterface)) {
            IronLog.INTERNAL.error(a("adapter not instance of AdapterNativeAdInterface"));
            return;
        }
        AdData adDataI = i();
        if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
            IronLog.INTERNAL.error(a("activity must not be null"));
            f().e().h().g("activity must not be null");
            return;
        }
        Object objG = g();
        wh.p.e(objG, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface<com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener>");
        Activity currentActiveActivity = ContextProvider.getInstance().getCurrentActiveActivity();
        wh.p.f(currentActiveActivity, "getInstance().currentActiveActivity");
        ((AdapterNativeAdInterface) objG).loadAd(adDataI, currentActiveActivity, this);
    }
}
