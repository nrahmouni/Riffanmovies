package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class jn extends n1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jn(m1 m1Var, kn knVar, ln lnVar) {
        String str;
        int iB;
        super(m1Var, knVar, lnVar, null, 8, null);
        wh.p.g(m1Var, "adTools");
        wh.p.g(knVar, "adUnitData");
        wh.p.g(lnVar, "listener");
        Placement placementG = g();
        IronLog.INTERNAL.verbose("placement = " + placementG);
        if (placementG == null || TextUtils.isEmpty(placementG.getPlacementName())) {
            wh.v vVar = wh.v.a;
            Object[] objArr = new Object[1];
            objArr[0] = placementG == null ? "placement is null" : "placement name is empty";
            str = String.format("can't load native ad - %s", Arrays.copyOf(objArr, 1));
            wh.p.f(str, "format(format, *args)");
            iB = y1.b(knVar.b().a());
        } else {
            str = null;
            iB = 510;
        }
        if (str != null) {
            IronLog.API.error(a(str));
            a(iB, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z a(jn jnVar, a0 a0Var, g0 g0Var) {
        wh.p.g(jnVar, "this$0");
        wh.p.g(a0Var, "adInstanceData");
        wh.p.g(g0Var, "adInstancePayload");
        return new bn(new u2(jnVar.f(), c2.b.b), a0Var, g0Var, new n1.a(jnVar));
    }

    public c0 a() {
        return new b00(this);
    }
}
