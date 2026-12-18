package com.yk.e.util;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class CurUtil {
    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public static void adClick(Context context, boolean z, String str) {
        if (z) {
            openGooglePlay(context, parsePakName4Url(str), str);
        } else {
            CoreUtils.openBrowser(context, str);
        }
    }

    public static void openGooglePlay(Context context, String str, String str2) {
        try {
            AdLog.d("openGooglePlay " + str2 + " " + str);
            if (TextUtils.isEmpty(str)) {
                AdLog.d("openGooglePlay for Browser, " + str);
                CoreUtils.openBrowser(context, str2);
            } else {
                AdLog.d("openGooglePlay for market, " + str);
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + str));
                intent.setPackage("com.android.vending");
                intent.addFlags(268435456);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            }
        } catch (Exception e2) {
            AdLog.e("openGooglePlay is error, msg=" + e2.getMessage(), e2);
            CoreUtils.openBrowser(context, str2);
        }
    }

    private static String parsePakName4Url(String str) {
        try {
            if (!str.contains("play.google.com") && !str.contains("id=")) {
                return "";
            }
            int iIndexOf = str.indexOf("id=") + 3;
            int iIndexOf2 = str.indexOf("&", iIndexOf);
            if (iIndexOf2 == -1) {
                iIndexOf2 = str.length();
            }
            return str.substring(iIndexOf, iIndexOf2);
        } catch (Exception e2) {
            AdLog.e("getPakName4Url is error, msg " + e2.getMessage(), e2);
            return "";
        }
    }
}
