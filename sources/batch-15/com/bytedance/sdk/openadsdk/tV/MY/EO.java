package com.bytedance.sdk.openadsdk.tV.MY;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class EO implements MY {
    public MY IlO;

    public void IlO(JSONObject jSONObject, long j) throws JSONException {
        MY my = this.IlO;
        if (my != null) {
            my.IlO(jSONObject, j);
        }
        if (j <= 0) {
            j = System.currentTimeMillis();
        }
        jSONObject.put("event_ts", j);
    }
}
