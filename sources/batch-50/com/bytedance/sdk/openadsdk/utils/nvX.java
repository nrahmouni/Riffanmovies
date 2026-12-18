package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class nvX {
    private static final Map<String, nvX> IlO = new HashMap();
    private SharedPreferences MY;

    public static nvX IlO(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_ad_sdk_sp";
        }
        Map<String, nvX> map = IlO;
        nvX nvx = map.get(str);
        if (nvx == null) {
            synchronized (nvX.class) {
                try {
                    if (nvx == null) {
                        nvx = new nvX(str, com.bytedance.sdk.openadsdk.core.cl.IlO());
                    }
                    map.put(str, nvx);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return nvx;
    }

    private nvX(String str, Context context) {
        if (context != null) {
            this.MY = context.getSharedPreferences(str, 0);
        }
    }

    public String IlO(String str, String str2) {
        try {
            return this.MY.getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public void IlO(String str) {
        try {
            this.MY.edit().remove(str).apply();
        } catch (Throwable unused) {
        }
    }
}
