package com.kc.openset.ad.config;

import com.jiagu.sdk.OSETSDKProtected;
import com.qihoo.SdkProtected.OSETSDK.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@a
public enum AdapterType {
    ADAPTER_TYPE_SPLASH,
    ADAPTER_TYPE_BANNER,
    ADAPTER_TYPE_INTERSTITIAL,
    ADAPTER_TYPE_FULL_VIDEO,
    ADAPTER_TYPE_REWARD,
    ADAPTER_TYPE_NATIVE,
    ADAPTER_TYPE_NATIVE_VIEW,
    ADAPTER_TYPE_DRAW_NATIVE,
    ADAPTER_TYPE_INTERSTITIAL_HORIZONTAL,
    ADAPTER_TYPE_VIDEO_CONTENT_RECOMMEND,
    ADAPTER_TYPE_VIDEO_CONTENT_POPULAR,
    ADAPTER_TYPE_VIDEO_CONTENT_DISCOVER,
    ADAPTER_TYPE_VIDEO_CONTENT_TUBE;

    static {
        OSETSDKProtected.interface11(144);
    }

    public static native AdapterType valueOf(String str);

    public static native AdapterType[] values();
}
