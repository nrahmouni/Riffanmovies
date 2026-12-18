package com.ironsource;

import android.content.Context;
import android.os.Bundle;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mgs.carparking.dbtable.VideoDownloadEntity;
import com.unity3d.ironsourceads.AdSize;
import com.unity3d.ironsourceads.banner.BannerAdRequest;
import com.unity3d.ironsourceads.banner.BannerAdView;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Result;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b7 implements fm, z5 {
    private final BannerAdRequest a;
    private final AdSize b;
    private final k5 c;
    private final gm d;
    private final zn e;
    private final o3 f;
    private final s0<BannerAdView> g;
    private final c6 h;
    private final cv.c i;
    private final Executor j;
    private fb k;
    private cv l;
    private u4 m;
    private boolean n;

    public static final class a implements cv.a {
        public a() {
        }

        public void a() {
            b7.this.a(tb.a.s());
        }
    }

    public b7(BannerAdRequest bannerAdRequest, AdSize adSize, k5 k5Var, gm gmVar, zn znVar, o3 o3Var, s0<BannerAdView> s0Var, c6 c6Var, cv.c cVar, Executor executor) {
        wh.p.g(bannerAdRequest, "adRequest");
        wh.p.g(adSize, VideoDownloadEntity.SIZE);
        wh.p.g(k5Var, "auctionResponseFetcher");
        wh.p.g(gmVar, "loadTaskConfig");
        wh.p.g(znVar, "networkLoadApi");
        wh.p.g(o3Var, "analytics");
        wh.p.g(s0Var, "adLoadTaskListener");
        wh.p.g(c6Var, "adLayoutFactory");
        wh.p.g(cVar, "timerFactory");
        wh.p.g(executor, "taskFinishedExecutor");
        this.a = bannerAdRequest;
        this.b = adSize;
        this.c = k5Var;
        this.d = gmVar;
        this.e = znVar;
        this.f = o3Var;
        this.g = s0Var;
        this.h = c6Var;
        this.i = cVar;
        this.j = executor;
    }

    public /* synthetic */ b7(BannerAdRequest bannerAdRequest, AdSize adSize, k5 k5Var, gm gmVar, zn znVar, o3 o3Var, s0 s0Var, c6 c6Var, cv.c cVar, Executor executor, int i, wh.i iVar) {
        this(bannerAdRequest, adSize, k5Var, gmVar, znVar, o3Var, s0Var, c6Var, (i & 256) != 0 ? new cv.d() : cVar, (i & 512) != 0 ? lg.a.c() : executor);
    }

    private final void a(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        Map mapA = nc.a.a(bundle);
        for (String str : mapA.keySet()) {
            String strValueOf = String.valueOf(mapA.get(str));
            h3.c.a.a(new k3.l(str + '=' + strValueOf)).a(this.f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(b7 b7Var, IronSourceError ironSourceError) {
        wh.p.g(b7Var, "this$0");
        wh.p.g(ironSourceError, "$error");
        if (b7Var.n) {
            return;
        }
        b7Var.n = true;
        cv cvVar = b7Var.l;
        if (cvVar != null) {
            cvVar.cancel();
        }
        h3.c.a aVar = h3.c.a;
        k3.j jVar = new k3.j(ironSourceError.getErrorCode());
        k3.k kVar = new k3.k(ironSourceError.getErrorMessage());
        fb fbVar = b7Var.k;
        if (fbVar == null) {
            wh.p.y("taskStartedTime");
            fbVar = null;
        }
        aVar.a(jVar, kVar, new k3.f(fb.a(fbVar))).a(b7Var.f);
        u4 u4Var = b7Var.m;
        if (u4Var != null) {
            u4Var.a("onBannerLoadFail");
        }
        b7Var.g.onAdLoadFailed(ironSourceError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(b7 b7Var, vj vjVar, zg zgVar) {
        wh.p.g(b7Var, "this$0");
        wh.p.g(vjVar, "$adInstance");
        wh.p.g(zgVar, "$adContainer");
        if (b7Var.n) {
            return;
        }
        b7Var.n = true;
        cv cvVar = b7Var.l;
        if (cvVar != null) {
            cvVar.cancel();
        }
        fb fbVar = b7Var.k;
        if (fbVar == null) {
            wh.p.y("taskStartedTime");
            fbVar = null;
        }
        h3.c.a.a(new k3.f(fb.a(fbVar))).a(b7Var.f);
        u4 u4Var = b7Var.m;
        if (u4Var != null) {
            u4Var.b("onBannerLoadSuccess");
        }
        c6 c6Var = b7Var.h;
        u4 u4Var2 = b7Var.m;
        wh.p.d(u4Var2);
        b7Var.g.a(c6Var.a(vjVar, zgVar, u4Var2));
    }

    public final void a(IronSourceError ironSourceError) {
        wh.p.g(ironSourceError, "error");
        this.j.execute(new yw(this, ironSourceError));
    }

    public void onBannerLoadFail(String str) {
        wh.p.g(str, "description");
        a(tb.a.c(str));
    }

    public void onBannerLoadSuccess(vj vjVar, zg zgVar) {
        wh.p.g(vjVar, "adInstance");
        wh.p.g(zgVar, "adContainer");
        this.j.execute(new xw(this, vjVar, zgVar));
    }

    public void start() {
        this.k = new fb();
        this.f.a(new l3[]{new k3.s(this.d.f()), new k3.n(this.d.g().b()), new k3.c(this.b), new k3.b(this.a.getAdId$mediationsdk_release())});
        h3.c.a.a().a(this.f);
        a(this.a.getExtraParams());
        long jH = this.d.h();
        cv.c cVar = this.i;
        cv.b bVar = new cv.b();
        bVar.b(jH);
        ih.s sVar = ih.s.a;
        cv cvVarA = cVar.a(bVar);
        this.l = cvVarA;
        if (cvVarA != null) {
            cvVarA.a(new a());
        }
        Object objA = this.c.a();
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
            o3Var.a(new l3[]{new k3.d(strB)});
        }
        JSONObject jSONObjectF = h5Var.f();
        if (jSONObjectF != null) {
            o3Var.a(new l3[]{new k3.m(jSONObjectF)});
        }
        String strA = h5Var.a();
        if (strA != null) {
            o3Var.a(new l3[]{new k3.g(strA)});
        }
        aj ajVarG = this.d.g();
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        xg xgVar = new xg(AdapterUtils.dpToPixels(applicationContext, this.b.getWidth()), AdapterUtils.dpToPixels(applicationContext, this.b.getHeight()), this.b.getSizeDescription());
        oo ooVar = new oo();
        ooVar.a(this);
        vj vjVarA = new wj(this.a.getProviderName$mediationsdk_release().value(), ooVar).a(ajVarG.b(aj.d)).a(xgVar).b(this.d.i()).a(this.a.getAdId$mediationsdk_release()).a(kotlin.collections.a.o(new sn().a(), nc.a.a(this.a.getExtraParams()))).a();
        bo boVar = new bo(h5Var, this.d.j());
        this.m = new u4(new zi(this.a.getInstanceId(), ajVarG.b(), h5Var.a()), new com.ironsource.mediationsdk.d(), h5Var.c());
        h3.d.a.c().a(this.f);
        zn znVar = this.e;
        wh.p.f(vjVarA, "adInstance");
        znVar.a(vjVarA, boVar);
    }
}
