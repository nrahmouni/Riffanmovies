package com.ironsource;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class jc {
    private final JSONObject a;

    public jc(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public final Boolean a(String str) {
        wh.p.g(str, "key");
        JSONObject jSONObject = this.a;
        Object objOpt = jSONObject != null ? jSONObject.opt(str) : null;
        if (objOpt instanceof Boolean) {
            return (Boolean) objOpt;
        }
        return null;
    }

    public final Integer b(String str) {
        wh.p.g(str, "key");
        JSONObject jSONObject = this.a;
        Object objOpt = jSONObject != null ? jSONObject.opt(str) : null;
        if (objOpt instanceof Integer) {
            return (Integer) objOpt;
        }
        return null;
    }

    public final String c(String str) {
        wh.p.g(str, "key");
        JSONObject jSONObject = this.a;
        Object objOpt = jSONObject != null ? jSONObject.opt(str) : null;
        if (objOpt instanceof String) {
            return (String) objOpt;
        }
        return null;
    }
}
