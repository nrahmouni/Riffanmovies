package com.kc.openset.advertisers.bash;

import com.jiagu.sdk.OSETSDKProtected;
import com.qihoo.SdkProtected.OSETSDK.a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@a
public abstract class BaseInit {
    private static final String TAG = OSETSDKProtected.getString2(278);
    private static final Map<String, BaseInit> map;

    static {
        OSETSDKProtected.interface11(187);
        map = new HashMap();
    }

    public static native BaseInit getInstance(Class<? extends BaseInit> cls);

    public abstract String getCurrentVersion();

    public abstract void init(String str, String str2);

    public native void initFail(String str);

    public native void initSuccess(String str);

    public native void startInit(String str);
}
