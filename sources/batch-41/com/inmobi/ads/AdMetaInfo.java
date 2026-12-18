package com.inmobi.ads;

import com.inmobi.media.x0;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class AdMetaInfo {
    public final String a;
    public final JSONObject b;

    public AdMetaInfo(String str, JSONObject jSONObject) {
        p.g(str, "creativeID");
        this.a = str;
        this.b = jSONObject;
    }

    public final double getBid() {
        JSONObject jSONObject = this.b;
        if (jSONObject != null) {
            return jSONObject.optDouble(x0.BUYER_PRICE);
        }
        return 0.0d;
    }

    public final JSONObject getBidInfo() {
        JSONObject jSONObject = this.b;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    public final String getBidKeyword() {
        JSONObject jSONObject = this.b;
        if (jSONObject != null) {
            return jSONObject.optString("bidKeyword");
        }
        return null;
    }

    public final String getCreativeID() {
        return this.a;
    }
}
