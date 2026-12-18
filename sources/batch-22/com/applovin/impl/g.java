package com.applovin.impl;

import android.content.Context;
import android.provider.Settings;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class g {
    public static void a(com.applovin.impl.sdk.ad.b bVar, AppLovinFullscreenActivity appLovinFullscreenActivity, com.applovin.impl.sdk.k kVar) {
        String strB = d.b(appLovinFullscreenActivity);
        String strA = d.a(appLovinFullscreenActivity);
        String packageName = appLovinFullscreenActivity.getPackageName();
        boolean z = StringUtils.isValidString(strB) && !strB.equals(packageName);
        boolean z2 = StringUtils.isValidString(strA) && !strA.equals(packageName);
        if (z || z2) {
            Map mapA = a2.a(bVar);
            mapA.put("activity_task_affinity_mismatch", String.valueOf(z));
            mapA.put("base_activity_task_affinity_mismatch", String.valueOf(z2));
            kVar.E().a(y1.l0, "taskAffinityMismatch", mapA);
        }
    }

    public static void a(com.applovin.impl.adview.b bVar, com.applovin.impl.sdk.k kVar) {
        if (bVar == null) {
            return;
        }
        boolean zA = r.a(bVar);
        boolean zA2 = a(bVar.getContext());
        if (zA2 || zA) {
            Map mapA = a2.a(bVar.getCurrentAd());
            mapA.put("can_draw_overlays", String.valueOf(zA2));
            mapA.put("is_ad_view_overlaid", String.valueOf(zA));
            kVar.E().a(y1.l0, "overlayViolation", mapA);
        }
    }

    private static boolean a(Context context) {
        if (k0.e()) {
            return Settings.canDrawOverlays(context);
        }
        return k0.a("android.permission.SYSTEM_ALERT_WINDOW", context);
    }
}
