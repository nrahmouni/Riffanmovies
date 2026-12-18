package com.safedk.android.analytics.brandsafety.creatives.infos;

import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.annotations.AdNetworkIdentifier;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@AdNetworkIdentifier(packageName = "com.five_corp.ad")
public class LineCreativeInfo extends CreativeInfo {
    private static final long serialVersionUID = -7630682732175543532L;
    private String Y;
    private int a;

    public LineCreativeInfo(BrandSafetyUtils.AdType adType, String id, String creativeId, String clickUrl, String interstitialImageUrl, String placementId, String sdkVersion) {
        super(adType == null ? BrandSafetyUtils.AdType.a : adType, "com.five_corp.ad", id, creativeId, clickUrl, null, null);
        this.a = 0;
        this.Y = null;
        h(placementId);
        this.Y = interstitialImageUrl;
        this.Q = sdkVersion;
    }

    public int a() {
        return this.a;
    }

    public String b() {
        return this.Y;
    }
}
