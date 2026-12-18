package com.ironsource;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class km {
    private final int a;
    private final int b;
    private final int c;
    private final boolean d;

    public km(JSONObject jSONObject) {
        wh.p.g(jSONObject, "applicationLogger");
        this.a = jSONObject.optInt(lm.a, 3);
        this.b = jSONObject.optInt(lm.b, 3);
        this.c = jSONObject.optInt(lm.c, 3);
        this.d = jSONObject.optBoolean(lm.d, false);
    }

    public final int a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final int c() {
        return this.a;
    }

    public final boolean d() {
        return this.d;
    }
}
