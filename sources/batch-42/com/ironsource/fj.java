package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.interstitial.InterstitialAdInfo;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class fj implements zc {
    private vj a;
    private z0 b;
    private v4 c;
    private o3 d;
    private qn e;
    private zu f;
    private ei g;
    private ei.a h;
    private final Map<String, fj> i;
    private InterstitialAdInfo j;
    private gj k;

    public fj(vj vjVar, z0 z0Var, v4 v4Var, o3 o3Var, qn qnVar, zu zuVar, ei eiVar, ei.a aVar, Map<String, fj> map) {
        wh.p.g(vjVar, "adInstance");
        wh.p.g(z0Var, "adNetworkShow");
        wh.p.g(v4Var, "auctionDataReporter");
        wh.p.g(o3Var, "analytics");
        wh.p.g(qnVar, "networkDestroyAPI");
        wh.p.g(zuVar, "threadManager");
        wh.p.g(eiVar, "sessionDepthService");
        wh.p.g(aVar, "sessionDepthServiceEditor");
        wh.p.g(map, "retainer");
        this.a = vjVar;
        this.b = z0Var;
        this.c = v4Var;
        this.d = o3Var;
        this.e = qnVar;
        this.f = zuVar;
        this.g = eiVar;
        this.h = aVar;
        this.i = map;
        String strF = vjVar.f();
        wh.p.f(strF, "adInstance.instanceId");
        String strE = this.a.e();
        wh.p.f(strE, "adInstance.id");
        this.j = new InterstitialAdInfo(strF, strE);
        xc xcVar = new xc();
        this.a.a(xcVar);
        xcVar.a(this);
    }

    public /* synthetic */ fj(vj vjVar, z0 z0Var, v4 v4Var, o3 o3Var, qn qnVar, zu zuVar, ei eiVar, ei.a aVar, Map map, int i, wh.i iVar) {
        this(vjVar, z0Var, v4Var, o3Var, (i & 16) != 0 ? new rn() : qnVar, (i & 32) != 0 ? lg.a : zuVar, (i & 64) != 0 ? qm.r.d().k() : eiVar, (i & 128) != 0 ? qm.r.a().e() : aVar, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(fj fjVar) {
        wh.p.g(fjVar, "this$0");
        h3.d.a.b().a(fjVar.d);
        fjVar.e.a(fjVar.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(fj fjVar, IronSourceError ironSourceError) {
        wh.p.g(fjVar, "this$0");
        wh.p.g(ironSourceError, "$error");
        gj gjVar = fjVar.k;
        if (gjVar != null) {
            gjVar.onAdInstanceDidFailedToShow(ironSourceError);
        }
    }

    private final void a(final IronSourceError ironSourceError) {
        this.i.remove(this.j.getAdId());
        h3.a.a.a(new k3.j(ironSourceError.getErrorCode()), new k3.k(ironSourceError.getErrorMessage())).a(this.d);
        this.f.a(new Runnable() { // from class: com.ironsource.jy
            @Override // java.lang.Runnable
            public final void run() {
                fj.a(this.a, ironSourceError);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(fj fjVar) {
        wh.p.g(fjVar, "this$0");
        gj gjVar = fjVar.k;
        if (gjVar != null) {
            gjVar.onAdInstanceDidClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(fj fjVar) {
        wh.p.g(fjVar, "this$0");
        gj gjVar = fjVar.k;
        if (gjVar != null) {
            gjVar.onAdInstanceDidDismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(fj fjVar) {
        wh.p.g(fjVar, "this$0");
        gj gjVar = fjVar.k;
        if (gjVar != null) {
            gjVar.onAdInstanceDidShow();
        }
    }

    public final void a() {
        zu.a(this.f, new Runnable() { // from class: com.ironsource.hy
            @Override // java.lang.Runnable
            public final void run() {
                fj.a(this.a);
            }
        }, 0L, 2, null);
    }

    public final void a(Activity activity) {
        wh.p.g(activity, "activity");
        this.i.put(this.j.getAdId(), this);
        if (!this.b.a(this.a)) {
            a(tb.a.t());
        } else {
            h3.a.a.d(new l3[0]).a(this.d);
            this.b.a(activity, this.a);
        }
    }

    public final void a(gj gjVar) {
        this.k = gjVar;
    }

    public final void a(InterstitialAdInfo interstitialAdInfo) {
        wh.p.g(interstitialAdInfo, "<set-?>");
        this.j = interstitialAdInfo;
    }

    public void a(String str) {
        a(tb.a.c(new IronSourceError(0, str)));
    }

    public final InterstitialAdInfo b() {
        return this.j;
    }

    public final gj c() {
        return this.k;
    }

    public final boolean d() {
        boolean zA = this.b.a(this.a);
        h3.a.a.a(zA).a(this.d);
        return zA;
    }

    public final void finalize() {
        a();
    }

    public void onAdInstanceDidBecomeVisible() {
        h3.a.a.f(new l3[0]).a(this.d);
    }

    public void onAdInstanceDidClick() {
        h3.a.a.a().a(this.d);
        this.f.a(new Runnable() { // from class: com.ironsource.iy
            @Override // java.lang.Runnable
            public final void run() {
                fj.b(this.a);
            }
        });
    }

    public void onAdInstanceDidDismiss() {
        this.i.remove(this.j.getAdId());
        h3.a.a.a(new l3[0]).a(this.d);
        this.f.a(new Runnable() { // from class: com.ironsource.ky
            @Override // java.lang.Runnable
            public final void run() {
                fj.c(this.a);
            }
        });
    }

    public void onAdInstanceDidReward(String str, int i) {
    }

    public void onAdInstanceDidShow() {
        ei eiVar = this.g;
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
        h3.a.a.b(new l3[]{new k3.w(eiVar.a(ad_unit))}).a(this.d);
        this.h.b(ad_unit);
        this.c.c("onAdInstanceDidShow");
        this.f.a(new Runnable() { // from class: com.ironsource.ly
            @Override // java.lang.Runnable
            public final void run() {
                fj.d(this.a);
            }
        });
    }
}
