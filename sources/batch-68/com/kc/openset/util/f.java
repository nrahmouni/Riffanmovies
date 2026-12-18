package com.kc.openset.util;

import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.config.AdType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class f {
    private static boolean e;
    private final Map<String, List<com.kc.openset.ad.d>> a;
    private final Map<AdType, List<com.kc.openset.ad.d>> b;
    private final List<com.kc.openset.ad.d> c;
    private int d;

    /* JADX INFO: renamed from: $r8$lambda$jtcSKJ8qkS-PS5T6gsbKy6SXs18, reason: not valid java name */
    public static native /* synthetic */ int m11$r8$lambda$jtcSKJ8qkSPS5T6gsbKy6SXs18(com.kc.openset.ad.d dVar, com.kc.openset.ad.d dVar2);

    static {
        OSETSDKProtected.interface11(321);
    }

    public f() {
        this(5);
    }

    public f(int i) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = i <= 0 ? 5 : i;
    }

    private static native /* synthetic */ int a(com.kc.openset.ad.d dVar, com.kc.openset.ad.d dVar2);

    private native void b(List<com.kc.openset.ad.d> list);

    private native void c(com.kc.openset.ad.d dVar);

    private native void d(com.kc.openset.ad.d dVar);

    public native com.kc.openset.ad.d a(String str, AdType adType);

    public native void a();

    public native void a(int i);

    public native void a(com.kc.openset.ad.d dVar);

    public native void a(List<com.kc.openset.ad.d> list);

    public native void b(com.kc.openset.ad.d dVar);

    public native boolean b(String str, AdType adType);

    public native com.kc.openset.ad.d c(String str, AdType adType);

    public native void d(String str, AdType adType);

    public native int e(String str, AdType adType);

    public native String toString();
}
