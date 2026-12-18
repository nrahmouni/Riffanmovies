package com.kc.openset.advertisers.bash;

import com.jiagu.sdk.OSETSDKProtected;
import com.qihoo.SdkProtected.OSETSDK.a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@a
public abstract class BaseConfig {
    private static final String TAG = OSETSDKProtected.getString2(276);
    private static final Map<String, BaseConfig> map;

    static {
        OSETSDKProtected.interface11(186);
        map = new HashMap();
    }

    public static native BaseConfig getInstance(Class<? extends BaseConfig> cls);

    public static native int getSecondPrice(int i);

    public abstract void addAdapter();

    public abstract String getCurrentVersion();

    public abstract void init(String str, String str2);

    public abstract void initialize();

    public native void setPermissionSwitch(boolean z);
}
