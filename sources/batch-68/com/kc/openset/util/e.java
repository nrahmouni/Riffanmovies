package com.kc.openset.util;

import android.content.SharedPreferences;
import com.jiagu.sdk.OSETSDKProtected;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public final class e {
    private static final Map<String, e> b;
    private SharedPreferences a;

    static {
        OSETSDKProtected.interface11(319);
        b = new HashMap();
    }

    private e(String str, int i) {
        this.a = ContextUtils.getContext().getSharedPreferences(str, i);
    }

    public static native e a(String str, int i);

    public static native e b(String str);

    private static native boolean e(String str);

    public native long a(String str, long j2);

    public native String a(String str, String str2);

    public native void a(String str, int i, boolean z);

    public native void a(String str, long j2, boolean z);

    public native void a(String str, String str2, boolean z);

    public native void a(String str, boolean z, boolean z2);

    public native boolean a(String str);

    public native boolean a(String str, boolean z);

    public native int b(String str, int i);

    public native void b(String str, String str2);

    public native long c(String str);

    public native String d(String str);
}
