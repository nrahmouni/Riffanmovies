package com.fyber.inneractive.sdk.cache.session;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class g {
    public int a;
    public int b;
    public int c;
    public final long d;

    public final JSONObject a(boolean z, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (z) {
                jSONObject.put("time", this.d);
            }
            jSONObject.put("imp", this.a);
            if (z2) {
                jSONObject.put("com", this.c);
            }
            jSONObject.put("cli", this.b);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public g(int i, int i2, int i3, long j) {
        this.d = j;
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public static g a(JSONObject jSONObject) {
        if (jSONObject != null) {
            long jOptLong = jSONObject.optLong("time");
            int iOptInt = jSONObject.optInt("cli", -1);
            int iOptInt2 = jSONObject.optInt("imp", -1);
            int iOptInt3 = jSONObject.optInt("com", -1);
            if (jOptLong != 0 && iOptInt >= 0 && iOptInt2 >= 0 && iOptInt3 >= 0) {
                return new g(iOptInt2, iOptInt, iOptInt3, jOptLong);
            }
        }
        return null;
    }
}
