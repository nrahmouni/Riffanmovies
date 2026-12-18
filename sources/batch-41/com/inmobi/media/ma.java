package com.inmobi.media;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class ma {
    public static final void a(la laVar) {
        wh.p.g(laVar, "telemetryType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (laVar instanceof ha) {
            linkedHashMap.put("trigger", ((ha) laVar).a);
            ic icVar = ic.a;
            ic.b("BillingClientConnectionError", linkedHashMap, mc.SDK);
            return;
        }
        if (laVar instanceof ia) {
            linkedHashMap.put("errorCode", Short.valueOf(((ia) laVar).a));
            ic icVar2 = ic.a;
            ic.b("IAPFetchFailed", linkedHashMap, mc.SDK);
        } else {
            if (!(laVar instanceof ka)) {
                if (laVar instanceof ja) {
                    ic icVar3 = ic.a;
                    ic.b("IAPFetchSuccess", linkedHashMap, mc.SDK);
                    return;
                }
                return;
            }
            String str = ((ka) laVar).a;
            if (str != null) {
                linkedHashMap.put("trigger", str);
            }
            ic icVar4 = ic.a;
            ic.b("BillingClientNotCompatible", linkedHashMap, mc.SDK);
        }
    }
}
