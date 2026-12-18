package com.od.a;

import com.jiagu.sdk.OSETSDKProtected;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class a implements Thread.UncaughtExceptionHandler {
    private static volatile a b;
    private Thread.UncaughtExceptionHandler a;

    static {
        OSETSDKProtected.interface11(338);
    }

    private a() {
    }

    public static native a a();

    public native void b();

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public native void uncaughtException(Thread thread, Throwable th);
}
