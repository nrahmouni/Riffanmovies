package com.inmobi.media;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class M extends X1 {
    public final N a;
    public final rc b;

    public final void a(i2 i2Var) {
        wh.p.g(i2Var, C0023h.CLICK_BEACON);
        this.a.a(this.b);
    }

    public M(N n, rc rcVar) {
        wh.p.g(n, "adImpressionCallbackHandler");
        this.a = n;
        this.b = rcVar;
    }

    public final void a(i2 i2Var, String str) {
        wh.p.g(i2Var, C0023h.CLICK_BEACON);
        wh.p.g(str, "error");
        rc rcVar = this.b;
        wh.p.g(str, IronSourceConstants.EVENTS_ERROR_REASON);
        LinkedHashMap linkedHashMapA = rcVar.a();
        linkedHashMapA.put("networkType", E3.q());
        linkedHashMapA.put(IronSourceConstants.EVENTS_ERROR_CODE, (short) 2178);
        linkedHashMapA.put(IronSourceConstants.EVENTS_ERROR_REASON, str);
        ic icVar = ic.a;
        ic.b("AdImpressionSuccessful", linkedHashMapA, mc.a);
    }
}
