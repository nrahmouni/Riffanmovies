package com.safedk.android.analytics.brandsafety.creatives.infos;

import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.g;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class MintegralCreativeInfo extends CreativeInfo {
    private static final String aa = "MintegralCreativeInfo";
    private static final long serialVersionUID = 5780851683333587923L;
    private String Y;
    private String Z;
    private String a;

    public String a() {
        return this.a;
    }

    public void a(String str) {
        this.a = str;
    }

    public String b() {
        return this.Y;
    }

    public void H(String str) {
        this.Y = str;
    }

    public String aj() {
        return this.Z;
    }

    public void I(String str) {
        this.Z = str;
    }

    public MintegralCreativeInfo(String id, BrandSafetyUtils.AdType adType, String creativeId, String clickUrl, String videoUrl, String imageUrl, String adFormat, String placementId, String sdkVersion, String downstreamStruct, boolean playableAd, String packageName) {
        super(adType, g.o, id, creativeId, clickUrl, videoUrl, downstreamStruct);
        this.a = null;
        this.Y = null;
        this.Z = null;
        p(adFormat);
        this.K = placementId;
        this.Q = sdkVersion;
        this.M = packageName;
        this.W = playableAd;
        z(imageUrl);
    }

    public void b(String str, Set<String> set) {
        a(str, set);
        this.ay = true;
    }
}
