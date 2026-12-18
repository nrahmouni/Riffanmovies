package com.mbridge.msdk.video.module.report;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.z0;
import com.opensource.svgaplayer.proto.ShapeEntity;

/* JADX INFO: compiled from: RewardDynamicViewReporter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a {
    public static void a(String str, CampaignEx campaignEx, e eVar) {
        String strA;
        String strA2;
        if (!TextUtils.isEmpty(str) && campaignEx != null && eVar != null) {
            try {
                String mof_template_url = campaignEx.getMof_template_url();
                boolean zIsEmpty = TextUtils.isEmpty(mof_template_url);
                String strA3 = ShapeEntity.ShapeArgs.DEFAULT_D;
                if (!zIsEmpty) {
                    strA2 = z0.a(mof_template_url, "cltp");
                    strA = z0.a(mof_template_url, "xt");
                } else {
                    strA = ShapeEntity.ShapeArgs.DEFAULT_D;
                    strA2 = strA;
                }
                if (!TextUtils.isEmpty(strA2)) {
                    eVar.a("cltp", strA2);
                }
                if (!TextUtils.isEmpty(strA)) {
                    eVar.a("xt", strA);
                }
                CampaignEx.c rewardTemplateMode = campaignEx.getRewardTemplateMode();
                if (rewardTemplateMode != null) {
                    String strE = rewardTemplateMode.e();
                    if (!TextUtils.isEmpty(strE)) {
                        strA3 = z0.a(strE, "alecfc");
                    }
                }
                if (!TextUtils.isEmpty(strA3)) {
                    eVar.a("alecfc", strA3);
                }
                d.b().a(str, campaignEx, eVar);
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
        }
    }
}
