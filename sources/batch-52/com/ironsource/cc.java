package com.ironsource;

import com.ironsource.mediationsdk.impressionData.ImpressionData;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class cc implements b2 {
    public final Map<String, Object> a(e1 e1Var) {
        wh.p.g(e1Var, "adProperties");
        HashMap map = new HashMap();
        map.put("programmatic", 1);
        String string = e1Var.a().toString();
        wh.p.f(string, "adProperties.adFormat.toString()");
        map.put("adfName", string);
        map.put("adf", Integer.valueOf(au.b(e1Var.a())));
        String string2 = e1Var.b().toString();
        wh.p.f(string2, "adProperties.adId.toString()");
        map.put("levelPlayAdObjectId", string2);
        map.put(ImpressionData.IMPRESSION_DATA_KEY_MEDIATION_AD_UNIT_ID, e1Var.c());
        map.put("isMultipleAdUnits", 1);
        return map;
    }
}
