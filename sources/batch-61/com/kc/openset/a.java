package com.kc.openset;

import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.config.AdType;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class a {
    private static StringBuffer a;

    static {
        OSETSDKProtected.interface11(28);
        a = new StringBuffer();
    }

    public static native String a();

    public static native void a(AdType adType);

    public static native void a(AdType adType, String str);

    private static native String b();
}
