package com.kc.openset.config;

import android.app.Application;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.listener.OSETInitListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public abstract class OSETSDK {
    private static volatile OSETSDK INSTANCE;

    static {
        OSETSDKProtected.interface11(275);
    }

    public static native OSETSDK getInstance();

    public abstract int getVersionCode();

    public abstract String getVersionName();

    public abstract void init(Application application, String str, OSETInitListener oSETInitListener);

    public abstract OSETSDK setUserId(String str);
}
