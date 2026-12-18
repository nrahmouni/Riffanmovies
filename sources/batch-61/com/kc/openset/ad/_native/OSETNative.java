package com.kc.openset.ad._native;

import com.jiagu.sdk.OSETSDKProtected;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public final class OSETNative extends a<OSETNative> {
    private static volatile OSETNative INSTANCE;

    static {
        OSETSDKProtected.interface11(44);
    }

    private OSETNative() {
    }

    public static native OSETNative getInstance();
}
