package com.bytedance.sdk.component.utils;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class oeT {
    private static boolean IlO = false;
    private static String MY = "";

    public static void EO(String str, String str2) {
        if (IlO && str2 != null) {
            Log.e(MY(str), str2);
        }
    }

    public static void IlO() {
        IlO = true;
    }

    public static void MY() {
        IlO = false;
    }

    public static void IlO(String str, String str2) {
        if (IlO && str2 != null) {
            Log.d(MY(str), str2);
        }
    }

    public static void MY(String str, String str2) {
        if (IlO && str2 != null) {
            Log.i(MY(str), str2);
        }
    }

    public static void EO(String str, Object... objArr) {
        if (IlO && objArr != null) {
            Log.e(MY(str), IlO(objArr));
        }
    }

    public static void IlO(String str, Object... objArr) {
        if (IlO && objArr != null) {
            Log.d(MY(str), IlO(objArr));
        }
    }

    public static void MY(String str, Object... objArr) {
        if (IlO && objArr != null) {
            Log.i(MY(str), IlO(objArr));
        }
    }

    public static void IlO(String str, String str2, Throwable th) {
        if (IlO) {
            if (str2 == null && th == null) {
                return;
            }
            Log.e(MY(str), str2, th);
        }
    }

    private static String MY(String str) {
        if (TextUtils.isEmpty(MY)) {
            return str;
        }
        return IlO("[" + MY + "]-[" + str + "]");
    }

    public static void IlO(String str) {
        MY = str;
    }

    private static String IlO(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            if (obj != null) {
                sb.append(obj.toString());
            } else {
                sb.append(" null ");
            }
            sb.append(" ");
        }
        return sb.toString();
    }
}
