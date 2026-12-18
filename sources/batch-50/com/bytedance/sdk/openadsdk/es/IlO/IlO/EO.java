package com.bytedance.sdk.openadsdk.es.IlO.IlO;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.lMM;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.tV.rp;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class EO {
    public static boolean IlO() {
        return com.bytedance.sdk.openadsdk.AXM.IlO.IlO("deeplink_utils_new", 0) == 1;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.bytedance.sdk");
        p0.startActivity(p1);
    }

    public static boolean IlO(Context context, String str, oeT oet, int i, Map<String, Object> map, boolean z) {
        String strIlO = zLG.IlO(oet);
        int i2 = 1;
        com.bytedance.sdk.openadsdk.core.tV.IlO(oet, strIlO, 1, null);
        Intent intentIlO = IlO(context, str, oet);
        if (TextUtils.isEmpty(str) || intentIlO == null) {
            com.bytedance.sdk.openadsdk.core.tV.IlO(oet, strIlO, -2, oet.zTS().tV());
            return false;
        }
        boolean zLEW = zLG.lEW(context);
        if (map == null) {
            map = new HashMap<>();
        }
        if (oet != null && oet.lQ() == 0) {
            map.put("auto_click", Boolean.valueOf(!oet.NV()));
        }
        map.put("can_query_install", Integer.valueOf(zLEW ? 1 : 0));
        map.put("url", str);
        if (zLEW) {
            zLG.MY myIlO = zLG.IlO(context, intentIlO);
            if (myIlO.MY <= 0) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("intent", intentIlO.toString());
                    jSONObject.put("can_query_install", 1);
                } catch (Exception unused) {
                }
                com.bytedance.sdk.openadsdk.core.tV.IlO(oet, strIlO, -3, jSONObject);
                return false;
            }
            try {
                IlO(context, oet, map);
                map.put("matched_count", Integer.valueOf(myIlO.MY));
                ComponentName componentName = myIlO.IlO;
                if (componentName != null) {
                    intentIlO.setComponent(componentName);
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.oeT.EO("DeepLinkUtils", th.getMessage());
            }
        }
        if (cl.tV().lEW()) {
            zLG.IlO(oet, strIlO);
        }
        try {
            com.bytedance.sdk.openadsdk.tV.EO.IlO(oet, strIlO, "open_url_app", map);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intentIlO);
            rp.IlO().IlO(map).IlO(oet, strIlO);
            com.bytedance.sdk.openadsdk.tV.EO.IlO("dp_start_act_success", oet, strIlO, map);
            return true;
        } catch (Throwable th2) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("exception", th2.getMessage());
                jSONObject2.put("intent", intentIlO.toString());
                if (!zLEW) {
                    i2 = 0;
                }
                jSONObject2.put("can_query_install", i2);
            } catch (Exception unused2) {
            }
            com.bytedance.sdk.openadsdk.core.tV.IlO(oet, strIlO, -4, jSONObject2);
            if (zLEW && !cl.tV().lEW()) {
                lMM.IlO(context, oet.pFe(), oet, i, strIlO, z);
            }
            return false;
        }
    }

    private static Intent IlO(Context context, String str, oeT oet) {
        try {
            Uri uri = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            if (oet != null && oet.IWr() != null && !TextUtils.isEmpty(oet.IWr().tV())) {
                intent.setPackage(oet.IWr().tV());
            }
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            return intent;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("DeepLinkUtils", th.getMessage());
            return null;
        }
    }

    private static void IlO(Context context, oeT oet, Map<String, Object> map) {
        if (oet != null && oet.lQ() == 0) {
            map.put("auto_click", Boolean.valueOf(!oet.NV()));
        }
        map.put("can_query_install", Integer.valueOf(zLG.lEW(context) ? 1 : 0));
    }
}
