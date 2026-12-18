package com.fyber.inneractive.sdk.config;

import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.util.b0;
import com.fyber.inneractive.sdk.util.c0;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class L implements b0 {
    public Integer a = null;
    public UnitDisplayType b;
    public Boolean c;
    public Integer d;

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        c0.a(jSONObject, "refresh", this.a);
        c0.a(jSONObject, "unitDisplayType", this.b);
        c0.a(jSONObject, "close", this.c);
        c0.a(jSONObject, "hideDelay", this.d);
        return jSONObject;
    }
}
