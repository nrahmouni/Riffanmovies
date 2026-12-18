package com.bytedance.sdk.openadsdk.EV.IlO;

import com.bytedance.sdk.component.IlO.cl;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class Cc extends com.bytedance.sdk.component.IlO.Cc<JSONObject, JSONObject> {
    private JSONObject IlO;

    public static void IlO(cl clVar, JSONObject jSONObject) {
        clVar.IlO("getData", new Cc(jSONObject));
    }

    public Cc(JSONObject jSONObject) {
        this.IlO = jSONObject;
    }

    public JSONObject IlO(JSONObject jSONObject, com.bytedance.sdk.component.IlO.vCE vce) throws Exception {
        return com.bytedance.sdk.openadsdk.core.lEW.IlO.MY.IlO(this.IlO, jSONObject);
    }
}
