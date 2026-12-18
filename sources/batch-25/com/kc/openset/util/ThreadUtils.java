package com.kc.openset.util;

import android.os.Handler;
import android.os.Looper;
import com.jiagu.sdk.OSETSDKProtected;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class ThreadUtils {
    private static final Handler a;

    @com.qihoo.SdkProtected.OSETSDK.a
    public interface UICallBack {
        void onUIThread();
    }

    /* JADX INFO: renamed from: $r8$lambda$0GYu38ojRfi7R68kuwShV-t7l2g, reason: not valid java name */
    public static native /* synthetic */ void m1061$r8$lambda$0GYu38ojRfi7R68kuwShVt7l2g(UICallBack uICallBack);

    public static native /* synthetic */ void $r8$lambda$QCYunzpSfaZ8U1VFAiGQYhCmBoI(UICallBack uICallBack);

    static {
        OSETSDKProtected.interface11(309);
        a = new Handler(Looper.getMainLooper());
    }

    private static native /* synthetic */ void a(UICallBack uICallBack);

    public static native void a(UICallBack uICallBack, long j);

    private static native /* synthetic */ void b(UICallBack uICallBack);

    public static native void c(UICallBack uICallBack);
}
