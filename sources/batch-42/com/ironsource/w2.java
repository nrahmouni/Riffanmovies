package com.ironsource;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class w2 {
    public static final a b = new a(null);
    public static final String c = "adUnits";
    private final JSONObject a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public w2(JSONObject jSONObject) {
        wh.p.g(jSONObject, com.ironsource.mediationsdk.d.j);
        this.a = jSONObject.optJSONObject(c);
    }

    public final <T> Map<String, T> a(vh.l<? super JSONObject, ? extends T> lVar) throws JSONException {
        wh.p.g(lVar, "valueExtractor");
        JSONObject jSONObject = this.a;
        if (jSONObject == null) {
            return kotlin.collections.a.h();
        }
        Iterator<String> itKeys = jSONObject.keys();
        wh.p.f(itKeys, "adUnits.keys()");
        ei.g gVarE = ei.n.e(itKeys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : gVarE) {
            JSONObject jSONObject2 = jSONObject.getJSONObject((String) obj);
            wh.p.f(jSONObject2, "adUnits.getJSONObject(adUnitId)");
            linkedHashMap.put(obj, lVar.invoke(jSONObject2));
        }
        return linkedHashMap;
    }
}
