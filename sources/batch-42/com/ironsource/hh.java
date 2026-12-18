package com.ironsource;

import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class hh implements gh, gh.a {
    private JSONObject a = IronSourceVideoBridge.jsonObjectInit();
    private JSONObject b = IronSourceVideoBridge.jsonObjectInit();
    private JSONObject c = IronSourceVideoBridge.jsonObjectInit();

    private final Object e(String str) {
        JSONObject jSONObject;
        if (this.c.has(str)) {
            jSONObject = this.c;
        } else if (this.b.has(str)) {
            jSONObject = this.b;
        } else {
            if (!this.a.has(str)) {
                return null;
            }
            jSONObject = this.a;
        }
        return jSONObject.get(str);
    }

    public JSONObject a(String str) {
        wh.p.g(str, "configKey");
        Object objE = e(str);
        if (objE instanceof JSONObject) {
            return (JSONObject) objE;
        }
        return null;
    }

    public void a(JSONObject jSONObject) {
        wh.p.g(jSONObject, "controllerConfig");
        this.a = jSONObject;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("networkConfig");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = IronSourceVideoBridge.jsonObjectInit();
        }
        this.b = jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = this.a.optJSONObject("epConfig");
        if (jSONObjectOptJSONObject2 == null) {
            jSONObjectOptJSONObject2 = IronSourceVideoBridge.jsonObjectInit();
        }
        this.c = jSONObjectOptJSONObject2;
    }

    public Integer b(String str) {
        wh.p.g(str, "configKey");
        Object objE = e(str);
        if (objE instanceof Integer) {
            return (Integer) objE;
        }
        return null;
    }

    public Boolean c(String str) {
        wh.p.g(str, "configKey");
        Object objE = e(str);
        if (objE instanceof Boolean) {
            return (Boolean) objE;
        }
        return null;
    }

    public String d(String str) {
        wh.p.g(str, "configKey");
        Object objE = e(str);
        if (objE instanceof String) {
            return (String) objE;
        }
        return null;
    }
}
