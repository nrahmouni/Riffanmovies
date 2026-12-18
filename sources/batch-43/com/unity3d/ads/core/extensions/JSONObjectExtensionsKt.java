package com.unity3d.ads.core.extensions;

import ei.g;
import ei.n;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: compiled from: JSONObjectExtensions.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class JSONObjectExtensionsKt {
    /* JADX WARN: Code duplicated, block: B:15:0x0052 */
    public static final Map<String, Object> toBuiltInMap(JSONObject jSONObject) {
        p.g(jSONObject, "<this>");
        Iterator<String> itKeys = jSONObject.keys();
        p.f(itKeys, "keys()");
        g gVarE = n.e(itKeys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : gVarE) {
            Object objOpt = jSONObject.opt((String) obj);
            if (objOpt != null) {
                p.f(objOpt, "opt(value)");
                if (!((p.b(String.valueOf(objOpt), "undefined") || p.b(String.valueOf(objOpt), "null")) ? false : true)) {
                    objOpt = null;
                }
            } else {
                objOpt = null;
            }
            linkedHashMap.put(obj, objOpt);
        }
        return linkedHashMap;
    }
}
