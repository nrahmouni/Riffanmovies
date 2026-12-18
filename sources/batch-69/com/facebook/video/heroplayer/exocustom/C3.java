package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.f0;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final enum C3 extends f0 {
    public static String[] A00 = {"1ZkmGDQLr4HHzESqnZwtiaJskrCoCdgr", "ZuXKvCVbKiCO09p9pYqDyLAizJSm2C6Q", "nueEAEfgKP3aoalcvcV3IYW8uca", "ZSO21PM30lkMK5VtmFwCGRnC4HfRl6Ua", "ewMxBq6LlUCdKuikxzCZkjc2M9R", "JDKZd", "VKrSZQCGjlRNXLKdswkZgNPUMacPzyqz", "RC4irD47U"};

    public C3(String str, int i) {
        super(str, i, null);
    }

    public final boolean A05(JSONArray jSONArray, int i) {
        return jSONArray.optInt(i, 0) == jSONArray.optInt(i, 1) && jSONArray.optDouble(i, 0.0d) == jSONArray.optDouble(i, 1.0d) && ((double) jSONArray.optInt(i, 0)) != jSONArray.optDouble(i, 0.0d);
    }

    public final boolean A06(JSONArray jSONArray, JSONArray jSONArray2, int i) {
        return jSONArray.optDouble(i) == jSONArray2.optDouble(i);
    }

    public final boolean A07(JSONObject jSONObject, String str) {
        if (jSONObject.optInt(str, 0) != jSONObject.optInt(str, 1)) {
            return false;
        }
        double dOptDouble = jSONObject.optDouble(str, 0.0d);
        if (A00[0].charAt(28) != 'C') {
            throw new RuntimeException();
        }
        String[] strArr = A00;
        strArr[2] = "ccqqHA83ZTWiIg3HPQbc0aiXb2J";
        strArr[4] = "9RASlEbgrOZWYduHYKXmEPevqLf";
        return dOptDouble == jSONObject.optDouble(str, 1.0d) && ((double) jSONObject.optInt(str, 0)) != jSONObject.optDouble(str, 0.0d);
    }

    public final boolean A08(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        return jSONObject.optDouble(str) == jSONObject2.optDouble(str);
    }
}
