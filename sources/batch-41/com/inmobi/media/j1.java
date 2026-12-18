package com.inmobi.media;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class j1 {
    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.inmobi");
        p0.startActivity(p1);
    }

    public static boolean a(Context context, String str, Aa aa, String str2, f5 f5Var) {
        wh.p.g(context, "context");
        wh.p.g(str, "url");
        wh.p.g(aa, "redirectionValidator");
        wh.p.g(str2, "api");
        if (f5Var != null) {
            ((g5) f5Var).c("AppstoreLinkHandler", "In appStoreLinkHandled");
        }
        wh.p.g(str, "url");
        if (str.length() != 0) {
            Uri uri = Uri.parse(str);
            if (wh.p.b("market", uri.getScheme()) || wh.p.b("play.google.com", uri.getHost()) || wh.p.b("market.android.com", uri.getHost())) {
                Uri uri2 = Uri.parse(str);
                if (context != null) {
                    try {
                        context.getPackageManager().getPackageInfo("com.android.vending", 0);
                        if (!aa.d()) {
                            aa.a("EX_" + str2);
                            return false;
                        }
                        try {
                            Intent intent = new Intent("android.intent.action.VIEW", uri2);
                            intent.setPackage("com.android.vending");
                            intent.addFlags(268435456);
                            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                            if (f5Var != null) {
                                ((g5) f5Var).c("AppstoreLinkHandler", "Playstore link handled successfully");
                            }
                            return true;
                        } catch (Exception e) {
                            if (f5Var == null) {
                                return false;
                            }
                            ((g5) f5Var).c("AppstoreLinkHandler", Ed.a(e, new StringBuilder("Error message in processing appStoreLinkHandling: ")));
                            return false;
                        }
                    } catch (PackageManager.NameNotFoundException e2) {
                        e2.printStackTrace();
                    }
                }
                int iA = x3.a(context, str, aa, str2, f5Var);
                if (iA != 0 && iA != 1) {
                    return false;
                }
                if (f5Var != null) {
                    ((g5) f5Var).c("AppstoreLinkHandler", "Playstore link handled successfully");
                }
                return true;
            }
        }
        return false;
    }
}
