package com.kc.openset.config;

import com.jiagu.sdk.OSETSDKProtected;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public final class a {
    private static final List<com.kc.openset.bean.c> a;
    private static final List<com.kc.openset.bean.d> b;

    static {
        OSETSDKProtected.interface11(276);
        a = new ArrayList();
        b = new ArrayList();
    }

    public static native List<com.kc.openset.bean.c> a();

    public static native void a(com.kc.openset.bean.c cVar);

    public static native void a(com.kc.openset.bean.d dVar);

    private static native void a(String str);

    public static native List<com.kc.openset.bean.d> b();

    public static native void c();
}
