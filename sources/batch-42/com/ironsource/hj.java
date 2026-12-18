package com.ironsource;

import android.os.Bundle;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.interstitial.InterstitialAd;
import com.unity3d.ironsourceads.interstitial.InterstitialAdRequest;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Result;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class hj implements fm, yc {
    private final InterstitialAdRequest a;
    private final gm b;
    private final s0<InterstitialAd> c;
    private final k5 d;
    private final zn e;
    private final o3 f;
    private final b1<InterstitialAd> g;
    private final cv.c h;
    private final Executor i;
    private fb j;
    private cv k;
    private u4 l;
    private boolean m;

    public static final class a implements cv.a {
        public a() {
        }

        public void a() {
            hj.this.a(tb.a.s());
        }
    }

    public hj(InterstitialAdRequest interstitialAdRequest, gm gmVar, s0<InterstitialAd> s0Var, k5 k5Var, zn znVar, o3 o3Var, b1<InterstitialAd> b1Var, cv.c cVar, Executor executor) {
        wh.p.g(interstitialAdRequest, "adRequest");
        wh.p.g(gmVar, "loadTaskConfig");
        wh.p.g(s0Var, "adLoadTaskListener");
        wh.p.g(k5Var, "auctionResponseFetcher");
        wh.p.g(znVar, "networkLoadApi");
        wh.p.g(o3Var, "analytics");
        wh.p.g(b1Var, "adObjectFactory");
        wh.p.g(cVar, "timerFactory");
        wh.p.g(executor, "taskFinishedExecutor");
        this.a = interstitialAdRequest;
        this.b = gmVar;
        this.c = s0Var;
        this.d = k5Var;
        this.e = znVar;
        this.f = o3Var;
        this.g = b1Var;
        this.h = cVar;
        this.i = executor;
    }

    public /* synthetic */ hj(InterstitialAdRequest interstitialAdRequest, gm gmVar, s0 s0Var, k5 k5Var, zn znVar, o3 o3Var, b1 b1Var, cv.c cVar, Executor executor, int i, wh.i iVar) {
        this(interstitialAdRequest, gmVar, s0Var, k5Var, znVar, o3Var, b1Var, (i & 128) != 0 ? new cv.d() : cVar, (i & 256) != 0 ? lg.a.c() : executor);
    }

    private final void a(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        Map<String, String> mapA = nc.a.a(bundle);
        for (String str : mapA.keySet()) {
            String strValueOf = String.valueOf(mapA.get(str));
            h3.c.a.a(new k3.l(str + '=' + strValueOf)).a(this.f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(hj hjVar, IronSourceError ironSourceError) {
        wh.p.g(hjVar, "this$0");
        wh.p.g(ironSourceError, "$error");
        if (hjVar.m) {
            return;
        }
        hjVar.m = true;
        cv cvVar = hjVar.k;
        if (cvVar != null) {
            cvVar.cancel();
        }
        h3.c.a aVar = h3.c.a;
        k3.j jVar = new k3.j(ironSourceError.getErrorCode());
        k3.k kVar = new k3.k(ironSourceError.getErrorMessage());
        fb fbVar = hjVar.j;
        if (fbVar == null) {
            wh.p.y("taskStartedTime");
            fbVar = null;
        }
        aVar.a(jVar, kVar, new k3.f(fb.a(fbVar))).a(hjVar.f);
        u4 u4Var = hjVar.l;
        if (u4Var != null) {
            u4Var.a("onAdInstanceDidFailToLoad");
        }
        hjVar.c.onAdLoadFailed(ironSourceError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(hj hjVar, vj vjVar) {
        wh.p.g(hjVar, "this$0");
        wh.p.g(vjVar, "$adInstance");
        if (hjVar.m) {
            return;
        }
        hjVar.m = true;
        cv cvVar = hjVar.k;
        if (cvVar != null) {
            cvVar.cancel();
        }
        fb fbVar = hjVar.j;
        if (fbVar == null) {
            wh.p.y("taskStartedTime");
            fbVar = null;
        }
        h3.c.a.a(new k3.f(fb.a(fbVar))).a(hjVar.f);
        u4 u4Var = hjVar.l;
        if (u4Var != null) {
            u4Var.b("onAdInstanceDidLoad");
        }
        b1<InterstitialAd> b1Var = hjVar.g;
        u4 u4Var2 = hjVar.l;
        wh.p.d(u4Var2);
        hjVar.c.a((InterstitialAd) b1Var.a(vjVar, u4Var2));
    }

    public final void a(final IronSourceError ironSourceError) {
        wh.p.g(ironSourceError, "error");
        this.i.execute(new Runnable() { // from class: com.ironsource.ez
            @Override // java.lang.Runnable
            public final void run() {
                hj.a(this.a, ironSourceError);
            }
        });
    }

    public void a(vj vjVar) {
        wh.p.g(vjVar, "adInstance");
        this.i.execute(new dz(this, vjVar));
    }

    public void a(String str) {
        wh.p.g(str, "description");
        a(tb.a.c(str));
    }

    @Override // com.ironsource.fm
    public void start() {
        this.j = new fb();
        this.f.a(new k3.s(this.b.f()), new k3.n(this.b.g().b()), new k3.b(this.a.getAdId$mediationsdk_release()));
        h3.c.a.a().a(this.f);
        a(this.a.getExtraParams());
        long jH = this.b.h();
        cv.c cVar = this.h;
        cv.b bVar = new cv.b();
        bVar.b(jH);
        ih.s sVar = ih.s.a;
        cv cvVarA = cVar.a(bVar);
        this.k = cvVarA;
        if (cvVarA != null) {
            cvVarA.a(new a());
        }
        Object objA = this.d.a();
        Throwable th = Result.exceptionOrNull-impl(objA);
        if (th != null) {
            wh.p.e(th, "null cannot be cast to non-null type com.unity3d.ironsourceads.internal.error.ISException");
            a(((ug) th).a());
            objA = null;
        }
        h5 h5Var = (h5) objA;
        if (h5Var == null) {
            return;
        }
        o3 o3Var = this.f;
        String strB = h5Var.b();
        if (strB != null) {
            o3Var.a(new k3.d(strB));
        }
        JSONObject jSONObjectF = h5Var.f();
        if (jSONObjectF != null) {
            o3Var.a(new k3.m(jSONObjectF));
        }
        String strA = h5Var.a();
        if (strA != null) {
            o3Var.a(new k3.g(strA));
        }
        aj ajVarG = this.b.g();
        xc xcVar = new xc();
        xcVar.a(this);
        vj vjVarA = new wj(this.a.getProviderName$mediationsdk_release().value(), xcVar).a(ajVarG.b(aj.Bidder)).b(this.b.i()).a(this.a.getAdId$mediationsdk_release()).a(kotlin.collections.a.o(new sn().a(), nc.a.a(this.a.getExtraParams()))).a();
        o3 o3Var2 = this.f;
        String strE = vjVarA.e();
        wh.p.f(strE, "adInstance.id");
        o3Var2.a(new k3.b(strE));
        bo boVar = new bo(h5Var, this.b.j());
        this.l = new u4(new zi(this.a.getInstanceId(), ajVarG.b(), h5Var.a()), new com.ironsource.mediationsdk.d(), h5Var.c());
        h3.d.a.c().a(this.f);
        zn znVar = this.e;
        wh.p.f(vjVarA, "adInstance");
        znVar.a(vjVarA, boVar);
    }
}
