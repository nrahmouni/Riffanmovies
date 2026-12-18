package com.bytedance.sdk.openadsdk.core.lEW.IlO;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.DmF;
import com.bytedance.sdk.openadsdk.core.NV.vCE.EO;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.dY;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.model.vAh;
import com.bytedance.sdk.openadsdk.core.model.zPa;
import com.bytedance.sdk.openadsdk.core.rp;
import com.bytedance.sdk.openadsdk.core.vSq;
import com.safedk.android.internal.partials.PangleVideoBridge;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class MY {
    public static String IlO = "https://pag_open_icon_id/appicon.png";
    private static String MY = "";

    public static String IlO() {
        return MY;
    }

    private static String MY(oeT.IlO ilO) {
        com.bytedance.sdk.component.adexpress.IlO.EO.MY myEO;
        if (ilO == null) {
            return "";
        }
        String strDmF = ilO.DmF();
        return (!TextUtils.isEmpty(strDmF) || (myEO = com.bytedance.sdk.component.adexpress.IlO.MY.MY.EO(ilO.vCE())) == null) ? strDmF : myEO.Cc();
    }

    public static boolean MY() {
        return true;
    }

    private static JSONObject EO(oeT oet) {
        JSONObject jSONObject = new JSONObject();
        try {
            vSq.IlO(jSONObject, oet);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static JSONObject IlO(float f, float f2, boolean z, @NonNull oeT oet) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("platform", "android");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", f);
            jSONObject2.put("height", f2);
            if (z) {
                jSONObject2.put("isLandscape", true);
            }
            jSONObject.put("AdSize", jSONObject2);
            if (!(oet instanceof vAh) || !((vAh) oet).dvD()) {
                jSONObject.put("creative", IlO(false, oet));
                jSONObject.put("template_Plugin", MY(oet.uvo()));
                jSONObject.put("diff_template_Plugin", IlO(oet.uvo()));
                return jSONObject;
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject.put("choose_ui_data", jSONObject3);
            com.bytedance.sdk.openadsdk.core.model.IlO.IlO ilOLqZ = ((vAh) oet).LqZ();
            JSONObject jSONObjectMY = ilOLqZ.MY();
            if (TextUtils.isEmpty(ilOLqZ.DmF())) {
                jSONObjectMY.put("data", MY(ilOLqZ));
            }
            jSONObject3.put("tpl_info", jSONObjectMY);
            JSONArray jSONArray = new JSONArray();
            jSONObject.put("creatives", jSONArray);
            for (oeT oet2 : ((vAh) oet).Klw()) {
                JSONObject jSONObjectIlO = IlO(false, oet2);
                if (jSONObjectIlO != null) {
                    jSONObjectIlO.put("template_Plugin", MY(oet2.uvo()));
                    jSONObjectIlO.put("diff_template_Plugin", IlO(oet2.uvo()));
                    jSONArray.put(jSONObjectIlO);
                }
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Map<String, String> MY(oeT oet) {
        HashMap map = null;
        if (oet == null) {
            return null;
        }
        List<zPa> listHg = oet.Hg();
        if (listHg != null && listHg.size() > 0) {
            map = new HashMap();
            for (zPa zpa : listHg) {
                if (zpa != null) {
                    map.put(zpa.IlO(), zpa.Bc());
                }
            }
            zPa zpaHTA = oet.HTA();
            if (zpaHTA != null) {
                map.put(zpaHTA.IlO(), zpaHTA.Bc());
            }
        }
        return map;
    }

    public static JSONObject IlO(oeT oet) {
        Throwable th;
        JSONObject jSONObject = null;
        if (oet == null) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONObject jSONObject3 = new JSONObject();
                vSq.MY(jSONObject3);
                jSONObject3.put("platform", "android");
                jSONObject2.put("xAppInfo", jSONObject3);
                JSONObject jSONObjectMY = vSq.MY(oet);
                jSONObjectMY.put("language", rp.MY());
                jSONObject2.put("xSetting", jSONObjectMY);
                IlO(jSONObject2, oet, false);
                return jSONObject2;
            } catch (Throwable th2) {
                th = th2;
                jSONObject = jSONObject2;
                th.getMessage();
                return jSONObject;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static void IlO(JSONObject jSONObject, oeT oet, boolean z) {
        if (oet == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String strRv = oet.rv();
        if (strRv != null) {
            try {
                if (jSONObject.has("raw_response_info")) {
                    jSONObject.remove("raw_response_info");
                }
                JSONObject jSONObjectJsonObjectInit = PangleVideoBridge.jsonObjectInit(strRv);
                JSONArray jSONArrayOptJSONArray = jSONObjectJsonObjectInit.optJSONArray("creatives");
                if (z && jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    jSONArrayOptJSONArray.remove(0);
                }
                jSONObject.put("xRestCreatives", jSONArrayOptJSONArray);
                jSONObjectJsonObjectInit.remove("creatives");
                jSONObject.put("xRestResponse", jSONObjectJsonObjectInit);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.oeT.IlO("TemplateUtils", "filterTemplateInfo", th);
            }
        }
    }

    public static JSONObject IlO(float f, float f2, boolean z, @NonNull oeT oet, String str, EO eo) {
        MY = "";
        JSONObject jSONObjectEDn = null;
        if (oet == null) {
            return null;
        }
        try {
            jSONObjectEDn = oet.eDn();
            IlO(jSONObjectEDn, oet, str);
            JSONObject jSONObjectMY = vSq.MY(oet);
            jSONObjectMY.put("language", rp.MY());
            jSONObjectEDn.put("xSetting", jSONObjectMY);
            jSONObjectEDn.put("xAdInfo", IlO(str, EO(oet), oet));
            JSONObject jSONObject = new JSONObject();
            vSq.MY(jSONObject);
            jSONObject.put("platform", "android");
            jSONObjectEDn.put("xAppInfo", jSONObject);
            IlO(jSONObjectEDn, oet, true);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", f);
            jSONObject2.put("height", f2);
            if (z) {
                jSONObject2.put("isLandscape", true);
            }
            jSONObjectEDn.put("xSize", jSONObject2);
            if (eo != null) {
                eo.IlO("adv3");
            }
            dY dYVarEa = oet.Ea();
            if (dYVarEa != null) {
                String strTV = dYVarEa.tV();
                if (!TextUtils.isEmpty(strTV)) {
                    jSONObjectEDn.put("xTemplate", PangleVideoBridge.jsonObjectInit(strTV));
                    MY = "getTemplate success by local data";
                    if (eo != null) {
                        eo.MY("local");
                    }
                } else {
                    String strIlO = com.bytedance.sdk.openadsdk.core.NV.IlO.MY.IlO().IlO("adv3", dYVarEa.IlO(), dYVarEa.MY());
                    if (!TextUtils.isEmpty(strIlO)) {
                        jSONObjectEDn.put("xTemplate", PangleVideoBridge.jsonObjectInit(strIlO));
                        MY = "getTemplate success by db data";
                        if (eo != null) {
                            eo.MY("local");
                        }
                    } else {
                        String str2 = "local db data is null id is " + dYVarEa.IlO() + " md5 is " + dYVarEa.MY();
                        MY = str2;
                        if (eo != null) {
                            eo.IlO(3, str2, "net");
                        }
                    }
                }
            }
        } catch (Exception e) {
            String str3 = "load template exception " + e.getMessage();
            MY = str3;
            if (eo != null) {
                eo.IlO(3, str3, "net");
            }
        }
        return jSONObjectEDn;
    }

    private static void IlO(JSONObject jSONObject, oeT oet, String str) {
        com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY myFdM;
        if (oet == null || jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.has("h265_video")) {
                jSONObject.remove("h265_video");
            }
            if (!jSONObject.has("video") || (myFdM = oet.fdM()) == null) {
                return;
            }
            JSONObject jSONObjectCL = myFdM.cL();
            if (jSONObjectCL != null) {
                if ("open_ad".equals(str)) {
                    jSONObjectCL.put("video_duration", cl.tV().oeT(String.valueOf(oet.hFV())));
                } else {
                    jSONObjectCL.put("video_duration", myFdM.vCE() * ((double) myFdM.oeT()));
                }
            }
            jSONObject.put("video", jSONObjectCL);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private static JSONObject IlO(String str, JSONObject jSONObject, oeT oet) {
        if (oet == null) {
            return jSONObject;
        }
        try {
            if ("open_ad".equals(str)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("app_name", DmF.MY().lEW());
                int iDmF = DmF.MY().DmF();
                if (iDmF != 0) {
                    int iNvX = oet.nvX();
                    if (9 == iNvX) {
                        jSONObject2.put("app_icon", IlO);
                    } else if (10 == iNvX) {
                        jSONObject2.put("app_icon", "@".concat(String.valueOf(iDmF)));
                    }
                }
                jSONObject.put("open_app_info", jSONObject2);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static JSONObject IlO(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            return jSONObject;
        }
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject3;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("keys");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    if (jSONObject.has(strOptString)) {
                        jSONObject3.put(strOptString, jSONObject.opt(strOptString));
                    }
                }
                jSONObject3.put("xSetting", jSONObject.opt("xSetting"));
                jSONObject3.put("xAdInfo", jSONObject.opt("xAdInfo"));
                jSONObject3.put("xAppInfo", jSONObject.opt("xAppInfo"));
                jSONObject3.put("xSize", jSONObject.opt("xSize"));
                jSONObject3.put("dynamic_configs", jSONObject.opt("dynamic_configs"));
                jSONObject3.put("xTemplate", jSONObject.opt("xTemplate"));
                jSONObject3.put("xRestCreatives", jSONObject.opt("xRestCreatives"));
                jSONObject3.put("xRestResponse", jSONObject.opt("xRestResponse"));
                return jSONObject3;
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static String IlO(oeT.IlO ilO) {
        return ilO != null ? ilO.NV() : "";
    }

    public static JSONObject IlO(boolean z, @NonNull oeT oet) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("button_text", oet.aa());
            if (oet.HTA() != null) {
                if (oet.HTA() != null && !TextUtils.isEmpty(oet.HTA().IlO())) {
                    jSONObject.put("icon", oet.HTA().IlO());
                } else {
                    jSONObject.put("icon", "");
                }
            }
            JSONArray jSONArray = new JSONArray();
            if (oet.Hg() != null) {
                for (int i = 0; i < oet.Hg().size(); i++) {
                    zPa zpa = (zPa) oet.Hg().get(i);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("height", zpa.EO());
                    jSONObject2.put("width", zpa.MY());
                    jSONObject2.put("url", zpa.IlO());
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("image", jSONArray);
            jSONObject.put("image_mode", oet.uI());
            jSONObject.put("interaction_type", oet.Jz());
            jSONObject.put("interaction_method", oet.kBB());
            jSONObject.put("is_compliance_template", MY());
            jSONObject.put("title", oet.dm());
            jSONObject.put("description", oet.gm());
            jSONObject.put("source", oet.hL());
            JSONObject jSONObject3 = new JSONObject();
            com.bytedance.sdk.openadsdk.core.model.cl clVarZPa = oet.zPa();
            if (clVarZPa == null) {
                clVarZPa = new com.bytedance.sdk.openadsdk.core.model.cl();
            }
            jSONObject3.put("ceiling_time", clVarZPa.tV());
            jSONObject3.put("ceiling_ratio", clVarZPa.Cc());
            jSONObject3.put("expand_ratio", clVarZPa.vCE());
            jSONObject.put("interaction_params", jSONObject3);
            if (oet.VH() != null) {
                jSONObject.put("comment_num", oet.VH().Cc());
                jSONObject.put("score", oet.VH().tV());
                jSONObject.put("app_size", oet.VH().vCE());
                jSONObject.put("app", oet.VH().lEW());
            }
            com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY myFdM = oet.fdM();
            if (myFdM != null) {
                JSONObject jSONObjectCL = myFdM.cL();
                jSONObjectCL.put("video_duration", myFdM.vCE() * ((double) myFdM.oeT()));
                jSONObject.put("video", jSONObjectCL);
            }
            if (oet.uvo() != null) {
                jSONObject.put("dynamic_creative", oet.uvo().EV());
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String IlO(oeT oet, String str) {
        List<zPa> listHg;
        if (oet != null && (listHg = oet.Hg()) != null && listHg.size() > 0) {
            for (zPa zpa : listHg) {
                if (zpa != null && TextUtils.equals(str, zpa.IlO())) {
                    return zpa.Bc();
                }
            }
        }
        return null;
    }
}
