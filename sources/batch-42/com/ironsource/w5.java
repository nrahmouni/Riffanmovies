package com.ironsource;

import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface;
import com.ironsource.mediationsdk.adunit.adapter.listener.BannerAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import com.unity3d.mediation.LevelPlayAdInfo;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class w5 extends z implements BannerAdListener {
    private WeakReference<y5> w;
    private View x;
    private FrameLayout.LayoutParams y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5(u2 u2Var, a0 a0Var, g0 g0Var, y5 y5Var) {
        super(u2Var, a0Var, g0Var, y5Var);
        wh.p.g(u2Var, "adTools");
        wh.p.g(a0Var, "instanceData");
        wh.p.g(g0Var, "adInstancePayload");
        wh.p.g(y5Var, "listener");
        this.w = new WeakReference<>(y5Var);
    }

    private final ISBannerSize H() {
        u2 u2VarF = f();
        u1 u1VarI = m().i();
        wh.p.e(u1VarI, "null cannot be cast to non-null type com.unity3d.mediation.internal.ads.controllers.adunits.data.BannerAdUnitData");
        return u2VarF.a(((l6) u1VarI).A().h());
    }

    private final void I() {
        Placement placementJ = j();
        if (placementJ != null) {
            f().e().a().f(placementJ.getPlacementName());
        }
        y5 y5Var = this.w.get();
        if (y5Var != null) {
            y5Var.a(this);
        }
    }

    private final void J() {
        Placement placementJ = j();
        if (placementJ != null) {
            f().e().a().c(placementJ.getPlacementName());
        }
        y5 y5Var = this.w.get();
        if (y5Var != null) {
            y5Var.b(this);
        }
    }

    private final void K() {
        Placement placementJ = j();
        if (placementJ != null) {
            f().e().a().h(placementJ.getPlacementName());
        }
        y5 y5Var = this.w.get();
        if (y5Var != null) {
            y5Var.c(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(w5 w5Var) {
        wh.p.g(w5Var, "this$0");
        w5Var.x = null;
        w5Var.y = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(w5 w5Var, View view, FrameLayout.LayoutParams layoutParams) {
        wh.p.g(w5Var, "this$0");
        wh.p.g(view, "$adView");
        wh.p.g(layoutParams, "$frameLayoutParams");
        w5Var.x = view;
        w5Var.y = layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(w5 w5Var, wv wvVar) {
        FrameLayout.LayoutParams layoutParams;
        wh.p.g(w5Var, "this$0");
        wh.p.g(wvVar, "$viewBinder");
        View view = w5Var.x;
        if (view == null || (layoutParams = w5Var.y) == null) {
            return;
        }
        wvVar.a(view, layoutParams, w5Var.f());
        IronLog.INTERNAL.verbose(m1.a(w5Var.f(), "Bind banner view", null, 2, null));
        w5Var.f().d(new c20(w5Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(w5 w5Var) {
        wh.p.g(w5Var, "this$0");
        w5Var.I();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(w5 w5Var) {
        wh.p.g(w5Var, "this$0");
        w5Var.J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(w5 w5Var) {
        wh.p.g(w5Var, "this$0");
        w5Var.K();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(w5 w5Var) {
        String placementName;
        wh.p.g(w5Var, "this$0");
        m0 m0VarA = w5Var.f().e().a();
        Placement placementJ = w5Var.j();
        if (placementJ == null || (placementName = placementJ.getPlacementName()) == null) {
            placementName = VersionInfo.MAVEN_GROUP;
        }
        m0VarA.j(placementName);
    }

    public void a(i0 i0Var) {
        wh.p.g(i0Var, "adInstancePresenter");
        i0Var.a(this);
    }

    public final void a(wv wvVar) {
        wh.p.g(wvVar, "viewBinder");
        zl.a(f(), new g20(this, wvVar), 0L, 2, null);
    }

    public void b() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(p());
        zl.a(f(), new Runnable() { // from class: com.ironsource.h20
            @Override // java.lang.Runnable
            public final void run() {
                w5.a(this.a);
            }
        }, 0L, 2, null);
        if (g() == null) {
            ironLog.warning("adapter == null");
            return;
        }
        try {
            if (g() instanceof AdapterBannerInterface) {
                Object objG = g();
                wh.p.e(objG, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface<*>");
                ((AdapterBannerInterface) objG).destroyAd(i());
            } else {
                ironLog.error(a("adapter not instance of AdapterBannerInterface"));
            }
        } catch (Throwable th) {
            n9.d().a(th);
            String str = "destroyBanner - exception = " + th.getLocalizedMessage();
            IronLog.INTERNAL.error(a(str));
            f().e().h().g(str);
        }
        super.b();
    }

    public LevelPlayAdInfo e() {
        String string = m().i().b().b().toString();
        wh.p.f(string, "instanceData.adUnitData.…roperties.adId.toString()");
        String strC = m().i().b().c();
        String string2 = m().h().toString();
        wh.p.f(string2, "instanceData.adFormat.toString()");
        ImpressionData impressionDataA = m().n().a(k());
        em emVarD = m().n().d();
        u1 u1VarI = m().i();
        wh.p.e(u1VarI, "null cannot be cast to non-null type com.unity3d.mediation.internal.ads.controllers.adunits.data.BannerAdUnitData");
        return new LevelPlayAdInfo(string, strC, string2, impressionDataA, emVarD, ((l6) u1VarI).A().h(), null, 64, null);
    }

    public void onAdLeftApplication() {
        a(new e20(this));
    }

    public void onAdLoadSuccess(View view, FrameLayout.LayoutParams layoutParams) {
        wh.p.g(view, "adView");
        wh.p.g(layoutParams, "frameLayoutParams");
        zl.a(f(), new f20(this, view, layoutParams), 0L, 2, null);
        super.onAdLoadSuccess();
    }

    public void onAdScreenDismissed() {
        a(new b20(this));
    }

    public void onAdScreenPresented() {
        a(new d20(this));
    }

    public void z() {
        if (!(g() instanceof AdapterBannerInterface)) {
            IronLog.INTERNAL.error(a("adapter not instance of AdapterBannerInterface"));
            return;
        }
        AdData adDataI = i();
        ISBannerSize iSBannerSizeH = H();
        Map adUnitData = adDataI.getAdUnitData();
        wh.p.f(adUnitData, "adData.adUnitData");
        adUnitData.put("bannerLayout", new IronSourceBannerLayout(ContextProvider.getInstance().getApplicationContext(), iSBannerSizeH));
        Object objG = g();
        wh.p.e(objG, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface<com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener>");
        ((AdapterBannerInterface) objG).loadAd(adDataI, ContextProvider.getInstance().getCurrentActiveActivity(), iSBannerSizeH, this);
    }
}
