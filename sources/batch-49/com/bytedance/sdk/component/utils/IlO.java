package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;
import java.security.SecureRandom;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class IlO {

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.IlO$IlO, reason: collision with other inner class name */
    public static class C0016IlO {
        public static final Random IlO = IlO.EO();
    }

    public static String EO(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 49) {
            return str;
        }
        String strIlO = IlO(str.substring(1, 33), 32);
        String strSubstring = str.substring(33, 49);
        return (strSubstring == null || strIlO == null) ? str : com.bytedance.sdk.component.tV.IlO.MY(str.substring(49), strSubstring, strIlO);
    }

    public static JSONObject IlO(JSONObject jSONObject) {
        return jSONObject == null ? new JSONObject() : IlO(jSONObject.toString());
    }

    public static String MY(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strIlO = IlO();
        String strIlO2 = IlO(strIlO, 32);
        String strMY = MY();
        String strIlO3 = null;
        if (strIlO2 != null && strMY != null) {
            strIlO3 = com.bytedance.sdk.component.tV.IlO.IlO(str, strMY, strIlO2);
        }
        return 3 + strIlO + strMY + strIlO3;
    }

    public static JSONObject IlO(String str) {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        try {
            String strMY = MY(str);
            if (!TextUtils.isEmpty(strMY)) {
                jSONObject.put("message", strMY);
                jSONObject.put("cypher", 3);
            } else {
                jSONObject.put("message", str);
                jSONObject.put("cypher", 0);
            }
        } catch (Throwable unused) {
            try {
                jSONObject.put("message", str);
                jSONObject.put("cypher", 0);
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return jSONObject;
    }

    public static Random EO() {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                return a.a();
            } catch (Throwable unused) {
                return new SecureRandom();
            }
        }
        return new SecureRandom();
    }

    public static String MY() {
        String strIlO = IlO(8);
        if (strIlO == null || strIlO.length() != 16) {
            return null;
        }
        return strIlO;
    }

    public static String IlO() {
        String strIlO = IlO(16);
        if (strIlO == null || strIlO.length() != 32) {
            return null;
        }
        return strIlO;
    }

    public static String IlO(String str, int i) {
        if (str == null || str.length() != i) {
            return null;
        }
        int i2 = i / 2;
        return str.substring(i2, i) + str.substring(0, i2);
    }

    public static String IlO(int i) {
        try {
            byte[] bArr = new byte[i];
            C0016IlO.IlO.nextBytes(bArr);
            return Cc.IlO(bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
