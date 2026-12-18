package com.kc.openset.ad.config;

import com.jiagu.sdk.OSETSDKProtected;
import com.qihoo.SdkProtected.OSETSDK.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@a
public enum DataType {
    NORMAL,
    BIDDING,
    FP;

    static {
        OSETSDKProtected.interface11(145);
    }

    public static native DataType valueOf(String str);

    public static native DataType[] values();
}
