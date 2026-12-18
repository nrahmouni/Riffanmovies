package com.inmobi.media;

import android.content.Context;
import android.net.Uri;
import androidx.browser.customtabs.CustomTabsIntent;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class n3 {
    public static void safedk_CustomTabsIntent_launchUrl_46a735ad316dd66561bc1347435a4f91(CustomTabsIntent p0, Context p1, Uri p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroidx/browser/customtabs/CustomTabsIntent;->launchUrl(Landroid/content/Context;Landroid/net/Uri;)V");
        if (p2 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p2, "com.inmobi");
        p0.launchUrl(p1, p2);
    }

    public static void a(Context context, CustomTabsIntent customTabsIntent, Uri uri, c2 c2Var, t6 t6Var, Aa aa, String str) {
        int iA;
        wh.p.g(context, "context");
        wh.p.g(customTabsIntent, "customTabsIntent");
        wh.p.g(uri, "uri");
        wh.p.g(aa, "redirectionValidator");
        wh.p.g(str, "api");
        String strA = s3.a(context);
        try {
            if (strA == null) {
                wh.p.f("q3", "access$getLOG_TAG$cp(...)");
                if (c2Var != null) {
                    String string = uri.toString();
                    wh.p.f(string, "toString(...)");
                    c2Var.a(string, str, t6Var);
                    return;
                }
                return;
            }
            customTabsIntent.intent.setFlags(268435456);
            customTabsIntent.intent.setPackage(strA);
            safedk_CustomTabsIntent_launchUrl_46a735ad316dd66561bc1347435a4f91(customTabsIntent, context, uri);
            if (t6Var != null) {
                t6Var.g = "IN_NATIVE";
            }
            if (c2Var != null) {
                c2Var.a(h6.LPStartSuccess, t6Var, (Integer) null);
            }
        } catch (Exception unused) {
            try {
                String string2 = uri.toString();
                wh.p.f(string2, "toString(...)");
                iA = w2.a(context, string2, aa, str);
            } catch (Exception unused2) {
                iA = 9;
            }
            if (t6Var != null) {
                t6Var.g = "EX_NATIVE";
            }
            if (iA == 0 || iA == 1) {
                if (c2Var != null) {
                    c2Var.a(h6.LPStartSuccess, t6Var, (Integer) null);
                }
            } else if (c2Var != null) {
                c2Var.a(h6.LPBrowserOpenFailed, t6Var, Integer.valueOf(iA));
            }
        }
    }
}
