package com.safedk.android.analytics.brandsafety.creatives.infos;

import android.os.Bundle;
import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.annotations.AdNetworkIdentifier;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@AdNetworkIdentifier(packageName = "com.jirbo.adcolony")
public class AdColonyCreativeInfo extends CreativeInfo {
    private static final String Y = "AdColonyCreativeInfo";
    public static final String a = "manifest_url";
    private static final long serialVersionUID = -5937630405018276749L;
    private String Z;
    private String aa;

    public String a() {
        return this.Z;
    }

    public String b() {
        return this.aa;
    }

    public AdColonyCreativeInfo(String id, String creativeId, String campaignId, String clickUrl, String videoUrl, String adFormat, String placementId, String sdkVersion, boolean isPlayable, String struct) {
        super(BrandSafetyUtils.AdType.a, "com.jirbo.adcolony", id, creativeId, clickUrl, videoUrl, struct);
        this.Z = campaignId;
        p(adFormat);
        this.K = placementId;
        this.Q = sdkVersion;
        this.W = isPlayable;
    }

    public boolean c() {
        return TextUtils.isEmpty(N()) || TextUtils.isEmpty(M());
    }

    public void a(String str) {
        this.aa = str;
    }

    public Bundle d() {
        Bundle bundleD = super.d();
        if (!TextUtils.isEmpty(this.Z)) {
            bundleD.putString("campaign_id", this.Z);
        }
        if (this.aa != null && !this.aa.isEmpty()) {
            bundleD.putString(a, this.aa);
        }
        return bundleD;
    }

    public void a(Object obj) {
        if (this.aW != null) {
            Logger.d(Y, "ci matching object address was not set because it was already set previously to: " + this.aW);
        } else if (obj != null) {
            this.aX = obj.getClass().getCanonicalName();
            this.aW = BrandSafetyUtils.a(obj);
            Logger.d(Y, "set matching object - type: " + this.aX + ", address: " + this.aW + ", ad id: " + L());
        }
    }
}
