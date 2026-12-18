package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.xF;
import com.bytedance.sdk.openadsdk.utils.zLG;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class MY {
    private static String IlO;

    public static String EO() {
        return "7.2.0.6";
    }

    public static String IlO() {
        return "open_news";
    }

    public static String IlO(Context context) {
        return com.bytedance.sdk.openadsdk.core.rp.IlO(context);
    }

    public static String MY() {
        return "1371";
    }

    public static String Bc() {
        try {
            if (!TextUtils.isEmpty(IlO)) {
                return IlO;
            }
            String strIlO = com.bytedance.sdk.openadsdk.core.DmF.IlO("sdk_app_sha1", 259200000L);
            IlO = strIlO;
            if (IlO(strIlO)) {
                return IlO;
            }
            String strIlO2 = com.bytedance.sdk.component.utils.EO.IlO(com.bytedance.sdk.openadsdk.core.cl.IlO());
            IlO = strIlO2;
            if (IlO(strIlO2)) {
                String upperCase = IlO.toUpperCase();
                IlO = upperCase;
                com.bytedance.sdk.openadsdk.core.DmF.IlO("sdk_app_sha1", upperCase);
                return IlO;
            }
            return "";
        } catch (Exception unused) {
        }
    }

    private static boolean IlO(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str) || (strArrSplit = str.split(":")) == null || strArrSplit.length < 20) {
            return false;
        }
        for (String str2 : strArrSplit) {
            if (!"00".equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public static String Cc() {
        return com.bytedance.sdk.openadsdk.core.DmF.MY().lEW();
    }

    public static String tV() {
        return zLG.Bc();
    }

    public static String vCE() {
        return xF.Bc(com.bytedance.sdk.openadsdk.core.cl.IlO());
    }
}
