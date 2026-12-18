package com.safedk.android.analytics.brandsafety.creatives.infos;

import android.os.Bundle;
import android.text.TextUtils;
import com.opensource.svgaplayer.proto.ShapeEntity;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.annotations.AdNetworkIdentifier;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@AdNetworkIdentifier(packageName = "com.inneractive")
public class FyberCreativeInfo extends CreativeInfo {
    private static final String Y = "FyberCreativeInfo";
    private static final String aa = "alternative_click_url";
    private static final List<String> ac = Arrays.asList("www.serveroute.com/log_string", "column=", "line=", "ad_exchange=inneractive&mraid_version=");
    private static final long serialVersionUID = -5726627304425536096L;
    private String ad;
    private String ag;

    public String a() {
        return this.ad;
    }

    public String b() {
        return this.ag;
    }

    public FyberCreativeInfo(String id, String creativeId, String campaignId, String clickUrl, String videoUrl, String adFormat, BrandSafetyUtils.AdType adType, String spotId, String sdkVersion, String adNetwork, String adDomain, String alternativeClickUrl, String eventId) {
        super(adType, "com.inneractive", id, creativeId, clickUrl, videoUrl, ShapeEntity.ShapeArgs.DEFAULT_D);
        this.K = spotId;
        Logger.d(Y, "FyberCreativeInfo ctor started");
        p(adFormat);
        this.ad = campaignId;
        this.Q = sdkVersion;
        this.ar = adNetwork;
        this.aY = adDomain;
        this.ag = alternativeClickUrl;
        f(eventId);
    }

    public boolean c() {
        return false;
    }

    public Bundle d() {
        Bundle bundleD = super.d();
        if (!TextUtils.isEmpty(this.ad)) {
            bundleD.putString("campaign_id", this.ad);
        }
        if (!TextUtils.isEmpty(this.ag)) {
            bundleD.putString(aa, this.ag);
        }
        return bundleD;
    }

    public void b(List<String> list) {
        Logger.d(Y, "classifyPrefetchUrl started, urlList=" + list);
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                String strD = D(it.next());
                boolean z = false;
                if (!TextUtils.isEmpty(strD)) {
                    if (b(strD)) {
                        z(strD);
                        z = true;
                    } else if (v(strD) && !strD.equals(M())) {
                        x(strD);
                        z = true;
                    }
                    if (!z) {
                        Logger.d(Y, "classifyPrefetchUrl url is unclassified and will be dropped : " + strD);
                    }
                }
            }
        }
    }
}
