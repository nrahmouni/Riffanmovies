package com.ironsource;

import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class f2 implements lt<JSONObject>, jt<d2> {
    private final Map<String, yn> a = new LinkedHashMap();

    public void a(d2 d2Var) {
        wh.p.g(d2Var, "record");
        String strD = d2Var.d();
        Map<String, yn> map = this.a;
        yn ynVar = map.get(strD);
        if (ynVar == null) {
            ynVar = new yn();
            map.put(strD, ynVar);
        }
        ynVar.a(d2Var.a(new e2()));
    }

    @Override // com.ironsource.af
    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public JSONObject a(kt ktVar) throws JSONException {
        wh.p.g(ktVar, "mode");
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        for (Map.Entry<String, yn> entry : this.a.entrySet()) {
            String key = entry.getKey();
            JSONObject jSONObjectB = entry.getValue().b(ktVar);
            if (jSONObjectB.length() > 0) {
                jSONObjectJsonObjectInit.put(fi.b0.X0(key, "_", null, 2, null), jSONObjectB);
            }
        }
        return jSONObjectJsonObjectInit;
    }
}
