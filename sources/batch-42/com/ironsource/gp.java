package com.ironsource;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class gp {
    private final Boolean a;
    private final Integer b;
    private final l8 c;

    public gp(JSONObject jSONObject) {
        wh.p.g(jSONObject, "features");
        this.a = jSONObject.has(u6.e) ? Boolean.valueOf(jSONObject.getBoolean(u6.e)) : null;
        this.b = jSONObject.has("numOfSeconds") ? Integer.valueOf(jSONObject.getInt("numOfSeconds")) : null;
        this.c = l8.Second;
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
