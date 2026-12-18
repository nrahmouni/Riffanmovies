package com.kc.openset.util;

import com.jiagu.sdk.OSETSDKProtected;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class AppTypeUtils {

    @com.qihoo.SdkProtected.OSETSDK.a
    public enum AppType {
        COCOS("cocos"),
        RN("rn"),
        FLUTTER("flutter"),
        UNITY("unity"),
        Android("android");

        public String value;

        AppType(String str) {
            this.value = str;
        }
    }

    static {
        OSETSDKProtected.interface11(289);
    }

    public static native String a();

    private static native boolean b();

    private static native boolean c();

    private static native boolean d();

    private static native boolean e();
}
