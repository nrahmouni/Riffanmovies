package com.bytedance.sdk.openadsdk.kBB.MY;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class IlO {
    private final float EO;
    private final int IlO;
    private final int MY;

    public static JSONObject IlO(IlO ilO) throws Throwable {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", ilO.IlO);
        jSONObject.put("height", ilO.MY);
        jSONObject.put("alpha", ilO.EO);
        return jSONObject;
    }

    public IlO(int i, int i2, float f) {
        this.IlO = i;
        this.MY = i2;
        this.EO = f;
    }
}
