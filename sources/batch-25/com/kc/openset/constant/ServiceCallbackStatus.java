package com.kc.openset.constant;

import com.jiagu.sdk.OSETSDKProtected;
import com.qihoo.SdkProtected.OSETSDK.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@a
public enum ServiceCallbackStatus {
    ALL,
    FP,
    NOT;

    static {
        OSETSDKProtected.interface11(284);
    }

    public static native ServiceCallbackStatus valueOf(String str);

    public static native ServiceCallbackStatus[] values();
}
