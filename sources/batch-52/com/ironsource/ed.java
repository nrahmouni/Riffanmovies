package com.ironsource;

import android.app.Activity;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.InterstitialAdListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.RewardedVideoAdListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ed extends z implements InterstitialAdListener, RewardedVideoAdListener, AdapterAdRewardListener {
    private WeakReference<fd> w;
    private fb x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed(u2 u2Var, a0 a0Var, g0 g0Var, fd fdVar) {
        super(u2Var, a0Var, g0Var, fdVar);
        wh.p.g(u2Var, "adTools");
        wh.p.g(a0Var, "instanceData");
        wh.p.g(g0Var, "adInstancePayload");
        wh.p.g(fdVar, "listener");
        this.w = new WeakReference<>(fdVar);
    }

    private final void H() {
        this.x = new fb();
        IronLog.INTERNAL.verbose(z.a(this, null, 1, null));
        f().e().a().a(k(), "");
        fd fdVar = this.w.get();
        if (fdVar != null) {
            fdVar.b(this);
        }
        c();
    }

    private final void I() {
        IronLog.INTERNAL.verbose(z.a(this, null, 1, null));
        f().e().a().d(k());
    }

    private final void J() {
        HashMap map = new HashMap();
        Map mapK = f().k();
        if (mapK != null) {
            for (String str : mapK.keySet()) {
                map.put("custom_" + str, mapK.get(str));
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strA = f().a(jCurrentTimeMillis, o());
        long jA = fb.a(this.x);
        LevelPlayReward levelPlayRewardA = qm.r.d().p().a(k(), m().i().b().c());
        if (levelPlayRewardA == null) {
            levelPlayRewardA = ia.a.a();
        }
        LevelPlayReward levelPlayReward = levelPlayRewardA;
        f().e().a().a(k(), levelPlayReward.getName(), levelPlayReward.getAmount(), jCurrentTimeMillis, strA, jA, map, f().j());
        fd fdVar = this.w.get();
        if (fdVar != null) {
            fdVar.a(this, levelPlayReward);
        }
    }

    private final void K() {
        IronLog.INTERNAL.verbose(z.a(this, null, 1, null));
        f().e().a().l(k());
        fd fdVar = this.w.get();
        if (fdVar != null) {
            fdVar.a(this);
        }
    }

    private final void L() {
        IronLog.INTERNAL.verbose(z.a(this, null, 1, null));
        f().e().a().i(k());
    }

    private final void M() {
        IronLog.INTERNAL.verbose(z.a(this, null, 1, null));
        f().e().a().k(k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(ed edVar) {
        wh.p.g(edVar, "this$0");
        edVar.H();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(ed edVar, int i, String str) {
        wh.p.g(edVar, "this$0");
        edVar.b(i, str);
    }

    private final void b(int i, String str) {
        IronLog.INTERNAL.verbose(a("error = " + i + ", " + str));
        f().e().a().a(k(), i, str, "");
        a(o1.a.d);
        IronSourceError ironSourceError = new IronSourceError(i, str);
        fd fdVar = this.w.get();
        if (fdVar != null) {
            fdVar.a(this, ironSourceError);
        }
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(ed edVar) {
        wh.p.g(edVar, "this$0");
        edVar.I();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(ed edVar) {
        wh.p.g(edVar, "this$0");
        edVar.J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(ed edVar) {
        wh.p.g(edVar, "this$0");
        edVar.K();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(ed edVar) {
        wh.p.g(edVar, "this$0");
        edVar.L();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(ed edVar) {
        wh.p.g(edVar, "this$0");
        edVar.M();
    }

    public final void a(Activity activity) {
        wh.p.g(activity, "activity");
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("placementName = " + k()));
        try {
            f().e().a().a(activity, k());
            if (g() instanceof AdapterAdFullScreenInterface) {
                Object objG = g();
                wh.p.e(objG, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface<com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener>");
                ((AdapterAdFullScreenInterface) objG).showAd(i(), this);
            } else {
                ironLog.error(a("showAd - adapter not instance of AdapterAdFullScreenInterface"));
                f().e().h().g("showAd - adapter not instance of AdapterAdFullScreenInterface");
            }
        } catch (Throwable th) {
            n9.d().a(th);
            String str = "showAd - exception = " + th.getMessage();
            IronLog.INTERNAL.error(a(str));
            f().e().h().g(str);
            b(y1.h(m().h()), str);
        }
    }

    public void a(i0 i0Var) {
        wh.p.g(i0Var, "adInstancePresenter");
        i0Var.a(this);
    }

    public void c() {
        if (qm.r.d().d().d()) {
            if (!(g() instanceof AdapterAdFullScreenInterface)) {
                IronLog.INTERNAL.error(a("adapter not instance of AdapterAdFullScreenInterface"));
                return;
            }
            Object objG = g();
            wh.p.e(objG, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface<*>");
            ((AdapterAdFullScreenInterface) objG).disposeAd(m().g());
        }
    }

    public void onAdClosed() {
        a(new zx(this));
    }

    public void onAdEnded() {
        a(new ey(this));
    }

    public void onAdRewarded() {
        a(new Runnable() { // from class: com.ironsource.cy
            @Override // java.lang.Runnable
            public final void run() {
                ed.c(this.a);
            }
        });
    }

    public void onAdShowFailed(int i, String str) {
        a(new fy(this, i, str));
    }

    public void onAdShowSuccess() {
        a(new Runnable() { // from class: com.ironsource.ay
            @Override // java.lang.Runnable
            public final void run() {
                ed.d(this.a);
            }
        });
    }

    public void onAdStarted() {
        a(new Runnable() { // from class: com.ironsource.dy
            @Override // java.lang.Runnable
            public final void run() {
                ed.e(this.a);
            }
        });
    }

    public void onAdVisible() {
        a(new gy(this));
    }

    public void z() {
        if (!(g() instanceof AdapterAdFullScreenInterface)) {
            IronLog.INTERNAL.error(a("adapter not instance of AdapterAdFullScreenInterface"));
            return;
        }
        Object objG = g();
        wh.p.e(objG, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface<com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener>");
        ((AdapterAdFullScreenInterface) objG).loadAd(m().g(), ContextProvider.getInstance().getCurrentActiveActivity(), this);
    }
}
