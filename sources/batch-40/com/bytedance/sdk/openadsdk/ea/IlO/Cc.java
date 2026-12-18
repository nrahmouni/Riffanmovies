package com.bytedance.sdk.openadsdk.ea.IlO;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class Cc {
    public static void IlO(final String str, final String str2, final int i, final String str3) {
        com.bytedance.sdk.openadsdk.ea.EO.IlO(str, false, 10, new com.bytedance.sdk.openadsdk.ea.MY() { // from class: com.bytedance.sdk.openadsdk.ea.IlO.Cc.1
            public EO getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", str2);
                jSONObject.put("error_code", i);
                jSONObject.put("error_msg", str3);
                return tV.MY().IlO(str).MY(jSONObject.toString());
            }
        });
    }
}
