package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.f0;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final enum C4 extends f0 {
    public C4(String str, int i) {
        super(str, i, null);
    }

    public final boolean A05(JSONArray jSONArray, int i) {
        return jSONArray.optBoolean(i, true) == jSONArray.optBoolean(i, false);
    }

    public final boolean A06(JSONArray jSONArray, JSONArray jSONArray2, int i) {
        return jSONArray.optBoolean(i) == jSONArray2.optBoolean(i);
    }

    public final boolean A07(JSONObject jSONObject, String str) {
        return jSONObject.optBoolean(str, true) == jSONObject.optBoolean(str, false);
    }

    public final boolean A08(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        return jSONObject.optBoolean(str) == jSONObject2.optBoolean(str);
    }
}
