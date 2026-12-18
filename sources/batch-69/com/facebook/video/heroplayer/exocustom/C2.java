package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.f0;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final enum C2 extends f0 {
    public static String[] A00 = {"n7SKlqK", "ov2fNltgQ2EAr85rcAXjQlotsfjsnjuH", "ovWB89LlYvQ4xO5HZfV2GFW4RL9XN4h2", "w8d2diIE5BdvGUn1gxyTHp0hEgENQTV7", "yQnpH44oXSx8ccz3NjdKCULhtA2Hxjvh", "86uwoduXnLYKbsdqFVwkHHSOZ5iH2tHE", "J0bksEA3Nc1mI6xnOvQtusRgBbL88ZUJ", "XzqVLub6oNjkAstpNhW0t4rN94XX0A8D"};

    public C2(String str, int i) {
        super(str, i, null);
    }

    public final boolean A05(JSONArray jSONArray, int i) {
        if (jSONArray.optInt(i, 0) != jSONArray.optInt(i, 1) || jSONArray.optDouble(i, 0.0d) != jSONArray.optDouble(i, 1.0d)) {
            return false;
        }
        int iOptInt = jSONArray.optInt(i, 0);
        if (A00[4].charAt(31) != 'h') {
            throw new RuntimeException();
        }
        A00[4] = "ESUjQDK13szqjYK8RJAQddjghxYzdQOh";
        return ((double) iOptInt) == jSONArray.optDouble(i, 0.0d);
    }

    public final boolean A06(JSONArray jSONArray, JSONArray jSONArray2, int i) {
        return jSONArray.optInt(i) == jSONArray2.optInt(i);
    }

    public final boolean A07(JSONObject jSONObject, String str) {
        if (jSONObject.optInt(str, 0) != jSONObject.optInt(str, 1) || jSONObject.optDouble(str, 0.0d) != jSONObject.optDouble(str, 1.0d)) {
            return false;
        }
        int iOptInt = jSONObject.optInt(str, 0);
        String[] strArr = A00;
        if (strArr[1].charAt(1) != strArr[2].charAt(1)) {
            throw new RuntimeException();
        }
        A00[0] = "ksANhPg";
        return ((double) iOptInt) == jSONObject.optDouble(str, 0.0d);
    }

    public final boolean A08(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        return jSONObject.optInt(str) == jSONObject2.optInt(str);
    }
}
