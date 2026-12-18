package com.unity3d.ironsourceads.banner;

import com.unity3d.mediation.impression.LevelPlayImpressionData;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class BannerAdInfo {
    private final String a;
    private final String b;

    public BannerAdInfo(String str, String str2) {
        p.g(str, LevelPlayImpressionData.IMPRESSION_DATA_KEY_INSTANCE_ID);
        p.g(str2, "adId");
        this.a = str;
        this.b = str2;
    }

    public static /* synthetic */ BannerAdInfo copy$default(BannerAdInfo bannerAdInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bannerAdInfo.a;
        }
        if ((i & 2) != 0) {
            str2 = bannerAdInfo.b;
        }
        return bannerAdInfo.copy(str, str2);
    }

    public final String component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final BannerAdInfo copy(String str, String str2) {
        p.g(str, LevelPlayImpressionData.IMPRESSION_DATA_KEY_INSTANCE_ID);
        p.g(str2, "adId");
        return new BannerAdInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BannerAdInfo)) {
            return false;
        }
        BannerAdInfo bannerAdInfo = (BannerAdInfo) obj;
        return p.b(this.a, bannerAdInfo.a) && p.b(this.b, bannerAdInfo.b);
    }

    public final String getAdId() {
        return this.b;
    }

    public final String getInstanceId() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public String toString() {
        return "[instanceId: '" + this.a + "', adId: '" + this.b + "']";
    }
}
