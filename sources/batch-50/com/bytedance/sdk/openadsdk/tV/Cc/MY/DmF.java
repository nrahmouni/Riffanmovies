package com.bytedance.sdk.openadsdk.tV.Cc.MY;

import com.bytedance.sdk.component.utils.oeT;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class DmF implements EO {
    private final String IlO;
    private final long MY;

    public void IlO(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.IlO);
            jSONObject.put("preload_size", this.MY);
        } catch (Throwable th) {
            oeT.EO("LoadVideoCancelModel", th.getMessage());
        }
    }

    public DmF(String str, long j) {
        this.IlO = str;
        this.MY = j;
    }
}
