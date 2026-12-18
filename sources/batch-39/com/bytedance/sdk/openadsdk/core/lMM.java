package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class lMM {
    private static boolean IlO;

    public static void IlO(boolean z) {
        IlO = z;
    }

    public static boolean MY(Context context, String str, com.bytedance.sdk.openadsdk.core.model.oeT oet, int i, String str2, boolean z) {
        try {
            Intent intentIlO = IlO(context, str, oet, i, (PAGNativeAd) null, (com.bytedance.sdk.openadsdk.core.EO.IlO) null, str2, z, true);
            if (!(context instanceof Activity)) {
                intentIlO.addFlags(268435456);
            }
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intentIlO);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.bytedance.sdk");
        p0.startActivity(p1);
    }

    private static com.bytedance.sdk.openadsdk.ea.IlO.MY IlO(int i, com.bytedance.sdk.openadsdk.core.model.oeT oet) {
        com.bytedance.sdk.openadsdk.ea.IlO.MY my = new com.bytedance.sdk.openadsdk.ea.IlO.MY();
        my.IlO(com.bytedance.sdk.openadsdk.tV.MY.IlO.IlO);
        my.IlO(oet);
        my.MY(zLG.IlO(oet));
        my.IlO(i);
        my.IlO(false);
        my.MY(oet.Jz());
        return my;
    }

    public static boolean IlO(Context context, com.bytedance.sdk.openadsdk.core.model.oeT oet, int i, @Nullable PAGNativeAd pAGNativeAd, @Nullable com.bytedance.sdk.openadsdk.core.EO.IlO ilO, String str, @Nullable com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE vce, boolean z, int i2) {
        String strIlO;
        com.bytedance.sdk.openadsdk.tV.EO.IlO(IlO(-1, oet));
        if (context != null && oet != null && i != -1) {
            com.bytedance.sdk.openadsdk.core.model.EV evZTS = oet.zTS();
            HashMap map = new HashMap();
            if (oet.lQ() == 0) {
                map.put("dpl_probability_jump", Boolean.valueOf(i2 >= 11));
            }
            if (i2 != 0 && oet.xJ()) {
                map.put("dsp_click_type", Integer.valueOf(i2));
            }
            if (evZTS != null && !TextUtils.isEmpty(evZTS.IlO())) {
                if (IlO(context, oet, i, str, z, map)) {
                    com.bytedance.sdk.openadsdk.tV.EO.IlO(IlO(2, oet));
                    com.bytedance.sdk.openadsdk.utils.Cc.IlO(oet);
                    return true;
                }
                if (evZTS.EO() != 2 || oet.uI() == 5 || oet.uI() == 15) {
                    if (evZTS.EO() == 1 && !TextUtils.isEmpty(evZTS.MY())) {
                        strIlO = evZTS.MY();
                    } else {
                        strIlO = IlO(oet);
                    }
                } else if (vce != null) {
                    if (!vce.IlO()) {
                        if (vce.Cc()) {
                            com.bytedance.sdk.openadsdk.tV.EO.IlO(oet, str, "open_fallback_url", map);
                            com.bytedance.sdk.openadsdk.tV.EO.IlO(IlO(3, oet));
                            com.bytedance.sdk.openadsdk.utils.Cc.IlO(oet);
                            return true;
                        }
                        strIlO = IlO(evZTS, oet);
                        com.bytedance.sdk.openadsdk.tV.EO.IlO(IlO(3, oet));
                    } else {
                        com.bytedance.sdk.openadsdk.tV.EO.IlO(oet, str, "open_fallback_url", map);
                        com.bytedance.sdk.openadsdk.tV.EO.IlO(IlO(3, oet));
                        com.bytedance.sdk.openadsdk.utils.Cc.IlO(oet);
                        return true;
                    }
                } else {
                    strIlO = IlO(evZTS, oet);
                }
                com.bytedance.sdk.openadsdk.tV.EO.IlO(oet, str, "open_fallback_url", map);
            } else {
                strIlO = IlO(oet);
            }
            String str2 = strIlO;
            if (oet.lQ() == 0 && !TextUtils.isEmpty(str2) && str2.contains("play.google.com/store")) {
                String strSubstring = str2.substring(str2.indexOf("?id=") + 4);
                com.bytedance.sdk.openadsdk.tV.EO.IlO(IlO(4, oet));
                boolean zIlO = com.bytedance.sdk.openadsdk.es.IlO.IlO.tV.IlO(context, str2, strSubstring, str, oet);
                if (zIlO) {
                    com.bytedance.sdk.openadsdk.utils.Cc.IlO(oet);
                }
                return zIlO;
            }
            boolean zIlO2 = IlO(context, oet, i, pAGNativeAd, ilO, str, z, str2);
            if (zIlO2) {
                com.bytedance.sdk.openadsdk.utils.Cc.IlO(oet);
            }
            return zIlO2;
        }
        com.bytedance.sdk.openadsdk.tV.EO.IlO(IlO(1, oet));
        return false;
    }

    private static String IlO(com.bytedance.sdk.openadsdk.core.model.EV ev, com.bytedance.sdk.openadsdk.core.model.oeT oet) {
        if (!TextUtils.isEmpty(ev.MY())) {
            return ev.MY();
        }
        return IlO(oet);
    }

    private static String IlO(com.bytedance.sdk.openadsdk.core.model.oeT oet) {
        if (oet.xJ() && oet.QfH() != null) {
            return oet.QfH().DmF();
        }
        return oet.pFe();
    }

    public static boolean IlO(Context context, com.bytedance.sdk.openadsdk.core.model.oeT oet, int i, String str, boolean z, Map<String, Object> map) {
        if (oet == null) {
            return false;
        }
        com.bytedance.sdk.openadsdk.core.model.EV evZTS = oet.zTS();
        if (evZTS != null && !TextUtils.isEmpty(evZTS.IlO())) {
            if (map == null) {
                map = new HashMap<>();
            }
            Map<String, Object> map2 = map;
            String strIlO = evZTS.IlO();
            if (com.bytedance.sdk.openadsdk.es.IlO.IlO.EO.IlO()) {
                return com.bytedance.sdk.openadsdk.es.IlO.IlO.EO.IlO(context, strIlO, oet, i, map2, z);
            }
            Uri uri = Uri.parse(strIlO);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            if (zLG.lEW(context)) {
                zLG.MY myIlO = zLG.IlO(context, intent);
                if (myIlO.MY > 0) {
                    if (cl.tV().lEW()) {
                        zLG.IlO(oet, str);
                    }
                    if (!(context instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    map2.put("can_query_install", 1);
                    map2.put("matched_count", Integer.valueOf(myIlO.MY));
                    map2.put("url", strIlO);
                    ComponentName componentName = myIlO.IlO;
                    if (componentName != null) {
                        intent.setComponent(componentName);
                    }
                    com.bytedance.sdk.openadsdk.tV.EO.IlO(oet, str, "open_url_app", map2);
                    try {
                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                        com.bytedance.sdk.openadsdk.tV.rp.IlO().IlO(map2).IlO(oet, str);
                        com.bytedance.sdk.openadsdk.tV.EO.IlO("dp_start_act_success", oet, str, map2);
                        return true;
                    } catch (Exception e) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("exception", e.getMessage());
                            jSONObject.put("intent", intent.toString());
                            jSONObject.put("can_query_install", 1);
                        } catch (Exception unused) {
                        }
                        tV.IlO(oet, str, -4, jSONObject);
                        if (!cl.tV().lEW()) {
                            IlO(context, oet.pFe(), oet, i, str, z);
                        }
                        return false;
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("intent", intent.toString());
                    jSONObject2.put("can_query_install", 1);
                } catch (Exception unused2) {
                }
                tV.IlO(oet, str, -3, jSONObject2);
            } else {
                try {
                    if (cl.tV().lEW()) {
                        zLG.IlO(oet, str);
                    }
                    if (!(context instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    map2.put("can_query_install", 0);
                    com.bytedance.sdk.openadsdk.tV.EO.IlO(oet, str, "open_url_app", map2);
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                    com.bytedance.sdk.openadsdk.tV.rp.IlO().IlO(map2).IlO(oet, str);
                    return true;
                } catch (Throwable unused3) {
                }
            }
            return false;
        }
        tV.IlO(oet, str, evZTS == null ? -1 : -2, evZTS != null ? evZTS.tV() : null);
        return false;
    }

    public static boolean IlO(Context context, com.bytedance.sdk.openadsdk.core.model.oeT oet, int i, PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.EO.IlO ilO, String str, boolean z, String str2) {
        if (TextUtils.isEmpty(str2) && !com.bytedance.sdk.openadsdk.core.model.OOq.MY(oet)) {
            com.bytedance.sdk.openadsdk.tV.EO.IlO(IlO(5, oet));
            return false;
        }
        int iJz = oet.Jz();
        if (iJz != 2 && iJz != 8) {
            com.bytedance.sdk.component.utils.MY.IlO(context, IlO(context, str2, oet, i, pAGNativeAd, ilO, str, z), null);
            IlO = false;
            return true;
        }
        return com.bytedance.sdk.openadsdk.utils.vAh.IlO(context, str2, oet, com.bytedance.sdk.openadsdk.tV.MY.IlO.IlO);
    }

    public static boolean IlO(Context context, String str, com.bytedance.sdk.openadsdk.core.model.oeT oet, int i, String str2, boolean z) {
        try {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, IlO(context, str, oet, i, (PAGNativeAd) null, (com.bytedance.sdk.openadsdk.core.EO.IlO) null, str2, z));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static Intent IlO(Context context, String str, com.bytedance.sdk.openadsdk.core.model.oeT oet, int i, @Nullable PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.EO.IlO ilO, String str2, boolean z) {
        return IlO(context, str, oet, i, pAGNativeAd, ilO, str2, z, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Intent IlO(Context context, String str, com.bytedance.sdk.openadsdk.core.model.oeT oet, int i, @Nullable PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.EO.IlO ilO, String str2, boolean z, boolean z2) {
        Intent intent;
        if (!z2 && com.bytedance.sdk.openadsdk.core.model.OOq.MY(oet) && (pAGNativeAd != 0 || ilO != null)) {
            intent = new Intent(context, (Class<?>) TTPlayableLandingPageActivity.class);
            intent.putExtra("ad_pending_download", IlO(oet, z));
            String strRp = com.bytedance.sdk.openadsdk.core.model.OOq.rp(oet);
            if (!TextUtils.isEmpty(strRp)) {
                if (strRp.contains("?")) {
                    str = strRp + "&orientation=portrait";
                } else {
                    str = strRp + "?orientation=portrait";
                }
            }
        } else {
            intent = (z2 || oet.Jz() != 3 || !(oet.vAh() == 2 || (oet.vAh() == 1 && IlO)) || oet.bYL()) ? new Intent(context, (Class<?>) TTLandingPageActivity.class) : new Intent(context, (Class<?>) TTVideoLandingPageLink2Activity.class);
        }
        intent.putExtra("url", str);
        intent.putExtra("gecko_id", oet.tU());
        intent.putExtra("web_title", oet.dm());
        intent.putExtra("sdk_version", 7206);
        intent.putExtra("adid", oet.ED());
        intent.putExtra("log_extra", oet.KT());
        com.bytedance.sdk.openadsdk.multipro.MY.IlO ilOEO = null;
        intent.putExtra("icon_url", oet.HTA() == null ? null : oet.HTA().IlO());
        intent.putExtra("event_tag", str2);
        intent.putExtra("source", i);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            intent.putExtra("multi_process_materialmeta", oet.eDn().toString());
        } else {
            pP.IlO().vCE();
            pP.IlO().IlO(oet);
        }
        if (oet.uI() == 5 || oet.uI() == 15 || oet.uI() == 50) {
            if (pAGNativeAd != 0) {
                if (pAGNativeAd instanceof com.bytedance.sdk.openadsdk.multipro.MY.IlO.IlO) {
                    ilOEO = ((com.bytedance.sdk.openadsdk.multipro.MY.IlO.IlO) pAGNativeAd).vCE();
                } else if (pAGNativeAd instanceof com.bytedance.sdk.openadsdk.IlO.MY.IlO.MY) {
                    ilOEO = ((com.bytedance.sdk.openadsdk.IlO.MY.IlO.MY) pAGNativeAd).MY();
                }
                if (ilOEO != null) {
                    intent.putExtra("multi_process_data", ilOEO.IlO().toString());
                }
            }
            if (ilO != null && ilO.MY() && (ilOEO = ilO.EO()) != null) {
                intent.putExtra("multi_process_data", ilOEO.IlO().toString());
            }
            if (ilOEO != null) {
                intent.putExtra("video_is_auto_play", ilOEO.tV);
                if (com.bytedance.sdk.component.utils.ea.tV()) {
                    ilOEO.IlO().toString();
                }
            }
        }
        return intent;
    }

    private static boolean IlO(com.bytedance.sdk.openadsdk.core.model.oeT oet, boolean z) {
        if (z && oet != null && oet.Jz() == 4) {
            return com.bytedance.sdk.openadsdk.core.model.OOq.MY(oet);
        }
        return false;
    }
}
