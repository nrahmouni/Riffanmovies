package com.bytedance.sdk.openadsdk.core.model;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class EV {
    private int EO;
    private String IlO;
    private String MY;

    public String IlO() {
        return this.IlO;
    }

    public String MY() {
        return this.MY;
    }

    public int EO() {
        return this.EO;
    }

    public void IlO(String str) {
        this.IlO = str;
    }

    public void MY(String str) {
        this.MY = str;
    }

    @Nullable
    public JSONObject tV() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("u", this.IlO);
            jSONObject.put("ft", this.EO);
            jSONObject.put("fu", this.MY);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public void IlO(int i) {
        this.EO = i;
    }
}
