package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.unity3d.ironsourceads.rewarded.RewardedAdInfo;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class qq implements zc {
    private vj a;
    private z0 b;
    private v4 c;
    private o3 d;
    private qn e;
    private zu f;
    private ei g;
    private ei.a h;
    private final Map<String, qq> i;
    private RewardedAdInfo j;
    private rq k;

    public qq(vj vjVar, z0 z0Var, v4 v4Var, o3 o3Var, qn qnVar, zu zuVar, ei eiVar, ei.a aVar, Map<String, qq> map) {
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
        this.j = new RewardedAdInfo(strF, strE);
        xc xcVar = new xc();
        this.a.a(xcVar);
        xcVar.a(this);
    }

    public /* synthetic */ qq(vj vjVar, z0 z0Var, v4 v4Var, o3 o3Var, qn qnVar, zu zuVar, ei eiVar, ei.a aVar, Map map, int i, wh.i iVar) {
        this(vjVar, z0Var, v4Var, o3Var, (i & 16) != 0 ? new rn() : qnVar, (i & 32) != 0 ? lg.a : zuVar, (i & 64) != 0 ? qm.r.d().k() : eiVar, (i & 128) != 0 ? qm.r.a().e() : aVar, map);
    }

    private final void a(IronSourceError ironSourceError) {
        this.i.remove(this.j.getAdId());
        h3.a.a.a(new k3.j(ironSourceError.getErrorCode()), new k3.k(ironSourceError.getErrorMessage())).a(this.d);
        this.f.a(new c10(this, ironSourceError));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(qq qqVar) {
        wh.p.g(qqVar, "this$0");
        h3.d.a.b().a(qqVar.d);
        qqVar.e.a(qqVar.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(qq qqVar, IronSourceError ironSourceError) {
        wh.p.g(qqVar, "this$0");
        wh.p.g(ironSourceError, "$error");
        rq rqVar = qqVar.k;
        if (rqVar != null) {
            rqVar.onRewardedAdFailedToShow(ironSourceError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(qq qqVar) {
        wh.p.g(qqVar, "this$0");
        rq rqVar = qqVar.k;
        if (rqVar != null) {
            rqVar.onRewardedAdClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(qq qqVar) {
        wh.p.g(qqVar, "this$0");
        rq rqVar = qqVar.k;
        if (rqVar != null) {
            rqVar.onRewardedAdDismissed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(qq qqVar) {
        wh.p.g(qqVar, "this$0");
        rq rqVar = qqVar.k;
        if (rqVar != null) {
            rqVar.onUserEarnedReward();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(qq qqVar) {
        wh.p.g(qqVar, "this$0");
        rq rqVar = qqVar.k;
        if (rqVar != null) {
            rqVar.onRewardedAdShown();
        }
    }

    public final void a() {
        zu.a(this.f, new z00(this), 0L, 2, null);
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

    public final void a(rq rqVar) {
        this.k = rqVar;
    }

    public final void a(RewardedAdInfo rewardedAdInfo) {
        wh.p.g(rewardedAdInfo, "<set-?>");
        this.j = rewardedAdInfo;
    }

    public void a(String str) {
        a(tb.a.c(new IronSourceError(0, str)));
    }

    public final RewardedAdInfo b() {
        return this.j;
    }

    public final rq c() {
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
        this.f.a(new b10(this));
    }

    public void onAdInstanceDidDismiss() {
        this.i.remove(this.j.getAdId());
        h3.a.a.a(new l3[0]).a(this.d);
        this.f.a(new x00(this));
    }

    public void onAdInstanceDidReward(String str, int i) {
        k3.u uVar = new k3.u("Virtual Item");
        k3.t tVar = new k3.t(1);
        k3.q qVar = new k3.q("DefaultRewardedVideo");
        String transId = IronSourceUtils.getTransId(System.currentTimeMillis(), this.a.g());
        wh.p.f(transId, "getTransId(System.curren…illis(), adInstance.name)");
        h3.a.a.c(new l3[]{uVar, tVar, qVar, new k3.y(transId)}).a(this.d);
        this.f.a(new y00(this));
    }

    public void onAdInstanceDidShow() {
        ei eiVar = this.g;
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
        h3.a.a.b(new l3[]{new k3.w(eiVar.a(ad_unit))}).a(this.d);
        this.h.b(ad_unit);
        this.c.c("onAdInstanceDidShow");
        this.f.a(new a10(this));
    }
}
