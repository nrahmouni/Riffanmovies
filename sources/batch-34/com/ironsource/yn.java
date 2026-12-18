package com.ironsource;

import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class yn implements lt<JSONObject>, jt<wn> {
    private final Map<String, f3> a = new LinkedHashMap();

    public void a(wn wnVar) {
        wh.p.g(wnVar, "record");
        String strC = wnVar.c();
        Map<String, f3> map = this.a;
        f3 f3Var = map.get(strC);
        if (f3Var == null) {
            f3Var = new f3();
            map.put(strC, f3Var);
        }
        f3Var.a(wnVar.a(new xn()));
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public JSONObject a(kt ktVar) throws JSONException {
        wh.p.g(ktVar, a9.a.t);
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        for (Map.Entry<String, f3> entry : this.a.entrySet()) {
            String key = entry.getKey();
            JSONArray jSONArrayB = entry.getValue().b(ktVar);
            if (jSONArrayB.length() > 0) {
                jSONObjectJsonObjectInit.put(key, jSONArrayB);
            }
        }
        return jSONObjectJsonObjectInit;
    }
}
