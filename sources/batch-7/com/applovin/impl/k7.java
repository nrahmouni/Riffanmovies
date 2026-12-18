package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class k7 implements d4 {
    private String a;
    private String b;

    public static k7 a(c8 c8Var, k7 k7Var, com.applovin.impl.sdk.k kVar) {
        if (c8Var == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        try {
            if (k7Var == null) {
                k7Var = new k7();
            }
            if (!StringUtils.isValidString(k7Var.a)) {
                String strD = c8Var.d();
                if (StringUtils.isValidString(strD)) {
                    k7Var.a = strD;
                }
            }
            if (!StringUtils.isValidString(k7Var.b)) {
                String str = (String) c8Var.a().get("version");
                if (StringUtils.isValidString(str)) {
                    k7Var.b = str;
                }
            }
            return k7Var;
        } catch (Throwable th) {
            kVar.O();
            if (com.applovin.impl.sdk.o.a()) {
                kVar.O().a("VastSystemInfo", "Error occurred while initializing", th);
            }
            kVar.E().a("VastSystemInfo", th);
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k7)) {
            return false;
        }
        k7 k7Var = (k7) obj;
        String str = this.a;
        if (str == null ? k7Var.a != null : !str.equals(k7Var.a)) {
            return false;
        }
        String str2 = this.b;
        String str3 = k7Var.b;
        if (str2 != null) {
            return str2.equals(str3);
        }
        return str3 == null;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "VastSystemInfo{name='" + this.a + "', version='" + this.b + "'}";
    }

    private k7() {
    }

    public static k7 a(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        if (jSONObject == null) {
            return null;
        }
        k7 k7Var = new k7();
        k7Var.a = JsonUtils.getString(jSONObject, "name", null);
        k7Var.b = JsonUtils.getString(jSONObject, "version", null);
        return k7Var;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "name", this.a);
        JsonUtils.putString(jSONObject, "version", this.b);
        return jSONObject;
    }
}
