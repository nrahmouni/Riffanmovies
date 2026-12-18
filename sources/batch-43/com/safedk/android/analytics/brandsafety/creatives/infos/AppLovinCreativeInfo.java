package com.safedk.android.analytics.brandsafety.creatives.infos;

import android.os.Bundle;
import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.annotations.AdNetworkIdentifier;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@AdNetworkIdentifier(packageName = "com.applovin")
public class AppLovinCreativeInfo extends CreativeInfo {
    private static final String Y = "is_js_tag_ad";
    private static final String a = "AppLovinCreativeInfo";
    private static final long serialVersionUID = 909322237728593140L;
    private boolean E;

    public AppLovinCreativeInfo(BrandSafetyUtils.AdType adType, String id, String creativeId, String clickUrl, String videoUrl, String adFormatType, String placementId, String sdkVersion, String downstreamStruct, String dspName, String eventId, String appPackageName, boolean isVideoAd, boolean isPlayable, boolean isJsTagAd) {
        super(adType, "com.applovin", id, creativeId, clickUrl, videoUrl, downstreamStruct);
        this.E = false;
        this.K = placementId;
        p(adFormatType);
        this.Q = sdkVersion;
        this.ar = dspName;
        this.T = isVideoAd;
        this.W = isPlayable;
        if (o() == null && appPackageName != null) {
            q(appPackageName);
        }
        f(eventId);
        this.E = isJsTagAd;
    }

    public boolean c() {
        return TextUtils.isEmpty(N()) || TextUtils.isEmpty(M());
    }

    public Bundle d() {
        Bundle bundleD = super.d();
        if (this.E) {
            bundleD.putBoolean(Y, true);
            Logger.d(a, "is_js_tag_ad field is " + this.E);
        }
        return bundleD;
    }
}
