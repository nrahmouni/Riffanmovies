package com.safedk.android.analytics.brandsafety.creatives.infos;

import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.annotations.AdNetworkIdentifier;
import java.sql.Timestamp;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@AdNetworkIdentifier(packageName = "com.vungle")
public class VungleCreativeInfo extends CreativeInfo {
    public static final String a = "vungle_mraid";
    private static final long serialVersionUID = -7630682732175543531L;
    private boolean Y;

    public VungleCreativeInfo(BrandSafetyUtils.AdType adType, String id, String creativeId, String clickUrl, String videoUrl, String adFormat, String placement_id, String sdkVersion, long expiry, String struct) {
        super(adType, "com.vungle", id, creativeId, clickUrl, videoUrl, struct);
        this.Y = false;
        p(adFormat);
        this.K = placement_id;
        this.Q = sdkVersion;
        this.R = new Timestamp(expiry);
    }

    public boolean c() {
        return TextUtils.isEmpty(N()) || TextUtils.isEmpty(M());
    }

    public void b(boolean z) {
    }

    public boolean v(String str) {
        return super.v(str);
    }

    public boolean a() {
        return this.Y;
    }

    public void i(boolean z) {
        this.Y = z;
    }
}
