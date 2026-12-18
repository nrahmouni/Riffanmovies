package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class v7 {
    private final m2 a;
    private final p3 b;
    private final List c;

    public p3 a() {
        return this.b;
    }

    public m2 b() {
        return this.a;
    }

    public List c() {
        return this.c;
    }

    public boolean d() {
        return this.b != null;
    }

    public v7(JSONObject jSONObject, MaxAdFormat maxAdFormat, v2 v2Var, com.applovin.impl.sdk.k kVar) {
        boolean z;
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "bidder_placement", null);
        if (jSONObject2 != null) {
            this.b = new p3(jSONObject2, kVar);
        } else {
            this.b = null;
        }
        String string = JsonUtils.getString(jSONObject, "name", "");
        String string2 = JsonUtils.getString(jSONObject, "display_name", "");
        if (jSONObject2 != null) {
            z = true;
        } else {
            z = false;
        }
        this.a = new m2(string, string2, z, v2Var);
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "placements", new JSONArray());
        this.c = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONArray, i, null);
            if (jSONObject3 != null) {
                this.c.add(new p3(jSONObject3, kVar));
            }
        }
    }
}
