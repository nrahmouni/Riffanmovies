package com.bytedance.sdk.openadsdk.tV.Cc.MY;

import com.bytedance.sdk.component.utils.oeT;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class vCE implements EO {
    private int EO = 0;
    private long IlO;
    private long MY;

    public void IlO(long j) {
        this.IlO = j;
    }

    public void IlO(int i) {
        this.EO = i;
    }

    public void MY(long j) {
        this.MY = j;
    }

    public void IlO(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("total_duration", this.IlO);
            jSONObject.put("buffers_time", this.MY);
            jSONObject.put("video_backup", this.EO);
        } catch (Throwable th) {
            oeT.EO("FeedOverModel", th.getMessage());
        }
    }
}
