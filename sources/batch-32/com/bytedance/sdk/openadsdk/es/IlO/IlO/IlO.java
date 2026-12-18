package com.bytedance.sdk.openadsdk.es.IlO.IlO;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.tV.rp;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class IlO extends tV {
    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.bytedance.sdk");
        p0.startActivity(p1);
    }

    public boolean IlO() {
        if (((tV) this).IlO == null) {
            return false;
        }
        HashMap map = null;
        oeT oet = ((tV) this).MY;
        if (oet != null && oet.lQ() == 0) {
            map = new HashMap();
            map.put("dpl_probability_jump", Boolean.valueOf(((tV) this).vCE >= 11));
        }
        return IlO(((tV) this).MY, ((tV) this).IlO.EO(), EO(), ((tV) this).EO, map);
    }

    public boolean MY() {
        com.bytedance.sdk.openadsdk.core.tV.IlO(((tV) this).MY, ((tV) this).EO, 1, null);
        if (((tV) this).MY.zTS() != null) {
            HashMap map = new HashMap();
            oeT oet = ((tV) this).MY;
            if (oet != null && oet.lQ() == 0) {
                map.put("dpl_probability_jump", Boolean.valueOf(((tV) this).vCE >= 11));
            }
            if (IlO(((tV) this).MY.zTS().IlO(), EO(), ((tV) this).EO, ((tV) this).MY, map)) {
                return true;
            }
            if (!((tV) this).tV || ((tV) this).Cc.get()) {
                ((tV) this).tV = true;
                IlO(((tV) this).MY, map);
                com.bytedance.sdk.openadsdk.tV.EO.IlO(((tV) this).MY, ((tV) this).EO, "open_fallback_url", map);
            }
        } else {
            com.bytedance.sdk.openadsdk.core.tV.IlO(((tV) this).MY, ((tV) this).EO, -1, null);
        }
        return false;
    }

    public IlO(Context context, oeT oet, String str) {
        super(context, oet, str);
    }

    public static boolean IlO(oeT oet, String str, Context context, String str2, Map<String, Object> map) {
        Intent intentIlO;
        if (oet != null && oet.aP() == 0) {
            return false;
        }
        try {
            if (TextUtils.isEmpty(str) || (intentIlO = zLG.IlO(context, str)) == null) {
                return false;
            }
            intentIlO.putExtra("START_ONLY_FOR_ANDROID", true);
            if (!(context instanceof Activity)) {
                intentIlO.addFlags(268435456);
            }
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intentIlO);
            if (map == null) {
                map = new HashMap<>();
            }
            IlO(oet, map);
            com.bytedance.sdk.openadsdk.tV.EO.IlO(oet, str2, "click_open", map);
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    private static void IlO(oeT oet, Map<String, Object> map) {
        if (map == null) {
            return;
        }
        if (oet != null && oet.lQ() == 0) {
            map.put("auto_click", Boolean.valueOf(!oet.NV()));
        }
        map.put("can_query_install", 0);
    }

    public static boolean IlO(String str, Context context, String str2, oeT oet, Map<String, Object> map) {
        Throwable th;
        Intent intent = null;
        try {
            if (!TextUtils.isEmpty(str)) {
                Uri uri = Uri.parse(str);
                Intent intent2 = new Intent("android.intent.action.VIEW");
                try {
                    intent2.setData(uri);
                    if (!(context instanceof Activity)) {
                        intent2.addFlags(268435456);
                    }
                    if (map == null) {
                        map = new HashMap<>();
                    }
                    IlO(oet, map);
                    map.put("url", str);
                    com.bytedance.sdk.openadsdk.tV.EO.IlO(oet, str2, "open_url_app", map);
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent2);
                    rp.IlO().IlO(map).IlO(oet, str2);
                    com.bytedance.sdk.openadsdk.tV.EO.IlO("dp_start_act_success", oet, str2, map);
                    return true;
                } catch (Throwable th2) {
                    th = th2;
                    intent = intent2;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("exception", th.getMessage());
                        if (intent != null) {
                            jSONObject.put("intent", intent.toString());
                        }
                        jSONObject.put("can_query_install", 0);
                    } catch (Exception unused) {
                    }
                    com.bytedance.sdk.openadsdk.core.tV.IlO(oet, str2, -4, jSONObject);
                    return false;
                }
            }
            com.bytedance.sdk.openadsdk.core.tV.IlO(oet, str2, -2, null);
            return false;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
