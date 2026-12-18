package com.jiagu.sdk;

import com.qihoo.SdkProtected.OSETSDK.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@a
public class OSETSDKProtected_DtcLoader {
    static {
        try {
            OSETSDKProtected.interface11(351);
            System.loadLibrary(OSETSDKProtected.getString2("859"));
        } catch (Error | Exception unused) {
        }
    }

    public static native void init();
}
