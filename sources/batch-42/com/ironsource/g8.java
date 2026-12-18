package com.ironsource;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class g8 {
    private final Boolean a;
    private final Integer b;
    private final l8 c;

    public g8(JSONObject jSONObject) {
        wh.p.g(jSONObject, "features");
        this.a = jSONObject.has(u6.e) ? Boolean.valueOf(jSONObject.getBoolean(u6.e)) : null;
        this.b = jSONObject.has("maxImpressions") ? Integer.valueOf(jSONObject.getInt("maxImpressions")) : null;
        this.c = jSONObject.has("unit") ? l8.c.a(jSONObject.optString("unit")) : null;
    }

    public final Boolean a() {
        return this.a;
    }

    public final Integer b() {
        return this.b;
    }

    public final l8 c() {
        return this.c;
    }
}
