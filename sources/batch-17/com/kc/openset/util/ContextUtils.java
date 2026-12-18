package com.kc.openset.util;

import android.app.Application;
import android.content.Context;
import com.jiagu.sdk.OSETSDKProtected;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class ContextUtils {
    private static Application sApplication;

    static {
        OSETSDKProtected.interface11(290);
    }

    public static native Application getApplication();

    public static native Context getContext();

    public static native void init(Application application);
}
