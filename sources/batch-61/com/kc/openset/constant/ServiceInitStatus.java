package com.kc.openset.constant;

import com.jiagu.sdk.OSETSDKProtected;
import com.qihoo.SdkProtected.OSETSDK.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@a
public enum ServiceInitStatus {
    ALL,
    FP,
    NOT;

    static {
        OSETSDKProtected.interface11(285);
    }

    public static native ServiceInitStatus valueOf(String str);

    public static native ServiceInitStatus[] values();
}
