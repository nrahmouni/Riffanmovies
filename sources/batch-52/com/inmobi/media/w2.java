package com.inmobi.media;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class w2 {
    public static final /* synthetic */ int a = 0;

    public static boolean a(Context context, String str) {
        if (str != null) {
            if (context == null) {
                Uri uri = Uri.parse(str);
                wh.p.f(uri, "parse(...)");
                return a(uri);
            }
            try {
                if (new Intent("android.intent.action.VIEW", Uri.parse(str)).resolveActivity(context.getPackageManager()) != null) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static final String b(Context context, r7 r7Var, String str, String str2) {
        String stringExtra;
        if (y2.a(str)) {
            wh.p.d(str);
            return a(context, r7Var, str, (String) null);
        }
        try {
            Uri uri = Uri.parse(str2);
            try {
                stringExtra = Intent.parseUri(str2, 1).getStringExtra("browser_fallback_url");
            } catch (URISyntaxException unused) {
                wh.p.f("w2", "TAG");
                stringExtra = null;
            }
            if (wh.p.b("intent", uri.getScheme()) && y2.a(stringExtra)) {
                String strDecode = URLDecoder.decode(stringExtra, "UTF-8");
                wh.p.f(strDecode, "decode(...)");
                return a(context, r7Var, strDecode, (String) null);
            }
        } catch (Exception unused2) {
            wh.p.f("w2", "TAG");
        }
        return null;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.inmobi");
        p0.startActivity(p1);
    }

    public static int a(Context context, String str, ResolveInfo resolveInfo, Aa aa, String str2) throws URISyntaxException {
        wh.p.g(str, "url");
        wh.p.g(aa, "redirectionValidator");
        wh.p.g(str2, "api");
        if (context == null) {
            return 7;
        }
        if (!aa.d()) {
            aa.a("EX_" + str2);
            return 8;
        }
        Intent uri = Intent.parseUri(str, 3);
        wh.p.f(uri, "parseUri(...)");
        if ((resolveInfo != null ? resolveInfo.activityInfo : null) != null) {
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if ((activityInfo != null ? activityInfo.packageName : null) != null) {
                if ((activityInfo != null ? activityInfo.name : null) != null) {
                    uri.setClassName(activityInfo.packageName, activityInfo.name);
                }
            }
        }
        uri.setFlags(268435456);
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, uri);
        return 0;
    }

    public static ArrayList b(Context context, String str) throws URISyntaxException {
        wh.p.g(str, "url");
        ArrayList arrayList = new ArrayList();
        if (str.length() == 0 || context == null) {
            return arrayList;
        }
        Intent uri = Intent.parseUri(str, 3);
        wh.p.f(uri, "parseUri(...)");
        List<ResolveInfo> listQueryIntentActivityOptions = context.getPackageManager().queryIntentActivityOptions((ComponentName) null, (Intent[]) null, uri, 0);
        wh.p.f(listQueryIntentActivityOptions, "queryIntentActivityOptions(...)");
        for (ResolveInfo resolveInfo : listQueryIntentActivityOptions) {
            if (resolveInfo.activityInfo.exported) {
                wh.p.d(resolveInfo);
                arrayList.add(resolveInfo);
            }
        }
        return arrayList;
    }

    public static int a(Context context, String str, Aa aa, String str2) throws URISyntaxException {
        wh.p.g(str, "url");
        wh.p.g(aa, "redirectionValidator");
        wh.p.g(str2, "api");
        if (context == null) {
            return 7;
        }
        if (!aa.d()) {
            aa.a("EX_" + str2);
            return 8;
        }
        String stringExtra = null;
        try {
            Intent uri = Intent.parseUri(str, 0);
            uri.setFlags(268435456);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, uri);
            return 0;
        } catch (ActivityNotFoundException e) {
            Uri uri2 = Uri.parse(str);
            try {
                stringExtra = Intent.parseUri(str, 1).getStringExtra("browser_fallback_url");
            } catch (URISyntaxException unused) {
                wh.p.f("w2", "TAG");
            }
            if (wh.p.b("intent", uri2.getScheme()) && stringExtra != null && stringExtra.length() != 0) {
                return a(context, stringExtra, aa, str2);
            }
            throw e;
        } catch (NullPointerException e2) {
            Uri uri3 = Uri.parse(str);
            try {
                stringExtra = Intent.parseUri(str, 1).getStringExtra("browser_fallback_url");
            } catch (URISyntaxException unused2) {
                wh.p.f("w2", "TAG");
            }
            if (wh.p.b("intent", uri3.getScheme()) && stringExtra != null && stringExtra.length() != 0) {
                return a(context, stringExtra, aa, str2);
            }
            throw e2;
        }
    }

    public static String a(Context context, r7 r7Var, String str, String str2) {
        wh.p.g(str, "url");
        wh.p.g(r7Var, "redirectionValidator");
        wh.p.g("NATIVE", "api");
        if (context == null) {
            return null;
        }
        r7Var.getClass();
        try {
            Intent uri = Intent.parseUri(str, 0);
            if (uri.resolveActivity(context.getPackageManager()) != null) {
                uri.setFlags(268435456);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, uri);
            } else {
                wh.p.f("w2", "TAG");
                str = b(context, r7Var, str2, str);
            }
            return str;
        } catch (Exception unused) {
            wh.p.f("w2", "TAG");
            return b(context, r7Var, str2, str);
        }
    }

    public static boolean a(Uri uri) {
        wh.p.g(uri, "uri");
        return wh.p.b("http", uri.getScheme()) || wh.p.b("https", uri.getScheme());
    }

    public static boolean a(String str) {
        wh.p.g(str, "url");
        Uri uri = Uri.parse(str);
        wh.p.d(uri);
        return (!a(uri) || wh.p.b("play.google.com", uri.getHost()) || wh.p.b("market.android.com", uri.getHost()) || wh.p.b("market", uri.getScheme())) ? false : true;
    }
}
