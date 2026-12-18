package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.f0;
import com.facebook.ads.redexgen.X.f1;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final enum C1 extends f0 {
    public C1(String str, int i) {
        super(str, i, null);
    }

    public final boolean A05(JSONArray jSONArray, int i) {
        return jSONArray.optJSONObject(i) != null;
    }

    public final boolean A06(JSONArray jSONArray, JSONArray jSONArray2, int i) {
        return f1.A02(jSONArray.optJSONObject(i), jSONArray2.optJSONObject(i));
    }

    public final boolean A07(JSONObject jSONObject, String str) {
        return jSONObject.optJSONObject(str) != null;
    }

    public final boolean A08(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        return f1.A02(jSONObject.optJSONObject(str), jSONObject2.optJSONObject(str));
    }
}
