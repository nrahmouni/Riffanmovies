package com.ironsource;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p {
    private final Boolean a;

    public p(JSONObject jSONObject) {
        wh.p.g(jSONObject, "adFormatAuctionSettings");
        this.a = jSONObject.has(q.a) ? Boolean.valueOf(jSONObject.optBoolean(q.a)) : null;
    }

    public final Boolean a() {
        return this.a;
    }
}
