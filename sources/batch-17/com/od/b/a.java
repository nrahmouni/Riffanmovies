package com.od.b;

import android.content.Context;
import com.aliyun.sls.android.producer.LogProducerCallback;
import com.aliyun.sls.android.producer.LogProducerClient;
import com.jiagu.sdk.OSETSDKProtected;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class a {
    private static LogProducerClient a;

    /* JADX INFO: renamed from: com.od.b.a$a, reason: collision with other inner class name */
    @com.qihoo.SdkProtected.OSETSDK.a
    public class C0034a implements LogProducerCallback {
        static {
            OSETSDKProtected.interface11(339);
        }

        public native void onCall(int i, String str, String str2, int i2, int i3);
    }

    static {
        OSETSDKProtected.interface11(340);
    }

    private static native String a(Context context, String str);

    private static native void a();

    public static native void a(String str, String str2);

    public static native void b();
}
