package com.inmobi.media;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class l7 extends X1 {
    public final /* synthetic */ t7 a;

    public final void a(i2 i2Var) {
        wh.p.g(i2Var, "click");
        t7 t7Var = this.a;
        LinkedHashMap linkedHashMap = t7Var.R;
        rc rcVar = new rc(linkedHashMap != null ? (S0) linkedHashMap.get("AdImpressionSuccessful") : null, t7Var.i.f, t7Var.getCreativeId(), "inmobiJson");
        wh.p.g("nativeBeacon", "<set-?>");
        rcVar.e = "nativeBeacon";
        O0 o0 = this.a.w;
        if (o0 != null) {
            wh.p.g(rcVar, "telemetryOnAdImpression");
            wh.p.g("nativeBeacon", "<set-?>");
            rcVar.e = "nativeBeacon";
            if (o0.a.Z()) {
                rcVar.b();
            } else {
                o0.a.D.a(rcVar);
            }
        }
    }

    public l7(t7 t7Var) {
        this.a = t7Var;
    }

    public final void a(i2 i2Var, String str) {
        wh.p.g(i2Var, "click");
        wh.p.g(str, "error");
        t7 t7Var = this.a;
        LinkedHashMap linkedHashMap = t7Var.R;
        rc rcVar = new rc(linkedHashMap != null ? (S0) linkedHashMap.get("AdImpressionSuccessful") : null, t7Var.i.f, t7Var.getCreativeId(), "inmobiJson");
        wh.p.g("nativeBeacon", "<set-?>");
        rcVar.e = "nativeBeacon";
        wh.p.g(str, "reason");
        LinkedHashMap linkedHashMapA = rcVar.a();
        linkedHashMapA.put("networkType", E3.q());
        linkedHashMapA.put("errorCode", (short) 2178);
        linkedHashMapA.put("reason", str);
        ic icVar = ic.a;
        ic.b("AdImpressionSuccessful", linkedHashMapA, mc.SDK);
    }
}
