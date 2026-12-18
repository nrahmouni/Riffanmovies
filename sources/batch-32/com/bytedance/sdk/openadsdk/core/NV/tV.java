package com.bytedance.sdk.openadsdk.core.NV;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.DmF;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.rp;
import com.safedk.android.internal.partials.PangleVideoBridge;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class tV {
    private static String IlO = "";

    public static JSONObject IlO(oeT oet, String str) {
        JSONObject jSONObjectEDn = oet.eDn();
        try {
            jSONObjectEDn.put("show_dislike", oet.uF());
            jSONObjectEDn.put("language", rp.MY());
            if ("open_ad".equals(str)) {
                JSONObject jSONObject = new JSONObject();
                String strLEW = DmF.MY().lEW();
                int iDmF = DmF.MY().DmF();
                jSONObject.put("app_name", strLEW);
                jSONObject.put("app_icon_id", "@".concat(String.valueOf(iDmF)));
                jSONObjectEDn.put("open_app_info", jSONObject);
            }
            jSONObjectEDn.put("os", "Android");
            JSONArray jSONArrayEO = EO(oet);
            if (jSONArrayEO != null) {
                jSONObjectEDn.put("dpa_data", jSONArrayEO);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("UgenUtils", new Object[]{"parseUGenDataInfo exception", th.getMessage()});
        }
        return jSONObjectEDn;
    }

    public static boolean IlO(int i) {
        return i == 10 || i == 9;
    }

    public static boolean MY(oeT oet) {
        return oet != null && oet.nvX() == 10;
    }

    private static JSONArray EO(oeT oet) {
        try {
            oeT.IlO ilOUvo = oet.uvo();
            if (ilOUvo == null) {
                return null;
            }
            JSONObject jSONObjectJsonObjectInit = PangleVideoBridge.jsonObjectInit(ilOUvo.EV());
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("original_price", Double.valueOf(jSONObjectJsonObjectInit.optDouble("original_price", 0.0d)));
            jSONObject.putOpt("price_unit", jSONObjectJsonObjectInit.optString("price_unit"));
            jSONObject.putOpt("discount", Double.valueOf(jSONObjectJsonObjectInit.optDouble("discount", 0.0d)));
            jSONObject.putOpt("product_name", jSONObjectJsonObjectInit.optString("dpa_product_name"));
            jSONObject.putOpt("description", jSONObjectJsonObjectInit.optString("dpa_description"));
            JSONArray jSONArrayOptJSONArray = jSONObjectJsonObjectInit.optJSONArray("dpa_images");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                jSONObject.putOpt("image", jSONArrayOptJSONArray.get(0));
            }
            jSONObject.putOpt("brand_name", jSONObjectJsonObjectInit.optString("dpa_brand_name"));
            jSONObject.putOpt("sale_price_i18n", Integer.valueOf(jSONObjectJsonObjectInit.optInt("sale_price_i18n")));
            jSONObject.putOpt("real_price", Double.valueOf(jSONObjectJsonObjectInit.optDouble("real_price", 0.0d)));
            jSONObject.put("button_text", oet.aa());
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArrayOptJSONArray2 = jSONObjectJsonObjectInit.optJSONArray("dpa_related_products");
            if (jSONArrayOptJSONArray2 != null) {
                jSONArray.put(jSONObject);
                for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                    try {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i);
                        jSONObject2.put("button_text", oet.aa());
                        jSONArray.put(jSONObject2);
                    } catch (Throwable unused) {
                    }
                }
            }
            return jSONArray;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static boolean IlO(oeT oet) {
        return oet != null && oet.nvX() == 7;
    }

    public static String IlO() {
        return IlO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r7v10, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r7v5, types: [com.bytedance.sdk.openadsdk.core.model.oeT$IlO] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static JSONObject IlO(oeT oet, com.bytedance.sdk.openadsdk.core.NV.vCE.EO eo) {
        Throwable th;
        eo.IlO("ad");
        String strCl = "";
        IlO = "";
        ?? r4 = 0;
        try {
            ?? Uvo = oet.uvo();
            if (Uvo != 0) {
                strCl = Uvo.cl();
                if (TextUtils.isEmpty(strCl) && !TextUtils.isEmpty(Uvo.zPa()) && !TextUtils.isEmpty(Uvo.vCE())) {
                    strCl = com.bytedance.sdk.openadsdk.core.NV.IlO.MY.IlO().IlO("ad", Uvo.vCE(), Uvo.zPa());
                }
            }
            try {
                if (!TextUtils.isEmpty(strCl)) {
                    try {
                        Uvo = PangleVideoBridge.jsonObjectInit(strCl);
                        try {
                            IlO = "getTemplate success";
                            eo.MY("local");
                            return Uvo;
                        } catch (JSONException unused) {
                            String strConcat = "parse json exception data is ".concat(String.valueOf(strCl));
                            IlO = strConcat;
                            eo.IlO(2, strConcat, "local");
                            return null;
                        }
                    } catch (JSONException unused2) {
                        Uvo = 0;
                    }
                } else {
                    String str = "local data is null id is " + Uvo.vCE() + " md5 is " + Uvo.zPa();
                    IlO = str;
                    eo.IlO(3, str, "net");
                    return null;
                }
            } catch (Throwable th2) {
                r4 = Uvo;
                th = th2;
                String str2 = "get template error " + th.getMessage();
                IlO = str2;
                eo.IlO(2, str2, "local");
                return r4;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
