package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class u2 extends m1 {
    private final m1 g;
    private final q2 h;
    private f5 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(m1 m1Var, u1 u1Var, c2.b bVar) {
        super(m1Var, bVar);
        wh.p.g(m1Var, "adTools");
        wh.p.g(u1Var, "adUnitData");
        wh.p.g(bVar, "level");
        this.g = m1Var;
        q2 q2VarA = au.a(u1Var, u1Var.e().c());
        wh.p.f(q2VarA, "getAdUnitPerformance(\n  …auctionSavedHistoryLimit)");
        this.h = q2VarA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(u2 u2Var, c2.b bVar) {
        super(u2Var, bVar);
        wh.p.g(u2Var, "adUnitTools");
        wh.p.g(bVar, "level");
        this.g = u2Var.g;
        this.h = u2Var.h;
        this.i = u2Var.i;
    }

    public final BaseAdAdapter<?, ?> a(a0 a0Var) {
        wh.p.g(a0Var, "instanceData");
        return com.ironsource.mediationsdk.c.b().a(a0Var.u(), a0Var.h(), a0Var.i().b().b());
    }

    public final BaseAdAdapter<?, ?> a(NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit, UUID uuid) {
        wh.p.g(networkSettings, "providerSettings");
        wh.p.g(ad_unit, "adFormat");
        wh.p.g(uuid, com.ironsource.sdk.controller.f.b.c);
        return com.ironsource.mediationsdk.c.b().a(networkSettings, ad_unit, uuid);
    }

    public final String a(long j, String str) {
        wh.p.g(str, "instanceName");
        String transId = IronSourceUtils.getTransId(j, str);
        wh.p.f(transId, "getTransId(timeStamp, instanceName)");
        return transId;
    }

    public final void a(f5 f5Var) {
        this.i = f5Var;
    }

    public final void c(lr lrVar) {
        wh.p.g(lrVar, "task");
        bu.a(bu.a, lrVar, 0L, 2, null);
    }

    public final String e(String str) {
        wh.p.g(str, l5.s);
        String strC = com.ironsource.mediationsdk.d.b().c(str);
        wh.p.f(strC, "getInstance().getDynamic…romServerData(serverData)");
        return strC;
    }

    public final q2 h() {
        return this.h;
    }

    public final f5 i() {
        return this.i;
    }

    public final String j() {
        return com.ironsource.mediationsdk.p.j().i();
    }

    public final Map<String, String> k() {
        return com.ironsource.mediationsdk.p.j().p();
    }

    public final IronSourceSegment l() {
        return au.a();
    }

    public final ei.a m() {
        return qm.r.a().e();
    }
}
