package com.bytedance.sdk.openadsdk.core.NV;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.settings.hp;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class EO {
    public static String IlO(String str) {
        return TextUtils.isEmpty(str) ? str : IlO(hp.aP().BO(), str);
    }

    public static String IlO(String str, String str2) {
        if (TextUtils.isEmpty(str2) || str2.startsWith("http://") || str2.startsWith("https://")) {
            return str2;
        }
        if (!TextUtils.isEmpty(str) && !str.endsWith("/")) {
            return str + "/static/" + str2;
        }
        return str + "static/" + str2;
    }
}
