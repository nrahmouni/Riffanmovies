package com.safedk.android.analytics.brandsafety.creatives.infos;

import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.annotations.AdNetworkIdentifier;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@AdNetworkIdentifier(packageName = "com.supersonicads")
public class IronSourceCreativeInfo extends CreativeInfo {
    private static final String Y = "playableAd";
    private static final String Z = "creativeURL&quot;:&quot;";
    private static final String a = "cpvi";
    private static final long serialVersionUID = 583040939198244951L;
    private String aa;
    private String ab;
    private String ac;

    public IronSourceCreativeInfo(String id, String creativeId, String clickUrl, String videoUrl, String adType, String playableAd, String adFormat, String placementId, String endCardUrl, String sdkVersion, String buyerID) {
        super(BrandSafetyUtils.AdType.a, "com.supersonicads", id, creativeId, clickUrl, videoUrl, adType);
        this.aa = playableAd;
        z(this.aa);
        p(adFormat);
        this.K = placementId;
        this.Q = sdkVersion;
        this.ab = adType;
        this.ar = buyerID;
        this.T = false;
        this.W = !TextUtils.isEmpty(playableAd);
        this.at = endCardUrl;
    }

    public boolean c() {
        boolean z = TextUtils.isEmpty(N()) || TextUtils.isEmpty(M());
        if (!z) {
            switch (this.ab) {
                case "cpvi":
                    return TextUtils.isEmpty(this.J);
                case "playableAd":
                    return TextUtils.isEmpty(this.aa);
                default:
                    return z;
            }
        }
        return z;
    }

    public String a() {
        return this.ac;
    }

    public String b() {
        return this.ab;
    }

    public String aj() {
        return this.aa;
    }

    public void F(String str) {
        super.F(str);
        if (str != null && str.indexOf(Z) > -1) {
            this.ac = str.split(Z)[1].split("&quot;,&quot;")[0];
        }
    }
}
