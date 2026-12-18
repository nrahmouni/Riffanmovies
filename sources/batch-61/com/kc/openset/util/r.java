package com.kc.openset.util;

import com.jiagu.sdk.OSETSDKProtected;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public final class r {

    @com.qihoo.SdkProtected.OSETSDK.a
    public class a extends ThreadLocal<Map<String, SimpleDateFormat>> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Map<String, SimpleDateFormat> initialValue() {
            return new HashMap();
        }
    }

    static {
        OSETSDKProtected.interface11(335);
        new a();
    }

    private static native long a();

    public static native long a(long j, int i);

    public static native long a(long j, long j2, int i);

    public static native boolean a(long j);

    private static native long b(long j, int i);
}
