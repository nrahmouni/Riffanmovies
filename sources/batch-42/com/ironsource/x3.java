package com.ironsource;

import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class x3 {
    private final km a;
    private final boolean b;
    private final b4 c;
    private final i4 d;
    private final v3 e;

    public x3(JSONObject jSONObject) {
        wh.p.g(jSONObject, "applicationConfigurations");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("loggers");
        this.a = new km(jSONObjectOptJSONObject == null ? IronSourceVideoBridge.jsonObjectInit() : jSONObjectOptJSONObject);
        this.b = jSONObject.optBoolean("integration", false);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("crashReporter");
        this.c = new b4(jSONObjectOptJSONObject2 == null ? IronSourceVideoBridge.jsonObjectInit() : jSONObjectOptJSONObject2);
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(com.ironsource.mediationsdk.d.g);
        this.d = new i4(jSONObjectOptJSONObject3 == null ? IronSourceVideoBridge.jsonObjectInit() : jSONObjectOptJSONObject3);
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("auction");
        this.e = new v3(jSONObjectOptJSONObject4 == null ? IronSourceVideoBridge.jsonObjectInit() : jSONObjectOptJSONObject4);
    }

    public final v3 a() {
        return this.e;
    }

    public final b4 b() {
        return this.c;
    }

    public final i4 c() {
        return this.d;
    }

    public final boolean d() {
        return this.b;
    }

    public final km e() {
        return this.a;
    }
}
