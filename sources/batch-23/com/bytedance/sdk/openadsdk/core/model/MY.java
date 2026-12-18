package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class MY {
    private boolean Cc;
    private String EO;
    private String IlO;
    private String MY;
    private String tV;

    public void IlO(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.IlO = jSONObject.optString("icon");
        this.MY = jSONObject.optString("text");
        this.EO = jSONObject.optString("privacy_url");
        this.tV = jSONObject.optString("privacy_title");
    }

    public boolean Cc() {
        return this.Cc;
    }

    public String EO() {
        return this.EO;
    }

    public String MY() {
        return this.MY;
    }

    public String tV() {
        return this.tV;
    }

    public JSONObject vCE() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("privacy_url", this.EO);
            jSONObject.put("privacy_title", this.tV);
            jSONObject.put("text", this.MY);
            jSONObject.put("icon", this.IlO);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public String IlO() {
        return this.IlO;
    }

    public void IlO(boolean z) {
        this.Cc = z;
    }
}
