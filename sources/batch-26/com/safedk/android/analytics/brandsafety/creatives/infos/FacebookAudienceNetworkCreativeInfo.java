package com.safedk.android.analytics.brandsafety.creatives.infos;

import android.os.Bundle;
import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.annotations.AdNetworkIdentifier;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@AdNetworkIdentifier(packageName = "com.facebook.ads")
public class FacebookAudienceNetworkCreativeInfo extends CreativeInfo {
    public static final String E = "unknown";
    public static final String Y = "template";
    public static final String Z = "markup";
    public static final String a = "placementId";
    public static final String aa = "end_card_markup";
    public static final String ab = "template_carousel";
    String ac;

    public FacebookAudienceNetworkCreativeInfo(BrandSafetyUtils.AdType adType, String id, String clickUrl, String videoUrl, String placementId, String downstreamStruct) {
        super(adType, "com.facebook.ads", id, null, clickUrl, videoUrl, downstreamStruct);
        this.H = true;
        this.ac = placementId;
    }

    public String G() {
        return super.G() + this.ac;
    }

    public Bundle d() {
        Bundle bundleD = super.d();
        bundleD.putString(a, this.ac);
        return bundleD;
    }

    public boolean c() {
        return TextUtils.isEmpty(this.ac) || (TextUtils.isEmpty(M()) && TextUtils.isEmpty(this.J));
    }
}
