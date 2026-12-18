package com.bytedance.sdk.openadsdk.core.settings;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class IlO extends rp {
    public IlO() {
        super("tt_set_apm.prop", new rp.IlO() { // from class: com.bytedance.sdk.openadsdk.core.settings.IlO.1
            public void IlO() {
            }

            public void MY() {
            }
        });
    }

    public void IlO(JSONObject jSONObject) {
        Cc.IlO IlO = IlO();
        if (jSONObject.has("apm_url")) {
            IlO.IlO("apm_url", jSONObject.optString("apm_url"));
        }
        if (jSONObject.has("perf_con")) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("perf_con");
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("perf_con_apm")) {
                    IlO.IlO("perf_con_apm", jSONObjectOptJSONObject.optInt("perf_con_apm"));
                }
            } catch (Exception unused) {
            }
        }
        IlO.IlO();
        tV();
    }
}
