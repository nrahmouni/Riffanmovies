package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Q2 extends l9 {
    public final int A;
    public final String B;
    public final boolean C;
    public final Map y;
    public final int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q2(Map map, Kc kc, String str, int i, int i2, boolean z, String str2, boolean z2) {
        super("POST", (map.get("root") == null && fi.b0.e1(str).toString().length() != 0) ? str : "https://config.inmobi.com/config-server/v1/config/secure.cfg", kc, z, null, "application/x-www-form-urlencoded", 64);
        wh.p.g(map, "requestedConfigMap");
        wh.p.g(kc, "uidMap");
        wh.p.g(str, "url");
        wh.p.g(str2, "accountId");
        this.y = map;
        this.z = i;
        this.A = i2;
        this.B = str2;
        this.C = z2;
    }

    public final void f() {
        String string;
        ((l9) this).u = false;
        super.f();
        HashMap map = ((l9) this).k;
        if (map != null) {
            M2 m2 = new M2();
            try {
                JSONArray jSONArray = new JSONArray();
                for (Map.Entry entry : this.y.entrySet()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("n", entry.getKey());
                    jSONObject.put("t", m2.a((String) entry.getKey(), ((Config) entry.getValue()).getAccountId$media_release()));
                    jSONArray.put(jSONObject);
                }
                string = jSONArray.toString();
                wh.p.f(string, "toString(...)");
            } catch (JSONException unused) {
                string = "";
            }
        }
        HashMap map2 = ((l9) this).k;
        if (map2 != null) {
        }
        if (this.C) {
            ((l9) this).i.put("rip", "true");
        }
    }
}
