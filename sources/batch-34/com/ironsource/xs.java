package com.ironsource;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class xs {
    private ys a;

    public xs(JSONObject jSONObject) {
        wh.p.g(jSONObject, "config");
        this.a = ys.b.a(jSONObject.optInt(a9.a.t, ys.CurrentlyLoadedAds.b()));
    }

    public final ys a() {
        return this.a;
    }
}
