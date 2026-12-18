package com.bytedance.sdk.openadsdk.core;

import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.safedk.android.internal.partials.PangleVideoBridge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class MY {
    private static FilterWord Cc(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            FilterWord filterWord = new FilterWord();
            filterWord.setId(jSONObject.optString(FacebookMediationAdapter.KEY_ID));
            filterWord.setName(jSONObject.optString("name"));
            filterWord.setIsSelected(jSONObject.optBoolean("is_selected"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("options");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    FilterWord filterWordCc = Cc(jSONArrayOptJSONArray.optJSONObject(i));
                    if (filterWordCc != null && filterWordCc.isValid()) {
                        filterWord.addOption(filterWordCc);
                    }
                }
            }
            return filterWord;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static com.bytedance.sdk.openadsdk.core.NV.Bc.IlO EO(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.NV.Bc.IlO ilO = new com.bytedance.sdk.openadsdk.core.NV.Bc.IlO();
        ilO.IlO(jSONObject.optString(FacebookMediationAdapter.KEY_ID));
        ilO.MY(jSONObject.optString("md5"));
        ilO.EO(jSONObject.optString("url"));
        return ilO;
    }

    @Nullable
    public static Pair<com.bytedance.sdk.openadsdk.core.model.IlO, ArrayList<Integer>> IlO(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.pP pPVar, com.bytedance.sdk.openadsdk.core.model.EO eo) {
        int i;
        if (jSONObject == null) {
            return null;
        }
        try {
            com.bytedance.sdk.openadsdk.core.model.IlO ilO = new com.bytedance.sdk.openadsdk.core.model.IlO();
            ilO.IlO(jSONObject.optString("request_id"));
            ilO.IlO(jSONObject.optInt("ret"));
            int i2 = 0;
            ilO.MY(jSONObject.optInt("multi_ad_style", 0));
            ilO.MY(jSONObject.optString("message"));
            String strOptString = jSONObject.optString("gdid_encrypted");
            if (jSONObject.has("choose_ui_data")) {
                ilO.MY(jSONObject.optJSONObject("choose_ui_data"));
                ilO.IlO(true);
            }
            ilO.IlO(com.bytedance.sdk.openadsdk.core.model.AXM.IlO(jSONObject.optJSONObject("loop_config")));
            String strOptString2 = jSONObject.optString("auction_price");
            if (ilO.EO() != 0) {
                return null;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("creatives");
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                ArrayList arrayList2 = ilO.hp() ? new ArrayList() : null;
                int i3 = 0;
                while (i3 < jSONArrayOptJSONArray.length()) {
                    com.bytedance.sdk.openadsdk.core.model.oeT oetIlO = IlO(jSONArrayOptJSONArray.optJSONObject(i3), adSlot, pPVar);
                    if (oetIlO != null && ilO.hp()) {
                        if (oetIlO.vAh() == 30 || oetIlO.vAh() == 39 || oetIlO.vAh() == 40 || oetIlO.vAh() == 41) {
                            oetIlO.DmF(true);
                        } else {
                            ilO.MY(0);
                            arrayList2 = null;
                        }
                    }
                    int iIlO = IlO(oetIlO);
                    if (iIlO != 200) {
                        if (oetIlO != null) {
                            com.bytedance.sdk.openadsdk.tV.EO.MY(oetIlO, zLG.EO(oetIlO.fHv()), iIlO);
                        } else {
                            com.bytedance.sdk.openadsdk.tV.EO.MY(null, "", iIlO);
                        }
                        arrayList.add(Integer.valueOf(iIlO));
                        if (arrayList2 != null && oetIlO != null) {
                            arrayList2.add(new IlO(oetIlO.Jm(), iIlO));
                        }
                        if (oetIlO == null || !(oetIlO.vAh() == 39 || oetIlO.vAh() == 41)) {
                            i = 0;
                        } else {
                            i = 0;
                            ilO.MY(0);
                        }
                        jSONArrayOptJSONArray.remove(i3);
                        i3--;
                    } else {
                        i = 0;
                        oetIlO.DmF(strOptString2);
                        if (!TextUtils.isEmpty(strOptString)) {
                            oetIlO.tl(strOptString);
                        }
                        ilO.IlO(oetIlO);
                    }
                    i3++;
                    i2 = i;
                }
                int i5 = i2;
                List listTV = ilO.tV();
                if (listTV != null) {
                    int size = listTV.size();
                    jSONObject.put("creatives", jSONArrayOptJSONArray);
                    for (int i6 = i5; i6 < size; i6++) {
                        com.bytedance.sdk.openadsdk.core.model.oeT oet = (com.bytedance.sdk.openadsdk.core.model.oeT) listTV.get(i6);
                        if (oet != null) {
                            oet.vSq(jSONObject.toString());
                        }
                    }
                }
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    IlO((ArrayList<IlO>) arrayList2);
                }
                i2 = length;
            }
            IlO(i2, ilO, (ArrayList<Integer>) arrayList, eo);
            return new Pair<>(ilO, arrayList);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("TTAD.AdInfoFactory", th.getMessage());
            return null;
        }
    }

    private static boolean IlO(int i) {
        return i == 2 || i == 3 || i == 8;
    }

    public static AdSlot MY(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("mCodeId", "");
        int iOptInt = jSONObject.optInt("mImgAcceptedWidth", 0);
        int iOptInt2 = jSONObject.optInt("mImgAcceptedHeight", 0);
        float fOptDouble = (float) jSONObject.optDouble("mExpressViewAcceptedWidth", 0.0d);
        float fOptDouble2 = (float) jSONObject.optDouble("mExpressViewAcceptedHeight", 0.0d);
        int iOptInt3 = jSONObject.optInt("mAdCount", 6);
        boolean zOptBoolean = jSONObject.optBoolean("mSupportDeepLink", true);
        String strOptString2 = jSONObject.optString("mRewardName", "");
        int iOptInt4 = jSONObject.optInt("mRewardAmount", 0);
        String strOptString3 = jSONObject.optString("mMediaExtra", "");
        String strOptString4 = jSONObject.optString("mUserID", "");
        jSONObject.optInt("mOrientation", 2);
        int iOptInt5 = jSONObject.optInt("mNativeAdType", 0);
        boolean zOptBoolean2 = jSONObject.optBoolean("mIsAutoPlay", false);
        boolean zOptBoolean3 = jSONObject.optBoolean("mIsExpressAd", false);
        String strOptString5 = jSONObject.optString("mBidAdm", "");
        return new AdSlot.Builder().setCodeId(strOptString).setImageAcceptedSize(iOptInt, iOptInt2).setExpressViewAcceptedSize(fOptDouble, fOptDouble2).setAdCount(iOptInt3).setSupportDeepLink(zOptBoolean).setRewardName(strOptString2).setRewardAmount(iOptInt4).setMediaExtra(strOptString3).setUserID(strOptString4).setNativeAdType(iOptInt5).setIsAutoPlay(zOptBoolean2).isExpressAd(zOptBoolean3).withBid(strOptString5).setDurationSlotType(jSONObject.optInt("mDurationSlotType", 0)).build();
    }

    private static com.bytedance.sdk.openadsdk.core.model.Cc tV(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("splash_clickarea", 2);
        int iOptInt2 = jSONObject.optInt("splash_layout_id", 1);
        long jOptLong = jSONObject.optLong("load_wait_time", 0L);
        long j = jOptLong >= 0 ? jOptLong : 0L;
        int iOptInt3 = jSONObject.optInt("skip_time", -1);
        com.bytedance.sdk.openadsdk.core.model.Cc cc = new com.bytedance.sdk.openadsdk.core.model.Cc();
        cc.MY(iOptInt);
        cc.EO(iOptInt2);
        cc.IlO(j);
        cc.IlO(iOptInt3);
        return cc;
    }

    public static class IlO {
        public String IlO;
        public int MY;

        public IlO(String str, int i) {
            this.IlO = str;
            this.MY = i;
        }
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.xF Bc(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.xF xFVar = new com.bytedance.sdk.openadsdk.core.model.xF();
        if (jSONObject == null) {
            xFVar.IlO(10L);
            xFVar.MY(20L);
            xFVar.EO(10L);
            xFVar.tV(20L);
            xFVar.IlO("");
            return xFVar;
        }
        xFVar.IlO(jSONObject.optLong("onlylp_loading_maxtime", 10L));
        xFVar.MY(jSONObject.optLong("straight_lp_showtime", 20L));
        xFVar.EO(jSONObject.optLong("onlyagg_loading_maxtime", 10L));
        xFVar.tV(jSONObject.optLong("straight_agg_showtime", 20L));
        xFVar.IlO(jSONObject.optString("loading_text", ""));
        return xFVar;
    }

    private static com.bytedance.sdk.openadsdk.core.model.vCE DmF(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.vCE vce = new com.bytedance.sdk.openadsdk.core.model.vCE();
        if (jSONObject == null) {
            vce.EO(0);
            vce.tV(0);
            vce.MY(new ArrayList());
            vce.Cc(0);
            vce.IlO(new ArrayList());
            vce.MY(0);
            vce.IlO(0);
            return vce;
        }
        vce.EO(jSONObject.optInt("interceptor_x", 0));
        vce.tV(jSONObject.optInt("interceptor_y", 0));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("interceptor_page");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i)));
            }
        }
        vce.MY(arrayList);
        vce.Cc(jSONObject.optInt("interceptor_interval_time", 0));
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("url_regular");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                arrayList2.add(jSONArrayOptJSONArray2.optString(i2));
            }
        }
        vce.IlO(arrayList2);
        vce.MY(jSONObject.optInt("boc_index", 0));
        vce.IlO(jSONObject.optInt("is_act", 0));
        return vce;
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.EV EV(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.EV ev = new com.bytedance.sdk.openadsdk.core.model.EV();
        ev.IlO(jSONObject.optString("deeplink_url"));
        ev.MY(jSONObject.optString("fallback_url"));
        ev.IlO(jSONObject.optInt("fallback_type"));
        return ev;
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.rp NV(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.rp rpVar = new com.bytedance.sdk.openadsdk.core.model.rp();
        rpVar.IlO(jSONObject.optInt("if_send_click", 0));
        return rpVar;
    }

    private static com.bytedance.sdk.openadsdk.core.model.cl lEW(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.cl clVar = new com.bytedance.sdk.openadsdk.core.model.cl();
        if (jSONObject == null) {
            clVar.tV(5);
            clVar.Cc(30);
            clVar.vCE(70);
            clVar.Bc(1);
            clVar.lEW(com.bytedance.sdk.openadsdk.core.model.cl.IlO);
            clVar.EO(0);
            clVar.MY(0);
            clVar.IlO(3);
            return clVar;
        }
        clVar.tV(jSONObject.optInt("ceiling_time", 5));
        clVar.Cc(jSONObject.optInt("ceiling_ratio", 30));
        clVar.vCE(jSONObject.optInt("expand_ratio", 70));
        clVar.Bc(jSONObject.optInt("back_type", 1));
        clVar.lEW(jSONObject.optInt("boc_return_type", com.bytedance.sdk.openadsdk.core.model.cl.IlO));
        clVar.EO(jSONObject.optInt("pre_render_status", 0));
        clVar.MY(jSONObject.optInt("pre_render_use_gecko", 0));
        clVar.IlO(jSONObject.optInt("pre_render_add_type", 3));
        return clVar;
    }

    private static Map<String, Object> rp(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next)) {
                map.put(next, jSONObject.opt(next));
            }
        }
        return map;
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.tV vCE(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.tV tVVar = new com.bytedance.sdk.openadsdk.core.model.tV();
        tVVar.MY(jSONObject.optString("app_name"));
        tVVar.EO(jSONObject.optString("package_name"));
        tVVar.IlO(jSONObject.optString("download_url"));
        tVVar.IlO(jSONObject.optDouble("score", -1.0d));
        tVVar.IlO(jSONObject.optInt("comment_num", -1));
        tVVar.MY(jSONObject.optInt("app_size", 0));
        tVVar.tV(jSONObject.optString("app_category"));
        return tVVar;
    }

    private static int EO(com.bytedance.sdk.openadsdk.core.model.oeT oet) {
        int iIlO;
        String strEO = zLG.EO(oet.fHv());
        if (oet.lQ() == 0) {
            iIlO = IlO(oet.zTS());
            if (iIlO != 200) {
                com.bytedance.sdk.openadsdk.tV.EO.EO(oet, strEO, iIlO);
                return iIlO;
            }
        } else {
            iIlO = 200;
        }
        int iJz = oet.Jz();
        if (iJz != 2 && iJz != 3) {
            if (iJz == 4) {
                int iIlO2 = IlO(oet.VH());
                if (iIlO2 == 200) {
                    return iIlO2;
                }
                com.bytedance.sdk.openadsdk.tV.EO.EO(oet, strEO, iIlO2);
                return iIlO2;
            }
            if (iJz != 8) {
                return iIlO;
            }
        }
        if (!tV(oet) || !TextUtils.isEmpty(oet.pFe())) {
            return iIlO;
        }
        com.bytedance.sdk.openadsdk.tV.EO.EO(oet, strEO, 406);
        return 406;
    }

    private static boolean tV(com.bytedance.sdk.openadsdk.core.model.oeT oet) {
        return (oet.xJ() || oet.Os()) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007b */
    private static int MY(com.bytedance.sdk.openadsdk.core.model.oeT oet) {
        int iIlO;
        String strEO = zLG.EO(oet.fHv());
        if (oet.lQ() == 0) {
            iIlO = IlO(oet.zTS());
            com.bytedance.sdk.openadsdk.tV.EO.EO(oet, strEO, iIlO);
        } else {
            iIlO = 200;
        }
        int iJz = oet.Jz();
        if (iJz == 2 || iJz == 3) {
            if (tV(oet) && TextUtils.isEmpty(oet.pFe())) {
                com.bytedance.sdk.openadsdk.tV.EO.EO(oet, strEO, 406);
                iIlO = 406;
            }
        } else if (iJz == 4) {
            com.bytedance.sdk.openadsdk.core.model.tV tVVarVH = oet.VH();
            if (tVVarVH == null) {
                com.bytedance.sdk.openadsdk.tV.EO.EO(oet, strEO, 407);
                iIlO = 407;
            } else if (TextUtils.isEmpty(tVVarVH.EO()) && TextUtils.isEmpty(tVVarVH.IlO())) {
                com.bytedance.sdk.openadsdk.tV.EO.EO(oet, strEO, 417);
                iIlO = 417;
            } else if (TextUtils.isEmpty(tVVarVH.EO())) {
                com.bytedance.sdk.openadsdk.tV.EO.EO(oet, strEO, 416);
                iIlO = 416;
            } else if (TextUtils.isEmpty(tVVarVH.IlO())) {
                com.bytedance.sdk.openadsdk.tV.EO.EO(oet, strEO, 408);
                iIlO = 408;
            }
        } else if (iJz == 8) {
            if (tV(oet)) {
                com.bytedance.sdk.openadsdk.tV.EO.EO(oet, strEO, 406);
                iIlO = 406;
            }
        }
        if (iIlO == 417 || iIlO == 407 || iIlO == 406) {
            return iIlO;
        }
        if (iIlO != 200) {
            com.bytedance.sdk.openadsdk.tV.EO.MY(oet, strEO, iIlO);
        }
        return 200;
    }

    private static void IlO(int i, final com.bytedance.sdk.openadsdk.core.model.IlO ilO, final ArrayList<Integer> arrayList, final com.bytedance.sdk.openadsdk.core.model.EO eo) {
        if (ilO == null || i < 2 || !ilO.lEW()) {
            return;
        }
        final int size = i - (ilO.tV() != null ? ilO.tV().size() : 0);
        final boolean z = ilO.DmF() == null;
        if (size > 0 || z) {
            com.bytedance.sdk.openadsdk.ea.EO.IlO();
            com.bytedance.sdk.openadsdk.ea.EO.IlO("choose_ad_parsing_error", false, new com.bytedance.sdk.openadsdk.ea.MY() { // from class: com.bytedance.sdk.openadsdk.core.MY.1
                public com.bytedance.sdk.openadsdk.ea.IlO.EO getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("req_id", ilO.MY());
                    jSONObject.put("material_error", size);
                    jSONObject.put("choose_ui_error", z ? 1 : 0);
                    ArrayList arrayList2 = arrayList;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        jSONObject.put("mate_unavailable_code_list", new JSONArray((Collection) arrayList).toString());
                    }
                    com.bytedance.sdk.openadsdk.core.model.EO eo2 = eo;
                    if (eo2 != null) {
                        jSONObject.put("server_res_str", eo2.IlO());
                    }
                    return com.bytedance.sdk.openadsdk.ea.IlO.tV.MY().IlO("choose_ad_parsing_error").MY(jSONObject.toString());
                }
            });
        }
    }

    @Nullable
    public static com.bytedance.sdk.openadsdk.core.model.oeT IlO(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return IlO(jSONObject, (AdSlot) null, (com.bytedance.sdk.openadsdk.core.model.pP) null);
    }

    /* JADX WARN: Code duplicated, block: B:154:0x0653 */
    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.oeT IlO(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.pP pPVar) {
        com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY myIlO;
        com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY myIlO2;
        int i;
        com.bytedance.sdk.openadsdk.core.EV.IlO IlO2;
        com.bytedance.sdk.openadsdk.core.EV.IlO.MY.IlO ilO;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.oeT oetLEW = com.bytedance.sdk.openadsdk.core.model.oeT.lEW();
        IlO(jSONObject, oetLEW);
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("multi_ad_scene");
        if (jSONObjectOptJSONObject4 != null) {
            oetLEW.IlO(com.bytedance.sdk.openadsdk.core.model.kBB.IlO(jSONObjectOptJSONObject4));
        }
        if (jSONObject.has("raw_response_info")) {
            oetLEW.vSq(jSONObject.optString("raw_response_info"));
        }
        oetLEW.lEW(jSONObject.optInt("proportion_watching", -1));
        oetLEW.EV(jSONObject.optBoolean("mate_disable_cache", false));
        oetLEW.vAh(jSONObject.optInt("interaction_type"));
        oetLEW.oeT(jSONObject.optInt(com.bytedance.sdk.openadsdk.core.model.oeT.tV, 0));
        oetLEW.kBB(jSONObject.optInt(com.bytedance.sdk.openadsdk.core.model.oeT.EO, 0));
        oetLEW.pP(jSONObject.optInt(com.bytedance.sdk.openadsdk.core.model.oeT.Cc, 0));
        oetLEW.hp(jSONObject.optString("target_url"));
        oetLEW.cL(jSONObject.optString("ad_id"));
        oetLEW.es(jSONObject.optString("app_log_url"));
        oetLEW.EV(jSONObject.optString("source"));
        oetLEW.rp(jSONObject.optString("app_name"));
        oetLEW.oc(jSONObject.optInt("dislike_control", 0));
        oetLEW.cl(jSONObject.optInt("play_bar_show_time", -200));
        oetLEW.AXM(jSONObject.optString("gecko_id"));
        if (jSONObject.has("set_click_type")) {
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("set_click_type");
            oetLEW.MY(jSONObjectOptJSONObject5.optDouble("cta", 2.0d));
            oetLEW.IlO(jSONObjectOptJSONObject5.optDouble("other", 1.0d));
        }
        JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("extension");
        oetLEW.vCE(jSONObjectOptJSONObject6);
        if (jSONObjectOptJSONObject6 != null) {
            oetLEW.IlO(new com.bytedance.sdk.openadsdk.core.model.ea(jSONObjectOptJSONObject6));
        }
        JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("icon");
        oetLEW.tV(jSONObject.optBoolean("screenshot", false));
        oetLEW.ea(jSONObject.optInt("play_bar_style", 0));
        oetLEW.oeT(jSONObject.optString("market_url", ""));
        oetLEW.hp(jSONObject.optInt("video_adaptation", 0));
        oetLEW.NV(jSONObject.optInt("feed_video_opentype", 0));
        oetLEW.tV(jSONObject.optJSONObject("session_params"));
        JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("dynamic_configs");
        oetLEW.EO(jSONObjectOptJSONObject8);
        if (jSONObjectOptJSONObject8 != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject8.optJSONObject("speed_config")) != null) {
            com.bytedance.sdk.openadsdk.core.model.oc ocVar = new com.bytedance.sdk.openadsdk.core.model.oc();
            ocVar.IlO((float) jSONObjectOptJSONObject3.optDouble("speed", 1.0d));
            ocVar.IlO(jSONObjectOptJSONObject3.optInt("type", 0));
            oetLEW.IlO(ocVar);
        }
        oetLEW.DmF(jSONObject.optString("auction_price", ""));
        oetLEW.YA(jSONObject.optInt("mrc_report", 0));
        if (jSONObject.optBoolean("isMrcReportFinish", false)) {
            oetLEW.NI();
        }
        JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("render");
        if (jSONObjectOptJSONObject9 != null) {
            oetLEW.EV(jSONObjectOptJSONObject9.optInt("render_sequence", 0));
            oetLEW.rp(jSONObjectOptJSONObject9.optInt("backup_render_control", 1));
            oetLEW.mmj(jSONObjectOptJSONObject9.optInt("reserve_time", 100));
            oetLEW.DM(jSONObjectOptJSONObject9.optInt("render_thread", 0));
        }
        oetLEW.Bc(jSONObject.optInt("render_control", pPVar != null ? pPVar.lEW : 1));
        if (jSONObjectOptJSONObject7 != null) {
            com.bytedance.sdk.openadsdk.core.model.zPa zpa = new com.bytedance.sdk.openadsdk.core.model.zPa();
            zpa.IlO(jSONObjectOptJSONObject7.optString("url"));
            zpa.MY(jSONObjectOptJSONObject7.optInt("height"));
            zpa.IlO(jSONObjectOptJSONObject7.optInt("width"));
            oetLEW.IlO(zpa);
        }
        JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject("reward_data");
        if (jSONObjectOptJSONObject10 != null) {
            oetLEW.vCE(jSONObjectOptJSONObject10.optInt("reward_amount", 0));
            oetLEW.Bc(jSONObjectOptJSONObject10.optString("reward_name", ""));
        }
        JSONObject jSONObjectOptJSONObject11 = jSONObject.optJSONObject("cover_image");
        if (jSONObjectOptJSONObject11 != null) {
            com.bytedance.sdk.openadsdk.core.model.zPa zpa2 = new com.bytedance.sdk.openadsdk.core.model.zPa();
            zpa2.IlO(jSONObjectOptJSONObject11.optString("url"));
            zpa2.MY(jSONObjectOptJSONObject11.optInt("height"));
            zpa2.IlO(jSONObjectOptJSONObject11.optInt("width"));
            oetLEW.MY(zpa2);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("image");
        if (jSONArrayOptJSONArray != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                com.bytedance.sdk.openadsdk.core.model.zPa zpa3 = new com.bytedance.sdk.openadsdk.core.model.zPa();
                JSONObject jSONObjectOptJSONObject12 = jSONArrayOptJSONArray.optJSONObject(i2);
                zpa3.IlO(jSONObjectOptJSONObject12.optString("url"));
                zpa3.MY(jSONObjectOptJSONObject12.optInt("height"));
                zpa3.IlO(jSONObjectOptJSONObject12.optInt("width"));
                zpa3.IlO(jSONObjectOptJSONObject12.optBoolean("image_preview"));
                zpa3.MY(jSONObjectOptJSONObject12.optString("image_key"));
                oetLEW.EO(zpa3);
            }
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("show_url");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                oetLEW.qvT().add(jSONArrayOptJSONArray2.optString(i3));
            }
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("click_url");
        if (jSONArrayOptJSONArray3 != null) {
            for (int i5 = 0; i5 < jSONArrayOptJSONArray3.length(); i5++) {
                oetLEW.ts().add(jSONArrayOptJSONArray3.optString(i5));
            }
        }
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("play_start");
        if (jSONArrayOptJSONArray4 != null) {
            for (int i6 = 0; i6 < jSONArrayOptJSONArray4.length(); i6++) {
                oetLEW.BO().add(jSONArrayOptJSONArray4.optString(i6));
            }
        }
        JSONObject jSONObjectOptJSONObject13 = jSONObject.optJSONObject("click_area");
        if (jSONObjectOptJSONObject13 != null) {
            com.bytedance.sdk.openadsdk.core.model.DmF dmF = new com.bytedance.sdk.openadsdk.core.model.DmF();
            dmF.IlO = jSONObjectOptJSONObject13.optBoolean("click_upper_content_area", true);
            dmF.MY = jSONObjectOptJSONObject13.optBoolean("click_upper_non_content_area", true);
            dmF.EO = jSONObjectOptJSONObject13.optBoolean("click_lower_content_area", true);
            dmF.tV = jSONObjectOptJSONObject13.optBoolean("click_lower_non_content_area", true);
            dmF.Cc = jSONObjectOptJSONObject13.optBoolean("click_button_area", true);
            dmF.vCE = jSONObjectOptJSONObject13.optBoolean("click_video_area", true);
            oetLEW.IlO(dmF);
        }
        JSONObject jSONObjectOptJSONObject14 = jSONObject.optJSONObject("adslot");
        if (jSONObjectOptJSONObject14 != null) {
            oetLEW.IlO(MY(jSONObjectOptJSONObject14));
        } else {
            oetLEW.IlO(adSlot);
        }
        if (adSlot != null) {
            Map requestExtraMap = adSlot.getRequestExtraMap();
            if (requestExtraMap != null && requestExtraMap.containsKey("admob_watermark")) {
                oetLEW.OOq(String.valueOf(requestExtraMap.get("admob_watermark")));
            }
        } else {
            oetLEW.OOq(jSONObject.optString("identificationOverlayContent"));
        }
        oetLEW.zPa(jSONObject.optInt("intercept_flag", 0));
        oetLEW.bWL(jSONObject.optString("phone_num"));
        oetLEW.ea(jSONObject.optString("title"));
        oetLEW.zPa(jSONObject.optString("description"));
        oetLEW.cl(jSONObject.optString("button_text"));
        oetLEW.bWL(jSONObject.optInt("ad_logo", 1));
        oetLEW.xF(jSONObject.optString("ext"));
        oetLEW.xF(jSONObject.optInt("cover_click_area", 0));
        oetLEW.tl(jSONObject.optInt("image_mode"));
        oetLEW.wPn(jSONObject.optInt("orientation", 1));
        oetLEW.IlO((float) jSONObject.optDouble("aspect_ratio", 100.0d));
        oetLEW.xF(jSONObject.optInt("cover_click_area", 0));
        JSONObject jSONObjectOptJSONObject15 = jSONObject.optJSONObject("app");
        JSONObject jSONObjectOptJSONObject16 = jSONObject.optJSONObject("deep_link");
        JSONObject jSONObjectOptJSONObject17 = jSONObject.optJSONObject("oem");
        oetLEW.EO(jSONObject.optInt("is_web_jump_ip", 0));
        oetLEW.IlO(com.bytedance.sdk.openadsdk.core.model.tl.IlO(jSONObjectOptJSONObject17));
        oetLEW.IlO(vCE(jSONObjectOptJSONObject15));
        JSONObject jSONObjectOptJSONObject18 = jSONObject.optJSONObject("interaction_method_params");
        oetLEW.IlO(DmF(jSONObject.optJSONObject("arbitrage_interceptor_params")));
        oetLEW.IlO(Bc(jSONObjectOptJSONObject18));
        oetLEW.IlO(lEW(jSONObjectOptJSONObject18));
        oetLEW.IlO(EV(jSONObjectOptJSONObject16));
        oetLEW.IlO(new com.bytedance.sdk.openadsdk.core.model.OOq(jSONObject));
        JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("filter_words");
        if (jSONArrayOptJSONArray5 != null) {
            for (int i7 = 0; i7 < jSONArrayOptJSONArray5.length(); i7++) {
                FilterWord filterWordCc = Cc(jSONArrayOptJSONArray5.optJSONObject(i7));
                if (filterWordCc != null && filterWordCc.isValid()) {
                    oetLEW.IlO(filterWordCc);
                }
            }
        }
        oetLEW.OOq(jSONObject.optInt("count_down"));
        oetLEW.MY(jSONObject.optLong("expiration_time"));
        oetLEW.ssS(jSONObject.optInt("video_encode_type", 0));
        oetLEW.BS(0);
        JSONObject jSONObjectOptJSONObject19 = jSONObject.optJSONObject("video");
        if (jSONObjectOptJSONObject19 != null) {
            myIlO = IlO(jSONObjectOptJSONObject19, oetLEW, true);
            oetLEW.MY(myIlO);
            oetLEW.uvo(jSONObjectOptJSONObject19.optInt("multi_played_percent", 50));
        } else {
            myIlO = null;
        }
        JSONObject jSONObjectOptJSONObject20 = jSONObject.optJSONObject("h265_video");
        if (jSONObjectOptJSONObject20 != null) {
            myIlO2 = IlO(jSONObjectOptJSONObject20, oetLEW, false);
            oetLEW.EO(myIlO2);
        } else {
            myIlO2 = null;
        }
        if (Build.VERSION.SDK_INT < 26 || oetLEW.LT() == 0) {
            oetLEW.IlO(myIlO);
            oetLEW.ssS(0);
        } else {
            if (myIlO2 != null && myIlO != null) {
                if (TextUtils.isEmpty(myIlO2.rp())) {
                    myIlO2.tV(myIlO.rp());
                }
                if (TextUtils.isEmpty(myIlO2.hp())) {
                    myIlO2.Cc(myIlO.hp());
                }
                if (myIlO2.tV() == -1) {
                    myIlO2.tV(myIlO.tV());
                }
            }
            if (myIlO2 != null) {
                oetLEW.IlO(myIlO2);
            } else {
                oetLEW.IlO(myIlO);
            }
        }
        JSONObject jSONObjectOptJSONObject21 = jSONObject.optJSONObject("download_conf");
        if (jSONObjectOptJSONObject21 != null) {
            oetLEW.IlO(NV(jSONObjectOptJSONObject21));
        }
        oetLEW.IlO(rp(jSONObject.optJSONObject("media_ext")));
        JSONObject jSONObjectOptJSONObject22 = jSONObject.optJSONObject("tpl_info");
        if (jSONObjectOptJSONObject22 != null) {
            com.bytedance.sdk.openadsdk.core.model.oeT.IlO ilO2 = new com.bytedance.sdk.openadsdk.core.model.oeT.IlO();
            ilO2.EO(jSONObjectOptJSONObject22.optString(FacebookMediationAdapter.KEY_ID));
            ilO2.tV(jSONObjectOptJSONObject22.optString("md5"));
            ilO2.Cc(jSONObjectOptJSONObject22.optString("url"));
            ilO2.vCE(jSONObjectOptJSONObject22.optString("data"));
            ilO2.Bc(jSONObjectOptJSONObject22.optString("diff_data"));
            String strOptString = jSONObjectOptJSONObject22.optString("dynamic_creative");
            ilO2.lEW(strOptString);
            ilO2.MY(jSONObjectOptJSONObject22.optString("version"));
            ilO2.DmF(jSONObjectOptJSONObject22.optString("media_view"));
            try {
                ArrayList arrayList = new ArrayList();
                JSONObject jSONObjectJsonObjectInit = PangleVideoBridge.jsonObjectInit(strOptString);
                JSONArray jSONArrayOptJSONArray6 = jSONObjectJsonObjectInit.optJSONArray("tag_ids");
                if (jSONArrayOptJSONArray6 != null) {
                    for (int i8 = 0; i8 < jSONArrayOptJSONArray6.length(); i8++) {
                        arrayList.add(Integer.valueOf(jSONArrayOptJSONArray6.optInt(i8)));
                    }
                }
                String strOptString2 = jSONObjectJsonObjectInit.optString("music_url");
                ilO2.IlO(arrayList);
                ilO2.IlO(strOptString2);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.oeT.EO("TTAD.AdInfoFactory", e.getMessage());
            }
            ilO2.NV(jSONObjectOptJSONObject22.optString("engine_version"));
            ilO2.EV(jSONObjectOptJSONObject22.optString("ugen_url"));
            ilO2.rp(jSONObjectOptJSONObject22.optString("ugen_md5"));
            ilO2.hp(jSONObjectOptJSONObject22.optString("ugen_data"));
            oetLEW.IlO(ilO2);
        }
        JSONObject jSONObjectOptJSONObject23 = jSONObject.optJSONObject("tpl_info_v3");
        if (jSONObjectOptJSONObject23 != null) {
            oetLEW.IlO(com.bytedance.sdk.openadsdk.core.model.dY.IlO(jSONObjectOptJSONObject23));
        }
        JSONObject jSONObjectOptJSONObject24 = jSONObject.optJSONObject("dynamic_creative");
        if (jSONObjectOptJSONObject24 != null) {
            oetLEW.MY(jSONObjectOptJSONObject24);
        }
        oetLEW.NV(jSONObject.optString("creative_extra"));
        oetLEW.DmF(jSONObject.optInt("if_block_lp", 0));
        oetLEW.cL(jSONObject.optInt("cache_sort", 1));
        oetLEW.es(jSONObject.optInt("if_sp_cache", 0));
        JSONObject jSONObjectOptJSONObject25 = jSONObject.optJSONObject("splash_control");
        if (jSONObjectOptJSONObject25 != null) {
            oetLEW.IlO(tV(jSONObjectOptJSONObject25));
        }
        oetLEW.vSq(jSONObject.optInt("is_package_open", 1));
        oetLEW.lEW(jSONObject.optString("ad_info", null));
        oetLEW.AXM(jSONObject.optInt("ua_policy", 2));
        oetLEW.dY(jSONObject.optInt("playable_duration_time", 20));
        oetLEW.lMM(jSONObject.optInt("playable_endcard_close_time", -1));
        oetLEW.nvX(jSONObject.optInt("endcard_close_time", -1));
        oetLEW.tV(jSONObject.optInt("interaction_method"));
        oetLEW.Ea(jSONObject.optInt("lp_click_type", -1));
        oetLEW.tV(jSONObject.optInt("lp_click_interval", -1));
        oetLEW.vAh(jSONObject.optString("dsp_html"));
        oetLEW.KC(jSONObject.optInt("image_stay", 0));
        int iOptInt = jSONObject.optInt("dsp_material_type", 0);
        if (iOptInt < 0 || iOptInt > 3) {
            iOptInt = 0;
        }
        if (iOptInt == 0) {
            if (jSONObject.optBoolean("is_vast", false)) {
                iOptInt = 1;
            }
            i = jSONObject.optBoolean("is_html", false) ? 2 : iOptInt;
        }
        oetLEW.HSR(i);
        if (i == 1 || i == 3) {
            int iFHv = oetLEW.fHv();
            if (iFHv < 0) {
                if (oetLEW.ssS() != null) {
                    iFHv = oetLEW.ssS().getDurationSlotType();
                } else {
                    iFHv = oetLEW.OyN();
                }
            }
            String strEO = zLG.EO(iFHv);
            if (jSONObject.has("vast_json")) {
                IlO2 = com.bytedance.sdk.openadsdk.core.EV.IlO.IlO(jSONObject.optJSONObject("vast_json"));
            } else {
                String strOptString3 = jSONObject.optString("dsp_vast");
                if (TextUtils.isEmpty(strOptString3)) {
                    IlO(oetLEW, strEO);
                    return null;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                Pair<com.bytedance.sdk.openadsdk.core.EV.IlO, com.bytedance.sdk.openadsdk.core.EV.IlO.MY.IlO> pairIlO = IlO(strOptString3, oetLEW.BES(), iFHv);
                if (pairIlO != null) {
                    com.bytedance.sdk.openadsdk.core.EV.IlO ilO3 = (com.bytedance.sdk.openadsdk.core.EV.IlO) pairIlO.first;
                    ilO = (com.bytedance.sdk.openadsdk.core.EV.IlO.MY.IlO) pairIlO.second;
                    IlO2 = ilO3;
                } else {
                    IlO2 = null;
                    ilO = null;
                }
                IlO(oetLEW, strEO, IlO2, jCurrentTimeMillis, ilO);
            }
            if (IlO2 != null) {
                IlO2.vCE(strEO);
            }
            if (IlO2 == null) {
                return null;
            }
            IlO(IlO2, oetLEW);
        }
        oetLEW.kBB(jSONObject.optString("deep_link_appname", ""));
        oetLEW.gQ(jSONObject.optInt("landing_page_download_clicktype", 1));
        JSONObject jSONObjectOptJSONObject26 = jSONObject.optJSONObject("dsp_style");
        if (jSONObjectOptJSONObject26 != null) {
            oetLEW.IlO(new com.bytedance.sdk.openadsdk.core.model.hp(jSONObjectOptJSONObject26));
        }
        JSONObject jSONObjectOptJSONObject27 = jSONObject.optJSONObject("dsp_adchoices");
        if (jSONObjectOptJSONObject27 != null) {
            oetLEW.Cc(jSONObjectOptJSONObject27.optString("adchoices_icon", ""));
            oetLEW.vCE(jSONObjectOptJSONObject27.optString("adchoices_url", ""));
        }
        String strOptString4 = jSONObject.optString("gdid_encrypted");
        if (!TextUtils.isEmpty(strOptString4)) {
            oetLEW.tl(strOptString4);
        }
        int iOptInt2 = jSONObject.optInt("jump_probability", 0);
        if (iOptInt2 < 0 || iOptInt2 > 100) {
            iOptInt2 = 0;
        }
        oetLEW.AK(iOptInt2);
        oetLEW.PR();
        JSONObject jSONObjectOptJSONObject28 = jSONObject.optJSONObject("ugen");
        if (jSONObjectOptJSONObject28 != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject28.optJSONObject("endcard")) != null) {
            oetLEW.IlO(EO(jSONObjectOptJSONObject2));
            JSONObject jSONObjectOptJSONObject29 = jSONObjectOptJSONObject2.optJSONObject("overlay");
            if (jSONObjectOptJSONObject29 != null) {
                oetLEW.MY(EO(jSONObjectOptJSONObject29));
            }
        }
        oetLEW.quf(jSONObject.optInt("preload_h5_type", 0));
        oetLEW.lEW(jSONObject.optBoolean("hasReportShow", false));
        oetLEW.wPn(jSONObject.optString("endcard_creative", ""));
        oetLEW.Bc(jSONObject.optJSONObject("ad_label"));
        JSONObject jSONObjectOptJSONObject30 = jSONObject.optJSONObject("ev");
        if (jSONObjectOptJSONObject30 != null) {
            oetLEW.rp(jSONObjectOptJSONObject30.optBoolean("enable", com.bytedance.sdk.openadsdk.kBB.IlO.EO.IlO));
            oetLEW.Dxv(jSONObjectOptJSONObject30.optInt("wait_time", com.bytedance.sdk.openadsdk.kBB.IlO.EO.MY));
            oetLEW.oc(jSONObjectOptJSONObject30.optString("label", com.bytedance.sdk.openadsdk.kBB.IlO.EO.EO));
            oetLEW.IlO(new com.bytedance.sdk.openadsdk.kBB.IlO.MY(oetLEW));
        }
        if (jSONObject.has("banner") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("banner")) != null) {
            oetLEW.IlO(new PAGBannerSize(jSONObjectOptJSONObject.optInt("width", 0), jSONObjectOptJSONObject.optInt("height", 0)));
        }
        return oetLEW;
    }

    private static void IlO(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.oeT oet) {
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt("iv_skip_time", -1);
            int iOptInt2 = jSONObject.optInt("rv_skip_time", -1);
            if (iOptInt != -1) {
                oet.IlO(iOptInt);
            }
            if (iOptInt2 != -1) {
                oet.MY(iOptInt2);
            }
        }
    }

    private static void IlO(com.bytedance.sdk.openadsdk.core.model.oeT oet, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("reason_code", -1);
            jSONObject.put("error_code", -1);
            com.bytedance.sdk.openadsdk.tV.EO.MY(oet, str, "load_vast_fail", jSONObject);
        } catch (Exception unused) {
        }
    }

    private static void IlO(final com.bytedance.sdk.openadsdk.core.model.oeT oet, final String str, final com.bytedance.sdk.openadsdk.core.EV.IlO ilO, final long j, final com.bytedance.sdk.openadsdk.core.EV.IlO.MY.IlO ilO2) {
        com.bytedance.sdk.openadsdk.tV.EO.IlO(new com.bytedance.sdk.component.lEW.lEW("vast_parser") { // from class: com.bytedance.sdk.openadsdk.core.MY.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    com.bytedance.sdk.openadsdk.core.EV.IlO ilO3 = ilO;
                    String str2 = "load_vast_fail";
                    if (ilO3 == null) {
                        jSONObject.put("reason_code", -2);
                        com.bytedance.sdk.openadsdk.core.EV.IlO.MY.IlO ilO4 = ilO2;
                        if (ilO4 != null) {
                            jSONObject.put("error_code", ilO4.IlO);
                        }
                    } else if (TextUtils.isEmpty(ilO3.DmF()) || TextUtils.isEmpty(ilO.vCE()) || ilO.lEW() <= 0.0d) {
                        jSONObject.put("reason_code", -3);
                        jSONObject.put("error_code", -3);
                    } else {
                        jSONObject.put("duration", System.currentTimeMillis() - j);
                        com.bytedance.sdk.openadsdk.core.EV.IlO.MY.IlO ilO5 = ilO2;
                        if (ilO5 != null) {
                            jSONObject.put("wrapper_count", ilO5.MY);
                            jSONObject.put("impression_links_null", ilO2.EO);
                        }
                        str2 = "load_vast_success";
                    }
                    com.bytedance.sdk.openadsdk.tV.EO.MY(oet, str, str2, jSONObject);
                    com.bytedance.sdk.openadsdk.core.EV.IlO ilO6 = ilO;
                    if (ilO6 == null || ilO6.MY() == null || !TextUtils.isEmpty(ilO.MY().vCE())) {
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("error_code", 1000);
                        jSONObject2.put("description", "1000:Image url is null");
                    } catch (Throwable unused) {
                    }
                    com.bytedance.sdk.openadsdk.tV.EO.MY(oet, str, "load_vast_icon_fail", jSONObject2);
                    ilO.IlO(null);
                } catch (Exception unused2) {
                }
            }
        });
    }

    private static Pair<com.bytedance.sdk.openadsdk.core.EV.IlO, com.bytedance.sdk.openadsdk.core.EV.IlO.MY.IlO> IlO(String str, int i, int i2) {
        int iCc;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iEO = 0;
        if (i2 == 1 || i2 == 5) {
            iCc = 0;
        } else {
            iEO = BS.EO(cl.IlO());
            iCc = BS.Cc(cl.IlO());
            if (i == 2) {
                iEO = iCc;
                iCc = iEO;
            }
        }
        com.bytedance.sdk.openadsdk.core.EV.IlO.IlO.Cc cc = new com.bytedance.sdk.openadsdk.core.EV.IlO.IlO.Cc(cl.IlO(), iEO, iCc);
        return new Pair<>(cc.IlO(str, new ArrayList()), ((com.bytedance.sdk.openadsdk.core.EV.IlO.MY) cc).vCE);
    }

    private static void IlO(com.bytedance.sdk.openadsdk.core.EV.IlO ilO, com.bytedance.sdk.openadsdk.core.model.oeT oet) {
        ilO.IlO(oet);
        if (!IlO(oet.Jz())) {
            oet.vAh(2);
        }
        oet.Bc(1);
        oet.IlO(ilO);
        if (!TextUtils.isEmpty(ilO.tV())) {
            oet.ea(ilO.tV());
        }
        if (!TextUtils.isEmpty(ilO.Cc())) {
            oet.zPa(ilO.Cc());
        }
        oet.hp(ilO.vCE());
        oet.IlO(null);
        com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY myFdM = oet.fdM();
        if (myFdM == null) {
            myFdM = new com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY();
        }
        myFdM.EO(ilO.Bc());
        myFdM.IlO(ilO.lEW());
        myFdM.vCE(null);
        myFdM.MY(null);
        myFdM.tV(null);
        oet.IlO(myFdM);
        if (ilO.MY() != null && !TextUtils.isEmpty(ilO.MY().Cc())) {
            com.bytedance.sdk.openadsdk.core.model.zPa zpa = new com.bytedance.sdk.openadsdk.core.model.zPa();
            zpa.IlO(ilO.MY().Cc());
            zpa.IlO(ilO.MY().MY());
            zpa.MY(ilO.MY().EO());
            oet.IlO(zpa);
            return;
        }
        if (oet.HTA() == null) {
            com.bytedance.sdk.openadsdk.core.model.zPa zpa2 = new com.bytedance.sdk.openadsdk.core.model.zPa();
            zpa2.IlO("https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/static/images/2023620white.jpeg");
            zpa2.IlO(98);
            zpa2.MY(98);
            oet.IlO(zpa2);
        }
    }

    @Nullable
    private static com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY IlO(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.oeT oet, boolean z) {
        int iOptInt;
        if (jSONObject == null) {
            return null;
        }
        com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY my = new com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY();
        my.MY(jSONObject.optInt("cover_height"));
        my.EO(jSONObject.optInt("cover_width"));
        my.IlO(jSONObject.optString("resolution"));
        my.IlO(jSONObject.optLong("size"));
        double dOptDouble = jSONObject.optDouble("video_duration", 0.0d);
        my.IlO(dOptDouble);
        int i = 1;
        int iOptInt2 = jSONObject.optInt("replay_time", 1);
        if (dOptDouble <= 15.0d && oet.oc() != 1 && com.bytedance.sdk.openadsdk.core.model.oeT.Cc(oet)) {
            i = iOptInt2;
        }
        my.NV(i);
        my.MY(jSONObject.optString("cover_url"));
        my.EO(jSONObject.optString("video_url"));
        my.tV(jSONObject.optString("endcard"));
        my.Cc(jSONObject.optString("playable_download_url"));
        my.vCE(jSONObject.optString("file_hash"));
        my.lEW(jSONObject.optInt("if_playable_loading_show", 0));
        my.DmF(jSONObject.optInt("remove_loading_page_type", 0));
        my.IlO(jSONObject.optInt("fallback_endcard_judge", 0));
        my.Cc(jSONObject.optInt("video_preload_size", 307200));
        my.vCE(jSONObject.optInt("reward_video_cached_type", 0));
        my.Bc(jSONObject.optInt("execute_cached_type", 0));
        if (z) {
            iOptInt = jSONObject.optInt("endcard_render", 0);
        } else {
            iOptInt = jSONObject.optInt("endcard_render", -1);
        }
        my.tV(iOptInt);
        return my;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0089 */
    /* JADX WARN: Code duplicated, block: B:46:0x0097 */
    /* JADX WARN: Code duplicated, block: B:48:0x009b */
    /* JADX WARN: Code duplicated, block: B:50:0x00a5 */
    private static int IlO(com.bytedance.sdk.openadsdk.core.model.oeT oet) {
        int iIlO;
        int iIlO2;
        if (oet == null) {
            com.bytedance.sdk.openadsdk.tV.EO.EO(null, "", 401);
            return 401;
        }
        String strEO = zLG.EO(oet.fHv());
        if (!TextUtils.isEmpty(oet.ED()) && oet.ED().length() > 1) {
            if (oet.Os()) {
                if (oet.fHv() < 0) {
                    if (oet.ssS() != null) {
                        oet.ssS().getDurationSlotType();
                    } else {
                        oet.OyN();
                    }
                }
                if (oet.pS()) {
                    strEO = "fullscreen_interstitial_ad";
                }
                if (TextUtils.isEmpty(oet.KS())) {
                    com.bytedance.sdk.openadsdk.tV.EO.MY(oet, strEO, "load_html_fail", null);
                    return 401;
                }
                com.bytedance.sdk.openadsdk.tV.EO.MY(oet, strEO, "load_html_success", null);
            }
            if (oet.lQ() == 0) {
                int iUI = oet.uI();
                if (iUI == 2 || iUI == 3 || iUI == 4) {
                    iIlO = IlO((List<com.bytedance.sdk.openadsdk.core.model.zPa>) oet.Hg());
                    if (iIlO != 200) {
                        com.bytedance.sdk.openadsdk.tV.EO.EO(oet, strEO, iIlO);
                        return iIlO;
                    }
                } else if (iUI == 5 || iUI == 15) {
                    iIlO2 = IlO(oet.fdM(), oet.xJ());
                    if (iIlO2 != 200) {
                        com.bytedance.sdk.openadsdk.tV.EO.EO(oet, strEO, iIlO2);
                        return iIlO2;
                    }
                } else if (iUI == 16) {
                    iIlO = IlO((List<com.bytedance.sdk.openadsdk.core.model.zPa>) oet.Hg());
                    if (iIlO != 200) {
                        com.bytedance.sdk.openadsdk.tV.EO.EO(oet, strEO, iIlO);
                        return iIlO;
                    }
                } else if (iUI == 50) {
                    iIlO2 = IlO(oet.fdM(), oet.xJ());
                    if (iIlO2 != 200) {
                        com.bytedance.sdk.openadsdk.tV.EO.EO(oet, strEO, iIlO2);
                        return iIlO2;
                    }
                }
            }
            if (com.bytedance.sdk.openadsdk.core.settings.hp.aP().tf()) {
                return EO(oet);
            }
            return MY(oet);
        }
        com.bytedance.sdk.openadsdk.tV.EO.EO(oet, strEO, 402);
        return 402;
    }

    private static int IlO(com.bytedance.sdk.openadsdk.core.model.EV ev) {
        if (ev == null) {
            return 200;
        }
        if (TextUtils.isEmpty(ev.IlO())) {
            return 403;
        }
        if (TextUtils.isEmpty(ev.MY())) {
            return 404;
        }
        return (ev.EO() == 1 || ev.EO() == 2) ? 200 : 405;
    }

    private static int IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY my, boolean z) {
        if (my == null) {
            return 413;
        }
        if (TextUtils.isEmpty(my.EV())) {
            return 414;
        }
        return (z || !TextUtils.isEmpty(my.NV())) ? 200 : 415;
    }

    private static int IlO(com.bytedance.sdk.openadsdk.core.model.tV tVVar) {
        if (tVVar == null) {
            return 407;
        }
        if (TextUtils.isEmpty(tVVar.IlO())) {
            return 408;
        }
        return TextUtils.isEmpty(tVVar.EO()) ? 416 : 200;
    }

    private static int IlO(List<com.bytedance.sdk.openadsdk.core.model.zPa> list) {
        if (list == null) {
            return 409;
        }
        if (list.size() <= 0) {
            return 410;
        }
        for (com.bytedance.sdk.openadsdk.core.model.zPa zpa : list) {
            if (zpa == null) {
                return 411;
            }
            if (TextUtils.isEmpty(zpa.IlO())) {
                return 412;
            }
        }
        return 200;
    }

    private static void IlO(final ArrayList<IlO> arrayList) {
        com.bytedance.sdk.openadsdk.ea.EO.IlO("multiple_ads_parsing_error", false, new com.bytedance.sdk.openadsdk.ea.MY() { // from class: com.bytedance.sdk.openadsdk.core.MY.3
            @Nullable
            public com.bytedance.sdk.openadsdk.ea.IlO.EO getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("material_error", arrayList.size());
                JSONArray jSONArray = new JSONArray();
                for (IlO ilO : arrayList) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("cid", ilO.IlO);
                    jSONObject2.put("error_msg", ilO.MY);
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("error_cid_list", jSONArray);
                return com.bytedance.sdk.openadsdk.ea.IlO.tV.MY().IlO("multiple_ads_parsing_error").MY(jSONObject.toString());
            }
        });
    }
}
