package com.ironsource;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class kq {
    private final String a;
    private final Integer b;

    public kq(JSONObject jSONObject, String str, String str2) {
        wh.p.g(jSONObject, "features");
        wh.p.g(str, "nameKey");
        wh.p.g(str2, "amountKey");
        this.a = jSONObject.has(str) ? jSONObject.getString(str) : null;
        this.b = jSONObject.has(str2) ? Integer.valueOf(jSONObject.getInt(str2)) : null;
    }

    public final Integer a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }
}
