package com.fyber.inneractive.sdk.config;

import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.config.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class C0017o {
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public final String a(String str, String str2) {
        return this.a.containsKey(str) ? (String) this.a.get(str) : str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0017o.class != obj.getClass()) {
            return false;
        }
        C0017o c0017o = (C0017o) obj;
        return this.a.equals(c0017o.a) && this.b.equals(c0017o.b);
    }

    public static C0017o a(JSONObject jSONObject) {
        C0017o c0017o = new C0017o();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("overrides");
        JSONArray jSONArrayNames = jSONObjectOptJSONObject.names();
        for (int i = 0; i < jSONArrayNames.length(); i++) {
            String strOptString = jSONArrayNames.optString(i, null);
            String strOptString2 = jSONObjectOptJSONObject.optString(strOptString, null);
            if (strOptString != null && strOptString2 != null) {
                c0017o.a.put(strOptString, strOptString2);
            }
        }
        if (jSONObjectOptJSONObject2 != null) {
            JSONArray jSONArrayNames2 = jSONObjectOptJSONObject2.names();
            for (int i2 = 0; i2 < jSONArrayNames2.length(); i2++) {
                String strOptString3 = jSONArrayNames2.optString(i2, null);
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(strOptString3);
                if (strOptString3 != null && jSONObjectOptJSONObject3 != null) {
                    c0017o.b.put(strOptString3, new C0015m(jSONObjectOptJSONObject3));
                }
            }
        }
        return c0017o;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final int b(String str, int i, int i2) {
        int i3;
        try {
            i3 = Integer.parseInt(a(str, Integer.toString(i)));
        } catch (Throwable unused) {
            i3 = i;
        }
        if (i3 >= i2 && i3 <= 30) {
            return i3;
        }
        return i;
    }

    public final int a(String str, int i, int i2) {
        try {
            i = Integer.parseInt(a(str, Integer.toString(i)));
        } catch (Throwable unused) {
        }
        return Math.max(i, i2);
    }

    public final boolean a(boolean z, String str) {
        try {
            return Boolean.parseBoolean(a(str, Boolean.toString(z)));
        } catch (Throwable unused) {
            return z;
        }
    }

    public final C0014l a(String str) {
        C0015m c0015m;
        String str2 = IAConfigManager.O.d;
        if (this.b.containsKey(str2)) {
            c0015m = (C0015m) this.b.get(str2);
        } else {
            c0015m = new C0015m();
        }
        c0015m.getClass();
        return c0015m.a.containsKey(str) ? (C0014l) c0015m.a.get(str) : new C0014l();
    }
}
