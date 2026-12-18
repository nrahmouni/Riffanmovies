package com.bytedance.sdk.component.IlO;

import android.text.TextUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
class pP {
    private static boolean IlO;

    public static String IlO() {
        return "";
    }

    public static String IlO(Throwable th) {
        StringBuilder sb = new StringBuilder("{\"code\":");
        sb.append(th instanceof es ? ((es) th).IlO : 0);
        sb.append("}");
        return sb.toString();
    }

    public static String IlO(String str) {
        if (TextUtils.isEmpty(str)) {
            return "{\"code\":1}";
        }
        String strSubstring = IlO ? str.substring(1, str.length() - 1) : "";
        String strConcat = "{\"code\":1,\"__data\":".concat(String.valueOf(str));
        if (strSubstring.isEmpty()) {
            return strConcat + "}";
        }
        return strConcat + "," + strSubstring + "}";
    }

    public static void IlO(boolean z) {
        IlO = z;
    }
}
