package com.fyber.inneractive.sdk.response;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.CreativeType;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.ImpressionData;
import com.fyber.inneractive.sdk.ignite.m;
import com.fyber.inneractive.sdk.network.n;
import com.fyber.inneractive.sdk.network.o;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.t;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k implements j {
    public final o a;

    @Override // com.fyber.inneractive.sdk.response.j
    public final void a(b bVar) {
        Long lValueOf;
        bVar.a.D = false;
        IAConfigManager.O.x.e = false;
        ImpressionData impressionData = new ImpressionData();
        Map mapB = this.a.b();
        String strA = a(mapB, n.RETURNED_AD_TYPE);
        a(mapB, n.ERROR_CODE);
        String strA2 = a(mapB, n.SESSION_ID);
        String strA3 = a(mapB, n.CONTENT_ID);
        a(mapB, n.PUBLISHER_ID);
        String strA4 = a(mapB, n.WIDTH);
        String strA5 = a(mapB, n.HEIGHT);
        String strA6 = a(mapB, n.SDK_IMPRESSION_URL);
        String strA7 = a(mapB, n.SDK_CLICK_URL);
        String strA8 = a(mapB, n.ATTRIBUTION_IMPRESSION_URL);
        String strA9 = a(mapB, n.ATTRIBUTION_CLICK_URL);
        String strA10 = a(mapB, n.AD_TIMEOUT);
        String strA11 = a(mapB, n.AD_COMPLETION_URL);
        bVar.b = a(mapB, n.AD_UNIT_ID);
        a(mapB, n.AD_UNIT_TYPE);
        String strA12 = a(mapB, n.AD_UNIT_DISPLAY_TYPE);
        String strA13 = a(mapB, n.AD_NETWORK);
        String strA14 = a(mapB, n.AD_NETWORK_ID);
        String strA15 = a(mapB, n.CREATIVE_ID);
        String strA16 = a(mapB, n.AD_DOMAIN);
        String strA17 = a(mapB, n.APP_BUNDLE);
        String strA18 = a(mapB, n.CAMPAIGN_ID);
        String strA19 = a(mapB, n.CPM_VALUE);
        String strA20 = a(mapB, n.CPM_CURRENCY);
        impressionData.setCpmValue(strA19);
        impressionData.setCurrency(strA20);
        String strA21 = a(mapB, n.BANNER_MRC_PERCENT);
        String strA22 = a(mapB, n.BANNER_MRC_DURATION);
        String strA23 = a(mapB, n.BANNER_MRC_IMPRESSION_URL);
        String strA24 = a(mapB, n.INTERSTITIAL_SKIP_MODE);
        String strA25 = a(mapB, n.IGNITE_INSTALL_URL);
        String strA26 = a(mapB, n.IGNITE_MODE);
        String strA27 = a(mapB, n.APP_BUNDLE_LAUNCHER);
        String strA28 = a(mapB, n.BRAND_BIDDER_SHOW_ENDCARD);
        String strA29 = a(mapB, n.BRAND_BIDDER_CTA_TEXT);
        String strA30 = a(mapB, n.MRAID_VIDEO_SIGNAL);
        String strA31 = a(mapB, n.CREATIVE_TYPE);
        e eVar = bVar.a;
        eVar.r = mapB;
        eVar.a(strA10);
        impressionData.setImpressionId(strA2);
        impressionData.setDemandSource(strA13);
        e eVar2 = bVar.a;
        eVar2.d = strA3;
        eVar2.A = strA17;
        if (!TextUtils.isEmpty(strA14)) {
            if (TextUtils.isEmpty(strA14)) {
                lValueOf = null;
            } else {
                try {
                    lValueOf = Long.valueOf(strA14);
                } catch (NumberFormatException unused) {
                    lValueOf = null;
                }
            }
            impressionData.setDemandId(lValueOf);
        }
        if (!TextUtils.isEmpty(strA)) {
            bVar.a.g = Integer.valueOf(strA).intValue();
        }
        if (!TextUtils.isEmpty(strA4)) {
            bVar.a.e = Integer.valueOf(strA4).intValue();
        }
        if (!TextUtils.isEmpty(strA5)) {
            bVar.a.f = Integer.valueOf(strA5).intValue();
        }
        e eVar3 = bVar.a;
        eVar3.k = strA6;
        eVar3.l = strA7;
        eVar3.m = strA8;
        eVar3.n = strA9;
        eVar3.q = strA11;
        eVar3.o = bVar.b;
        try {
            eVar3.p = UnitDisplayType.fromValue(strA12);
        } catch (IllegalArgumentException unused2) {
            bVar.a.p = UnitDisplayType.INTERSTITIAL;
        }
        if (!TextUtils.isEmpty(strA15)) {
            impressionData.setCreativeId(strA15);
        }
        if (!TextUtils.isEmpty(strA16)) {
            impressionData.setAdvertiserDomain(strA16);
        }
        if (!TextUtils.isEmpty(strA18)) {
            impressionData.setCampaignId(strA18);
        }
        impressionData.setCountry(com.fyber.inneractive.sdk.util.k.j());
        e eVar4 = bVar.a;
        eVar4.t = impressionData;
        eVar4.v = t.a(strA21, 0);
        e eVar5 = bVar.a;
        float f = -1.0f;
        if (!TextUtils.isEmpty(strA22)) {
            try {
                f = Float.parseFloat(strA22);
            } catch (NumberFormatException unused3) {
            }
        }
        eVar5.w = f;
        e eVar6 = bVar.a;
        eVar6.x = strA23;
        eVar6.y = t.a(strA24, -1);
        if (!TextUtils.isEmpty(strA25)) {
            bVar.a.G = strA25;
        }
        if (!TextUtils.isEmpty(strA26)) {
            e eVar7 = bVar.a;
            m mVarA = m.a(strA26);
            if (mVarA == null) {
                eVar7.getClass();
                mVarA = m.NONE;
            }
            eVar7.H = mVarA;
        }
        if (!TextUtils.isEmpty(strA27)) {
            bVar.a.I = strA27;
        }
        if (!TextUtils.isEmpty(strA28)) {
            bVar.a.E = strA28;
        }
        if (!TextUtils.isEmpty(strA29)) {
            bVar.a.F = strA29;
        }
        bVar.a.J = "1".equals(strA30) || Boolean.parseBoolean(strA30);
        bVar.a.M = CreativeType.fromValue(strA31);
    }

    public k(o oVar) {
        this.a = oVar;
    }

    @Override // com.fyber.inneractive.sdk.response.j
    public final String a() {
        return this.a.a().toString();
    }

    public final String a(Map map, n nVar) {
        String lowerCase = nVar.a().toLowerCase(Locale.US);
        String str = (String) map.get(lowerCase);
        IAlog.e("%s%s extracted from response header: %s", new Object[]{IAlog.a(this), lowerCase, str});
        IAlog.d("%s %s : %s", new Object[]{"RESPONSE_HEADER", lowerCase, str});
        return str;
    }
}
