package com.mbridge.msdk.foundation.same.report.metrics;

import android.text.TextUtils;
import com.ironsource.aq;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.l;
import com.mbridge.msdk.tracker.m;
import com.mbridge.msdk.tracker.network.toolbox.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SameMetricsReport.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class f {
    public void a(String str, m mVar, c cVar, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
        Map<String, String> mapD;
        HashMap map = new HashMap();
        if (cVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            cVar.i(str);
            Map<String, String> mapB = b(str, cVar);
            if (mapB != null) {
                map.putAll(mapB);
            }
            Map<String, String> mapA = a(str, cVar.w(), mVar);
            if (mapA != null) {
                map.putAll(mapA);
            }
            if (Arrays.asList(b.d).contains(str) && (mapD = d(str, cVar)) != null) {
                map.putAll(mapD);
            }
            Map<String, String> mapA2 = a(str, cVar);
            if (mapA2 != null) {
                map.putAll(mapA2);
            }
            if (!map.containsKey("lrid") || TextUtils.isEmpty(map.get("lrid"))) {
                map.put("lrid", cVar.o());
            }
            if (map.containsKey("lrid")) {
                String str2 = map.get("lrid");
                if (!TextUtils.isEmpty(str2) && str2.contains("label_second")) {
                    map.put("lrid", str2.replace("label_second", ""));
                }
            }
            if (map.containsKey("n_lrid")) {
                String str3 = map.get("n_lrid");
                if (!TextUtils.isEmpty(str3) && str3.contains("label_second")) {
                    map.put("n_lrid", str3.replace("n_lrid", ""));
                }
            }
            Map<String, String> mapC = c(str, cVar);
            if (mapC != null) {
                map.putAll(mapC);
            }
            String str4 = "1";
            if (cVar.c() == null || !cVar.c().equals("1") || !Arrays.asList(b.b).contains(str) || cVar.a() == 296) {
                if (Arrays.asList(b.m).contains(str)) {
                    map.put("use_local_dns", i.b().e() ? "1" : "0");
                    if (!i.b().d()) {
                        str4 = "0";
                    }
                    map.put("local_dns_available", str4);
                }
                com.mbridge.msdk.tracker.e eVarA = a(str, map);
                if (mVar != null && eVarA != null) {
                    mVar.d(eVarA);
                }
                if (aVar != null) {
                    aVar.a();
                }
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }

    public void b(String str, m mVar, c cVar, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
        if (cVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            HashMap map = new HashMap();
            cVar.i(str);
            Map<String, String> mapA = a(str, cVar.w(), mVar);
            if (mapA != null) {
                map.putAll(mapA);
            }
            Map<String, String> mapA2 = a(str, cVar);
            if (mapA2 != null) {
                map.putAll(mapA2);
            }
            Map<String, String> mapC = c(str, cVar);
            if (mapC != null) {
                map.putAll(mapC);
            }
            com.mbridge.msdk.tracker.e eVarA = a(str, map);
            if (mVar != null && eVarA != null) {
                mVar.d(eVarA);
            }
            if (aVar != null) {
                aVar.a();
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }

    private Map<String, String> c(String str, c cVar) {
        return (cVar == null || TextUtils.isEmpty(str)) ? new HashMap() : cVar.b(str);
    }

    private Map<String, String> d(String str, c cVar) {
        e eVar = new e();
        try {
            if (str.equals("2000125")) {
                eVar.a("duration", Long.valueOf(cVar.a("2000123")));
            } else if (str.equals("2000126")) {
                eVar.a("duration", Long.valueOf(cVar.a("2000125")));
            } else if (str.equals("2000127")) {
                eVar.a("duration", Long.valueOf(cVar.a("2000123")));
            } else if (str.equals("2000154")) {
                eVar.a("duration", Long.valueOf(cVar.a("2000126")));
            } else if (str.equals("2000047") || str.equals("2000048")) {
                eVar.a("duration", Long.valueOf(cVar.a("2000123")));
            } else if (str.equals("2000155")) {
                eVar.a("duration", Long.valueOf(cVar.a("2000154")));
            } else if (str.equals("2000146")) {
                eVar.a("duration", Long.valueOf(cVar.a("2000130")));
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
        return eVar.a();
    }

    /* JADX WARN: Code duplicated, block: B:310:0x080f */
    /* JADX WARN: Code duplicated, block: B:42:0x00a9 */
    /* JADX WARN: Code duplicated, block: B:44:0x00b1 */
    /* JADX WARN: Code duplicated, block: B:45:0x00b9 */
    /* JADX WARN: Code duplicated, block: B:47:0x00bf */
    /* JADX WARN: Code duplicated, block: B:48:0x00c4 */
    /* JADX WARN: Code duplicated, block: B:50:0x00ca */
    private Map<String, String> b(String str, c cVar) {
        Exception e;
        Exception exc;
        boolean z;
        boolean z2;
        String str2;
        String str3;
        String str4;
        boolean zContains;
        List<CampaignEx> listG;
        String str5 = "rid_n";
        String str6 = "cid";
        String str7 = "ec_temp_id";
        e eVar = new e();
        try {
            if (Arrays.asList(b.g).contains(str)) {
                return eVar.a();
            }
            if (cVar == null) {
                eVar.a("metrics_data_reason", "metrics 上报时意外为空");
                return eVar.a();
            }
            List arrayList = new ArrayList();
            try {
                if (cVar.i() == null || cVar.i().getAdType() != 295) {
                    z = false;
                } else {
                    z = true;
                }
            } catch (Throwable th) {
                o0.b("SameMetricsReport", th.getMessage());
            }
            if (!z) {
                try {
                    if (Arrays.asList(b.f).contains(str)) {
                        if (!"m_download_start".equals(str) && !"m_download_end".equals(str)) {
                            List<CampaignEx> listJ = cVar.j() != null ? cVar.j() : cVar.g();
                            if (listJ != null && listJ.size() > 0) {
                                arrayList.addAll(listJ);
                            }
                        } else {
                            arrayList = a(cVar, str);
                        }
                    } else if (cVar.i() != null) {
                        arrayList.add(cVar.i());
                    } else {
                        if (cVar.j() != null) {
                            listG = cVar.j();
                        } else {
                            listG = cVar.g();
                        }
                        if (listG != null) {
                            arrayList.addAll(listG);
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    exc = e;
                    if (MBridgeConstans.DEBUG) {
                        exc.printStackTrace();
                    }
                }
            } else if (cVar.i() != null) {
                arrayList.add(cVar.i());
            } else {
                if (cVar.j() != null) {
                    listG = cVar.j();
                } else {
                    listG = cVar.g();
                }
                if (listG != null) {
                    arrayList.addAll(listG);
                }
            }
            if (arrayList.isEmpty()) {
                return eVar.a();
            }
            Map<String, Map<String, String>> mapR = cVar.r();
            String str8 = cVar.o() + str;
            Object obj = "1";
            if (mapR.containsKey(str8) && mapR.get(str8) != null && mapR.get(str8).containsKey("126_exclude")) {
                try {
                    String str9 = mapR.get(str8).get("126_exclude");
                    mapR.get(str8).remove("126_exclude");
                    if ("1".equals(str9)) {
                        return eVar.a();
                    }
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        e3.printStackTrace();
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                CampaignEx campaignEx = (CampaignEx) it.next();
                if (campaignEx != null) {
                    eVar.a("i_s_c_t", Integer.valueOf(campaignEx.getFilterCallBackState()));
                    eVar.a("r_index", Integer.valueOf(campaignEx.getSecondRequestIndex()));
                    eVar.a("s_show_index", Integer.valueOf(campaignEx.getSecondShowIndex()));
                    eVar.a("f_a_v_c_s", Integer.valueOf(campaignEx.getFilterAdsVideoCallState()));
                    eVar.a("f_a_s_c_s", Integer.valueOf(campaignEx.getFilterAdsShowCallState()));
                    ArrayList rsIgnoreCheckRule = campaignEx.getRsIgnoreCheckRule();
                    if (rsIgnoreCheckRule != null) {
                        z2 = false;
                        eVar.a("ignore_video", Integer.valueOf(!rsIgnoreCheckRule.contains(0) ? 1 : 0));
                        eVar.a("ignore_template", Integer.valueOf(!rsIgnoreCheckRule.contains(1) ? 1 : 0));
                        eVar.a("ignore_ec", Integer.valueOf(!rsIgnoreCheckRule.contains(2) ? 1 : 0));
                    } else {
                        z2 = false;
                        eVar.a("ignore_video", 1);
                        eVar.a("ignore_template", 1);
                        eVar.a("ignore_ec", 1);
                    }
                    if (!TextUtils.isEmpty(campaignEx.getNLRid())) {
                        eVar.a("n_lrid", campaignEx.getNLRid());
                        if (!TextUtils.isEmpty(campaignEx.getNRid())) {
                            eVar.a("n_rid", campaignEx.getNRid());
                        }
                        eVar.a("lrid", campaignEx.getLocalRequestId());
                    } else {
                        eVar.a("lrid", campaignEx.getLocalRequestId());
                    }
                    eVar.a("rid", campaignEx.getRequestId());
                    if (campaignEx.getMof_tplid() != 0) {
                        eVar.a("stid", Integer.valueOf(campaignEx.getMof_tplid()));
                    }
                    CampaignEx.c rewardTemplateMode = campaignEx.getRewardTemplateMode();
                    if (rewardTemplateMode != null && rewardTemplateMode.f() != 0) {
                        if (eVar.a("vtid")) {
                            eVar.a("vtid", eVar.b("vtid") + "," + rewardTemplateMode.f());
                        } else {
                            eVar.a("vtid", Integer.valueOf(rewardTemplateMode.f()));
                        }
                    }
                    if (campaignEx.getCreativeId() != 0) {
                        if (eVar.a("crid")) {
                            eVar.a("crid", eVar.b("crid") + "," + campaignEx.getCreativeId());
                        } else {
                            eVar.a("crid", Long.valueOf(campaignEx.getCreativeId()));
                        }
                    }
                    if (campaignEx.getVidCrtvId() != 0) {
                        if (eVar.a("video_crid")) {
                            eVar.a("video_crid", eVar.b("video_crid") + "," + campaignEx.getVidCrtvId());
                        } else {
                            eVar.a("video_crid", Long.valueOf(campaignEx.getVidCrtvId()));
                        }
                    }
                    if (campaignEx.getEcCrtvId() != 0) {
                        if (eVar.a("endcard_crid")) {
                            eVar.a("endcard_crid", eVar.b("endcard_crid") + "," + campaignEx.getEcCrtvId());
                        } else {
                            eVar.a("endcard_crid", Long.valueOf(campaignEx.getEcCrtvId()));
                        }
                    }
                    if (campaignEx.getEcTemplateId() != 0) {
                        if (eVar.a(str7)) {
                            eVar.a(str7, eVar.b(str7) + "," + campaignEx.getEcTemplateId());
                        } else {
                            eVar.a(str7, Long.valueOf(campaignEx.getEcTemplateId()));
                        }
                    }
                    eVar.a("bid_tk", campaignEx.getBidToken());
                    if (!TextUtils.isEmpty(campaignEx.getMof_template_url())) {
                        if (t0.i(campaignEx.getMof_template_url())) {
                            eVar.a("sdyv", obj);
                        } else {
                            eVar.a("sdyv", "2");
                        }
                    }
                    if (campaignEx.getRewardTemplateMode() == null || TextUtils.isEmpty(campaignEx.getRewardTemplateMode().e())) {
                        str2 = str7;
                    } else if (t0.i(campaignEx.getRewardTemplateMode().e())) {
                        if (eVar.a("vdyv")) {
                            StringBuilder sb = new StringBuilder();
                            str2 = str7;
                            sb.append(eVar.b("vdyv"));
                            sb.append(",1");
                            eVar.a("vdyv", sb.toString());
                        } else {
                            str2 = str7;
                            eVar.a("vdyv", obj);
                        }
                    } else {
                        str2 = str7;
                        if (eVar.a("vdyv")) {
                            eVar.a("vdyv", eVar.b("vdyv") + ",2");
                        } else {
                            eVar.a("vdyv", "2");
                        }
                    }
                    if (!TextUtils.isEmpty(campaignEx.getendcard_url())) {
                        if (t0.i(campaignEx.getendcard_url())) {
                            if (eVar.a("edyv")) {
                                eVar.a("edyv", eVar.b("edyv") + ",1");
                            } else {
                                eVar.a("edyv", obj);
                            }
                        } else if (eVar.a("edyv")) {
                            eVar.a("edyv", eVar.b("edyv") + ",2");
                        } else {
                            eVar.a("edyv", "2");
                        }
                    }
                    if (!TextUtils.isEmpty(campaignEx.getExt_data())) {
                        JSONObject jSONObject = new JSONObject(campaignEx.getExt_data());
                        if (eVar.a("dspid")) {
                            eVar.a("dspid", eVar.b("dspid") + "," + jSONObject.optString("par_dspid"));
                        } else {
                            eVar.a("dspid", jSONObject.optString("par_dspid"));
                        }
                    }
                    if (campaignEx.getPlayable_ads_without_video() == 2) {
                        if (eVar.a("only_ec")) {
                            eVar.a("only_ec", eVar.b("only_ec") + ",2");
                        } else {
                            eVar.a("only_ec", "2");
                        }
                    } else if (eVar.a("only_ec")) {
                        eVar.a("only_ec", eVar.b("only_ec") + ",1");
                    } else {
                        eVar.a("only_ec", obj);
                    }
                    eVar.a("hb", campaignEx.isBidCampaign() ? obj : "0");
                    eVar.a("adspace_t", Integer.valueOf(campaignEx.getAdSpaceT()));
                    if (eVar.a(str6)) {
                        eVar.a(str6, eVar.b(str6) + "," + campaignEx.getId());
                    } else {
                        eVar.a(str6, campaignEx.getId());
                    }
                    if (eVar.a(str5)) {
                        eVar.a(str5, eVar.b(str5) + "," + campaignEx.getRequestIdNotice());
                    } else {
                        eVar.a(str5, campaignEx.getRequestIdNotice());
                    }
                    HashMap map = com.mbridge.msdk.foundation.controller.a.r;
                    if (map != null) {
                        String str10 = (String) map.get(campaignEx.getCampaignUnitId());
                        if (!TextUtils.isEmpty(str10)) {
                            eVar.a("u_stid", str10);
                        }
                    }
                    if (!TextUtils.isEmpty(campaignEx.getCampaignUnitId())) {
                        eVar.a("unit_id", campaignEx.getCampaignUnitId());
                    }
                    if (campaignEx.getAdType() != 0) {
                        eVar.a("adtp", Integer.valueOf(campaignEx.getAdType()));
                    }
                    eVar.a("hb", Integer.valueOf(campaignEx.isBidCampaign() ? 1 : 0));
                    eVar.a("exp_ids", campaignEx.getExpIds());
                    Object obj2 = obj;
                    if ("2000047".contains(str)) {
                        if (campaignEx.getTyped() != -1) {
                            eVar.a("type_d", Integer.valueOf(campaignEx.getTyped()));
                        }
                        if (!TextUtils.isEmpty(campaignEx.getReasond())) {
                            eVar.a("reason_d", campaignEx.getReasond());
                        }
                    }
                    if ("2000048".contains(str)) {
                        if (campaignEx.getTyped() != -1) {
                            eVar.a(aq.c, Integer.valueOf(campaignEx.getTyped()));
                        }
                        if (!TextUtils.isEmpty(campaignEx.getReasond())) {
                            eVar.a("reason", campaignEx.getReasond());
                        }
                        eVar.a("rtins_type", Integer.valueOf(campaignEx.getRtinsType()));
                    }
                    if (campaignEx.getAdType() == 94 || campaignEx.getAdType() == 287) {
                        if (Arrays.asList(b.j).contains(str)) {
                            eVar.a("show_index", Integer.valueOf(campaignEx.getShowIndex()));
                            eVar.a("trigger_show_type", Integer.valueOf(campaignEx.getShowType()));
                            if (Arrays.asList(b.l).contains(str)) {
                                eVar.a("temp_display_type", Integer.valueOf(campaignEx.isTemplateRenderSucc() ? a.e : a.f));
                            }
                            if (str.equals("2000147")) {
                                eVar.a("temp_display_type", Integer.valueOf(campaignEx.isECTemplateRenderSucc() ? a.e : a.f));
                            }
                        }
                        if (TextUtils.equals(str, "2000130")) {
                            String strE = campaignEx.getRewardTemplateMode() != null ? campaignEx.getRewardTemplateMode().e() : "";
                            String str11 = campaignEx.getendcard_url();
                            str3 = str5;
                            eVar.a("ec_full_screen_click", Integer.valueOf((TextUtils.isEmpty(str11) || !str11.contains("alecfc=1")) ? a.h : a.g));
                            eVar.a("temp_full_screen_click", Integer.valueOf((TextUtils.isEmpty(strE) || !strE.contains("alecfc=1")) ? a.h : a.g));
                            boolean z3 = campaignEx.getPlayable_ads_without_video() == 2 ? true : z2;
                            str4 = str6;
                            com.mbridge.msdk.videocommon.setting.c cVarC = com.mbridge.msdk.videocommon.setting.b.b().c(com.mbridge.msdk.foundation.controller.c.m().b(), cVar.w());
                            eVar.a("video_skip_result", Integer.valueOf(cVarC == null ? 2 : cVarC.E()));
                            if (z3) {
                                eVar.a("video_end_type", 2);
                            } else {
                                eVar.a("video_end_type", Integer.valueOf(campaignEx.getVideo_end_type()));
                            }
                        } else {
                            str3 = str5;
                            str4 = str6;
                        }
                        if (Arrays.asList(b.k).contains(str)) {
                            int clickTempSource = campaignEx.getClickTempSource();
                            if (clickTempSource == 1) {
                                if (campaignEx.getRewardTemplateMode().e().contains("alecfc=1")) {
                                    eVar.a("full_screen_click", Integer.valueOf(a.g));
                                } else {
                                    eVar.a("full_screen_click", Integer.valueOf(a.h));
                                }
                                eVar.a("temp_display_type", Integer.valueOf(campaignEx.isTemplateRenderSucc() ? a.e : a.f));
                            } else if (clickTempSource == 2) {
                                String str12 = campaignEx.getendcard_url();
                                if (campaignEx.getMof_tplid() == 501 && !TextUtils.isEmpty(campaignEx.getMof_template_url())) {
                                    zContains = campaignEx.getMof_template_url().contains("alecfc=1");
                                } else {
                                    zContains = !TextUtils.isEmpty(str12) ? str12.contains("alecfc=1") : z2;
                                }
                                if (zContains) {
                                    eVar.a("full_screen_click", Integer.valueOf(a.g));
                                } else {
                                    eVar.a("full_screen_click", Integer.valueOf(a.h));
                                }
                                eVar.a("temp_display_type", Integer.valueOf(campaignEx.isECTemplateRenderSucc() ? a.e : a.f));
                            }
                            eVar.a("click_temp_source", Integer.valueOf(campaignEx.getClickTempSource()));
                            eVar.a("trigger_click_type", Integer.valueOf(campaignEx.getClickType()));
                            eVar.a("trigger_click_source", Integer.valueOf(campaignEx.getTriggerClickSource()));
                        }
                        obj = obj2;
                        it = it;
                        str7 = str2;
                        str5 = str3;
                        str6 = str4;
                    } else {
                        obj = obj2;
                        it = it;
                        str7 = str2;
                    }
                }
            }
            return eVar.a();
        } catch (Exception e4) {
            e = e4;
        }
        exc = e;
        if (MBridgeConstans.DEBUG) {
            exc.printStackTrace();
        }
        return eVar.a();
    }

    private com.mbridge.msdk.tracker.e a(String str, Map<String, String> map) {
        if (map == null || TextUtils.isEmpty(str)) {
            return null;
        }
        com.mbridge.msdk.tracker.e eVar = new com.mbridge.msdk.tracker.e(str);
        try {
            JSONObject jSONObject = new JSONObject(map);
            Boolean boolA = com.mbridge.msdk.foundation.same.b.b().a();
            if (boolA != null) {
                jSONObject.put("r_v_r", boolA.booleanValue() ? 1 : 0);
            }
            eVar.a(jSONObject);
            eVar.b(0);
            eVar.a(0);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
        return eVar;
    }

    private Map<String, String> a(String str, String str2, m mVar) {
        e eVar = new e();
        try {
            g gVarD = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
            if (gVarD == null) {
                gVarD = h.b().a();
            }
            if (!TextUtils.isEmpty(gVarD.k0())) {
                eVar.a("as_rid", gVarD.k0());
            }
            String strJ = gVarD.J();
            JSONArray jSONArrayI = gVarD.I();
            if (jSONArrayI != null) {
                for (int i = 0; i < jSONArrayI.length(); i++) {
                    if (str.equals(jSONArrayI.getString(i))) {
                        strJ = "1.0";
                        break;
                    }
                }
            }
            if (!TextUtils.isEmpty(strJ)) {
                eVar.a("log_rate", strJ);
            } else {
                eVar.a("log_rate", -1);
            }
            if (!TextUtils.isEmpty(str2)) {
                l lVarD = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b(), str2);
                if (lVarD != null && !TextUtils.isEmpty(lVarD.I())) {
                    eVar.a("us_rid", lVarD.I());
                }
                if (lVarD != null && !TextUtils.isEmpty(lVarD.a())) {
                    eVar.a("u_stid", lVarD.a());
                }
                e eVarB = d.b().b(str2);
                if (eVarB != null) {
                    if (mVar != null && mVar.c() != null) {
                        try {
                            mVar.c().put("r_stid", eVarB.b("r_stid"));
                            eVarB.c("r_stid");
                        } catch (JSONException unused) {
                        }
                    }
                    eVar.a(eVarB);
                }
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
        return eVar.a();
    }

    private List<CampaignEx> a(c cVar, String str) {
        int iIntValue;
        ArrayList arrayList = new ArrayList();
        if (cVar != null) {
            try {
                String str2 = cVar.o() + str;
                Map<String, Map<String, String>> mapR = cVar.r();
                int i = -1;
                if (mapR != null && mapR.containsKey(str2)) {
                    try {
                        Object obj = mapR.get(str2).get("resource_type");
                        if (obj instanceof String) {
                            iIntValue = Integer.parseInt((String) obj);
                            i = iIntValue;
                        } else if (obj instanceof Integer) {
                            iIntValue = ((Integer) obj).intValue();
                            i = iIntValue;
                        }
                    } catch (NumberFormatException e) {
                        if (MBridgeConstans.DEBUG) {
                            e.printStackTrace();
                        }
                    }
                }
                if (i == 1) {
                    List<CampaignEx> listJ = cVar.j() != null ? cVar.j() : cVar.g();
                    if (listJ != null && listJ.size() > 0) {
                        arrayList.addAll(listJ);
                    }
                } else if (cVar.i() != null) {
                    arrayList.add(cVar.i());
                } else {
                    List<CampaignEx> listJ2 = cVar.j() != null ? cVar.j() : cVar.g();
                    if (listJ2 != null && listJ2.size() > 0) {
                        arrayList.addAll(listJ2);
                    }
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
        return arrayList;
    }

    public Map<String, String> a(String str, c cVar) {
        HashMap map = new HashMap();
        try {
            if (Arrays.asList(b.e).contains(str)) {
                map.put("auto_load", cVar != null ? cVar.c() : "");
            }
            if (cVar != null) {
                Map<String, Map<String, String>> mapR = cVar.r();
                String str2 = cVar.o() + str;
                if (mapR.containsKey(str2) && mapR.get(str2) != null) {
                    map.putAll(mapR.get(str2));
                }
                try {
                    Map<String, Map<String, String>> mapQ = cVar.q();
                    String str3 = cVar.o() + "_" + cVar.l() + "_" + str;
                    if (mapQ.containsKey(str3) && mapQ.get(str3) != null) {
                        map.putAll(mapQ.get(str3));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
        return map;
    }
}
