package com.applovin.impl;

import com.applovin.impl.mediation.MaxAdWaterfallInfoImpl;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class m3 implements MaxAd {
    private final String a;
    private final MaxAdFormat b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f65c;

    public String getAdReviewCreativeId() {
        return null;
    }

    public String getAdValue(String str) {
        return null;
    }

    public String getAdValue(String str, String str2) {
        return null;
    }

    public String getCreativeId() {
        return null;
    }

    public String getDspId() {
        return null;
    }

    public String getDspName() {
        return null;
    }

    public MaxNativeAd getNativeAd() {
        return null;
    }

    public String getNetworkName() {
        return "";
    }

    public String getNetworkPlacement() {
        return null;
    }

    public long getRequestLatencyMillis() {
        return 0L;
    }

    public double getRevenue() {
        return 0.0d;
    }

    public String getRevenuePrecision() {
        return "undefined";
    }

    public String getAdUnitId() {
        return this.a;
    }

    public MaxAdFormat getFormat() {
        return this.b;
    }

    public String getPlacement() {
        return this.f65c;
    }

    public MaxAdWaterfallInfo getWaterfall() {
        return new MaxAdWaterfallInfoImpl(null, "", "", 0L, new ArrayList(), Collections.EMPTY_LIST, "");
    }

    public String toString() {
        return "MaxAd{adUnitId=" + this.a + ", format=" + this.b + "}";
    }

    public m3(String str, MaxAdFormat maxAdFormat, String str2) {
        this.a = str;
        this.b = maxAdFormat;
        this.f65c = str2;
    }

    public AppLovinSdkUtils.Size getSize() {
        return getFormat().getSize();
    }
}
