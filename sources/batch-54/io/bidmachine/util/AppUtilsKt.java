package io.bidmachine.util;

import android.content.Context;
import wh.p;

/* JADX INFO: compiled from: AppUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class AppUtilsKt {
    private static String appName;
    private static String appVersion;
    private static Boolean isCleartextTrafficPermitted;

    public static final void resetAppUtils() {
        appName = null;
        appVersion = null;
        isCleartextTrafficPermitted = null;
    }

    public static final String getAppName(Context context) {
        p.g(context, "<this>");
        String str = appName;
        if (str != null) {
            return str;
        }
        String string = context.getPackageManager().getApplicationLabel(context.getApplicationInfo()).toString();
        appName = string;
        return string;
    }

    public static final String getAppVersion(Context context) {
        String str;
        p.g(context, "<this>");
        String str2 = appVersion;
        if (str2 != null) {
            return str2;
        }
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Throwable unused) {
            str = null;
        }
        if (str == null) {
            return null;
        }
        appVersion = str;
        return str;
    }

    public static final boolean isDebuggable(Context context) {
        p.g(context, "<this>");
        return (context.getApplicationInfo().flags & 2) != 0;
    }
}
