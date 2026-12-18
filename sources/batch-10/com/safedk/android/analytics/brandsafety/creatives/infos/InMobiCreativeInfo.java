package com.safedk.android.analytics.brandsafety.creatives.infos;

import android.os.Bundle;
import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class InMobiCreativeInfo extends CreativeInfo {
    public static final String a = "advertised_content";
    private static final String aa = "InMobiCreativeInfo";
    private static final long serialVersionUID = 5552604508381236855L;
    private int E;
    private String Y;
    private String Z;

    public String a() {
        return this.Y;
    }

    public InMobiCreativeInfo(String id, String creativeId, String placementId, String sdkVersion, BrandSafetyUtils.AdType adType, int multiAds, BrandSafetyEvent.AdFormatType adFormat, String eventId, String advertisedContent) {
        BrandSafetyEvent.AdFormatType adFormat2;
        super(adType, "com.inmobi", id, creativeId, null, null, null);
        this.K = placementId;
        this.Y = id;
        this.Q = sdkVersion;
        this.E = multiAds;
        if (adFormat != null) {
            p(adFormat == BrandSafetyEvent.AdFormatType.d ? BrandSafetyEvent.AdFormatType.c.name() : adFormat.name());
        } else if (adType != null && (adFormat2 = BrandSafetyUtils.a(adType)) != null) {
            p(adFormat2.name());
        }
        f(eventId);
        this.Z = advertisedContent;
    }

    public int b() {
        return this.E;
    }

    public Bundle d() {
        Bundle bundleD = super.d();
        if (this.aw != null && !this.aw.isEmpty()) {
            synchronized (this.aw) {
                bundleD.putStringArrayList("ad_recommendations", new ArrayList<>(this.aw));
            }
        }
        if (!TextUtils.isEmpty(this.Z)) {
            bundleD.putString(a, this.Z);
        }
        return bundleD;
    }

    protected boolean b(String str) {
        if (str == null) {
            return false;
        }
        return super.b(str.split("&")[0]);
    }

    public InMobiCreativeInfo aj() {
        return new InMobiCreativeInfo(L(), N(), this.K, this.Q, K(), this.E, BrandSafetyEvent.AdFormatType.valueOf(I()), m(), this.Z);
    }
}
