package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.f0;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final enum C0292Bz extends f0 {
    public C0292Bz(String str, int i) {
        super(str, i, null);
    }

    public final boolean A05(JSONArray jSONArray, int i) {
        return jSONArray.optString(i) != null;
    }

    public final boolean A06(JSONArray jSONArray, JSONArray jSONArray2, int i) {
        return jSONArray.optString(i).equals(jSONArray2.optString(i));
    }

    public final boolean A07(JSONObject jSONObject, String str) {
        return jSONObject.optString(str) != null;
    }

    public final boolean A08(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        return jSONObject.optString(str).equals(jSONObject2.optString(str));
    }
}
