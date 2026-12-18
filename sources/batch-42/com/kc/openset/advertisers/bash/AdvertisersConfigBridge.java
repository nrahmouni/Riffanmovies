package com.kc.openset.advertisers.bash;

import com.jiagu.sdk.OSETSDKProtected;
import com.qihoo.SdkProtected.OSETSDK.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@a
public class AdvertisersConfigBridge {
    static {
        OSETSDKProtected.interface11(185);
    }

    public static native void addOriginalInitConfigBeanList(OriginalInitConfigBeanBridge originalInitConfigBeanBridge);

    public static native void addOriginalLoadConfigBeanList(OriginalLoadConfigBeanBridge originalLoadConfigBeanBridge);

    public static native void initFail(String str);

    public static native void initSuccess(String str);

    public static native void startInit(String str);
}
