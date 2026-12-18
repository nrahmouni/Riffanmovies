package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.browser.customtabs.CustomTabsSession;
import com.bytedance.sdk.openadsdk.activity.TTBaseActivity;
import com.bytedance.sdk.openadsdk.core.act.AdActAction;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class vAh {
    /* JADX INFO: Access modifiers changed from: private */
    public static com.bytedance.sdk.openadsdk.ea.IlO.MY MY(String str, int i, com.bytedance.sdk.openadsdk.core.model.oeT oet) {
        com.bytedance.sdk.openadsdk.ea.IlO.MY my = new com.bytedance.sdk.openadsdk.ea.IlO.MY();
        my.IlO(str);
        my.IlO(oet);
        my.MY(zLG.IlO(oet));
        my.IlO(i);
        my.IlO(false);
        my.MY(oet.Jz());
        return my;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.bytedance.sdk");
        p0.startActivity(p1);
    }

    public static boolean IlO(Context context, final String str, final com.bytedance.sdk.openadsdk.core.model.oeT oet, final String str2) {
        if (context instanceof Activity) {
            if (!IlO((Activity) context)) {
                context = null;
            }
        } else {
            Activity activityMY = com.bytedance.sdk.openadsdk.core.ea.IlO().Cc().MY();
            if (activityMY != null && IlO(activityMY)) {
                context = activityMY;
            }
        }
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.cl.IlO();
        }
        if (context == null) {
            return false;
        }
        final String strIlO = zLG.IlO(oet);
        if (!com.bytedance.sdk.component.utils.xF.IlO(str)) {
            com.bytedance.sdk.openadsdk.tV.EO.IlO(MY(str2, 5, oet));
            return false;
        }
        final String strMY = com.bytedance.sdk.openadsdk.core.model.oeT.MY(context, oet);
        if (!TextUtils.isEmpty(strMY)) {
            try {
                final CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder();
                builder.setUrlBarHidingEnabled(false);
                builder.setShareState(2);
                final Context context2 = context;
                new AdActAction(context, oet, str2, str).IlO(new AdActAction.BindCustomTabsServiceCallback() { // from class: com.bytedance.sdk.openadsdk.utils.vAh.1
                    @Override // com.bytedance.sdk.openadsdk.core.act.AdActAction.BindCustomTabsServiceCallback
                    public void onBindFail(int i, String str3) {
                        com.bytedance.sdk.openadsdk.ea.IlO.MY MY = vAh.MY(str2, i, oet);
                        MY.EO(str3);
                        com.bytedance.sdk.openadsdk.tV.EO.IlO(MY);
                        vAh.MY(context2, str, oet, str2, strIlO);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.act.AdActAction.BindCustomTabsServiceCallback
                    public void onBindSuccess(CustomTabsSession customTabsSession) {
                        try {
                            if (customTabsSession != null) {
                                builder.setSession(customTabsSession);
                            }
                            CustomTabsIntent customTabsIntentBuild = builder.build();
                            if (!(context2 instanceof Activity)) {
                                customTabsIntentBuild.intent.addFlags(268435456);
                            }
                            com.bytedance.sdk.openadsdk.core.act.EO.IlO(context2, strMY, customTabsIntentBuild, Uri.parse(str));
                            Context context3 = context2;
                            if (context3 instanceof TTBaseActivity) {
                                ((TTBaseActivity) context3).MY(true);
                            }
                            com.bytedance.sdk.openadsdk.ea.IlO.MY MY = vAh.MY(str2, 100, oet);
                            MY.IlO(true);
                            MY.MY(8);
                            com.bytedance.sdk.openadsdk.tV.EO.IlO(MY);
                        } catch (Throwable th) {
                            String message = th.getMessage();
                            com.bytedance.sdk.component.utils.oeT.EO("OpenUtils", message);
                            com.bytedance.sdk.openadsdk.ea.IlO.MY MY2 = vAh.MY(str2, 13, oet);
                            MY2.EO(message);
                            com.bytedance.sdk.openadsdk.tV.EO.IlO(MY2);
                            vAh.MY(context2, str, oet, str2, strIlO);
                        }
                    }
                });
                return true;
            } catch (Throwable th) {
                String message = th.getMessage();
                com.bytedance.sdk.component.utils.oeT.EO("OpenUtils", message);
                com.bytedance.sdk.openadsdk.ea.IlO.MY MY = MY(str2, 12, oet);
                MY.EO(message);
                com.bytedance.sdk.openadsdk.tV.EO.IlO(MY);
                return MY(context, str, oet, str2, strIlO);
            }
        }
        return MY(context, str, oet, str2, strIlO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean MY(Context context, String str, com.bytedance.sdk.openadsdk.core.model.oeT oet, String str2, String str3) {
        Intent intent = new Intent("android.intent.action.VIEW");
        try {
            intent.setData(Uri.parse(str));
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            try {
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                com.bytedance.sdk.openadsdk.ea.IlO.MY MY = MY(str2, 100, oet);
                MY.IlO(true);
                MY.MY(2);
                com.bytedance.sdk.openadsdk.tV.EO.IlO(MY);
                return true;
            } catch (Throwable th) {
                String message = th.getMessage();
                com.bytedance.sdk.openadsdk.ea.IlO.MY MY2 = MY(str2, 7, oet);
                MY2.EO(message);
                MY2.MY(2);
                com.bytedance.sdk.openadsdk.tV.EO.IlO(MY2);
                return false;
            }
        } catch (Throwable th2) {
            String message2 = th2.getMessage();
            com.bytedance.sdk.openadsdk.ea.IlO.MY MY3 = MY(str2, 6, oet);
            MY3.EO(message2);
            MY3.MY(2);
            com.bytedance.sdk.openadsdk.tV.EO.IlO(MY3);
            return false;
        }
    }

    public static boolean IlO(String str) {
        return !TextUtils.isEmpty(str);
    }

    public static boolean IlO(Activity activity) {
        return (activity == null || activity.isDestroyed() || activity.isFinishing()) ? false : true;
    }

    public static boolean MY(Context context, String str, com.bytedance.sdk.openadsdk.core.model.oeT oet, String str2) {
        if (context instanceof Activity) {
            if (!IlO((Activity) context)) {
                context = null;
            }
        } else {
            Activity activityMY = com.bytedance.sdk.openadsdk.core.ea.IlO().Cc().MY();
            if (activityMY != null && IlO(activityMY)) {
                context = activityMY;
            }
        }
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.cl.IlO();
        }
        Context context2 = context;
        if (context2 == null || !IlO(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        HashMap map = new HashMap();
        map.put("deeplink_url", str);
        map.put("jsb_deeplink", 1);
        if (com.bytedance.sdk.openadsdk.es.IlO.IlO.EO.IlO()) {
            return com.bytedance.sdk.openadsdk.es.IlO.IlO.EO.IlO(context2, str, oet, zLG.MY(oet), map, true);
        }
        try {
            if (!(context2 instanceof Activity)) {
                intent.addFlags(268435456);
            }
            com.bytedance.sdk.openadsdk.tV.EO.IlO(oet, str2, "open_url_app", map);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context2, intent);
            com.bytedance.sdk.openadsdk.tV.rp.IlO().IlO(map).IlO(oet, str2);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
