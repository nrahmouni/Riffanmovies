package com.kc.openset.advertisers.max;

import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.advertisers.bash.BaseConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class MaxConfig extends BaseConfig {
    public static final String ADVERTISERS = OSETSDKProtected.getString2(173);
    public static final String ADVERTISERS_NAME = OSETSDKProtected.getString2(288);
    private static final String CHECK_PACKAGE = OSETSDKProtected.getString2(290);
    public static final String FRONT = OSETSDKProtected.getString2(291);
    private static final String MINI_SUPPORT_KS_VERSION = OSETSDKProtected.getString2(289);
    private static final String TAG = OSETSDKProtected.getString2(285);

    static {
        OSETSDKProtected.interface11(194);
    }

    public static native double getFormatEcpm(double d);

    public native void addAdapter();

    public native String getCurrentVersion();

    public native void init(String str, String str2);

    public native void initialize();
}
