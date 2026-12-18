package com.bytedance.sdk.openadsdk.tV.Cc.MY;

import com.bytedance.sdk.component.utils.oeT;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class Cc implements EO {
    private long IlO;
    private long MY;

    public void IlO(long j) {
        this.IlO = j;
    }

    @Override // com.bytedance.sdk.openadsdk.tV.Cc.MY.EO
    public void IlO(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.IlO);
            jSONObject.put("total_duration", this.MY);
        } catch (Throwable th) {
            oeT.EO("FeedContinueModel", th.getMessage());
        }
    }

    public void MY(long j) {
        this.MY = j;
    }
}
