package com.kc.openset.bridge;

import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.listener.OSETAppOpenListener;
import com.kc.openset.ad.listener.OSETInterstitialListener;
import com.kc.openset.ad.listener.OSETRewardListener;
import com.kc.openset.listener.OSETInitListener;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class CocosBridge {
    private static final Handler a;
    private static Method b;
    private static Method c;
    private static Method d;
    private static boolean e;

    @com.qihoo.SdkProtected.OSETSDK.a
    public class a implements OSETInitListener {
        static {
            OSETSDKProtected.interface11(258);
        }

        public native void onError(String str);

        public native void onSuccess();
    }

    @com.qihoo.SdkProtected.OSETSDK.a
    public class b implements OSETRewardListener {
        static {
            OSETSDKProtected.interface11(259);
        }

        public native void onClick();

        public native void onClose(String str);

        public native void onError(String str, String str2);

        public native void onReward(String str, double d);

        public native void onServiceResponse(int i);

        public native void onShow(String str);

        public native void onVideoEnd(String str);

        public native void onVideoStart();
    }

    @com.qihoo.SdkProtected.OSETSDK.a
    public class c implements OSETAppOpenListener {
        public final /* synthetic */ ViewGroup a;
        public final /* synthetic */ FrameLayout b;

        static {
            OSETSDKProtected.interface11(260);
        }

        public c(ViewGroup viewGroup, FrameLayout frameLayout) {
            this.a = viewGroup;
            this.b = frameLayout;
        }

        public native void onClick();

        public native void onClose();

        public native void onError(String str, String str2);

        public native void onShow();
    }

    @com.qihoo.SdkProtected.OSETSDK.a
    public class d implements OSETInterstitialListener {
        static {
            OSETSDKProtected.interface11(261);
        }

        @Override // com.kc.openset.ad.listener.OSETInterstitialListener
        public native void onClick();

        @Override // com.kc.openset.ad.listener.OSETInterstitialListener
        public native void onClose();

        public native void onError(String str, String str2);

        @Override // com.kc.openset.ad.listener.OSETInterstitialListener
        public native void onShow();
    }

    @com.qihoo.SdkProtected.OSETSDK.a
    public class e implements OSETInterstitialListener {
        static {
            OSETSDKProtected.interface11(262);
        }

        @Override // com.kc.openset.ad.listener.OSETInterstitialListener
        public native void onClick();

        @Override // com.kc.openset.ad.listener.OSETInterstitialListener
        public native void onClose();

        public native void onError(String str, String str2);

        @Override // com.kc.openset.ad.listener.OSETInterstitialListener
        public native void onShow();
    }

    public static native /* synthetic */ void $r8$lambda$7qKfSFqOMW89BaebEKwiQ1bZmwI(String str, String str2);

    /* JADX INFO: renamed from: $r8$lambda$8-iqd3FGzwNQSE1zhf8FsfpMp40, reason: not valid java name */
    public static native /* synthetic */ void m1058$r8$lambda$8iqd3FGzwNQSE1zhf8FsfpMp40(String str);

    /* JADX INFO: renamed from: $r8$lambda$8zWWE8i8cYb9Nl-cwPDAqtf8D6E, reason: not valid java name */
    public static native /* synthetic */ void m1059$r8$lambda$8zWWE8i8cYb9NlcwPDAqtf8D6E(String str, String str2);

    /* JADX INFO: renamed from: $r8$lambda$I0MRyMZP-hiF5cjHoyeCr-HS9UM, reason: not valid java name */
    public static native /* synthetic */ void m1060$r8$lambda$I0MRyMZPhiF5cjHoyeCrHS9UM(String str);

    public static native /* synthetic */ void $r8$lambda$M5uyGmvpsHaCWqo6Ux_jqx_PZPQ(String str, String str2);

    public static native /* synthetic */ void $r8$lambda$hGjb2f08BsXwEPbOlgAJ5XnAHZw();

    public static native /* synthetic */ void $r8$lambda$nRH7pZhjZEnpUTKXnTwVRe7m5dY(String str);

    public static native /* synthetic */ void $r8$lambda$ppXmIpzmpmtM8A5mUBoLpuhnyDM(String str, String str2);

    public static native /* synthetic */ void $r8$lambda$sU0zZjjCw6bQ_zoXT5FqB7FupBo();

    public static native /* synthetic */ void $r8$lambda$tnSA3FziBR_2Uhktelvu7WoSqY0(String str);

    static {
        OSETSDKProtected.interface11(263);
        a = new Handler(Looper.getMainLooper());
        e = true;
    }

    private static native void a();

    private static native void a(Runnable runnable);

    public static native /* synthetic */ void a(String str);

    private static native /* synthetic */ void a(String str, String str2);

    private static native void b();

    private static native /* synthetic */ void b(String str);

    private static native /* synthetic */ void b(String str, String str2);

    private static native void c();

    private static native /* synthetic */ void c(String str);

    private static native /* synthetic */ void c(String str, String str2);

    private static native /* synthetic */ void d();

    private static native /* synthetic */ void d(String str);

    private static native /* synthetic */ void d(String str, String str2);

    private static native /* synthetic */ void e();

    private static native /* synthetic */ void e(String str);

    private static native void f(String str);

    public static native void initSdk(String str, String str2);

    public static native void preLoadHorizontalInsert(String str, String str2);

    public static native void preLoadInsert(String str, String str2);

    public static native void preLoadReward(String str, String str2);

    public static native void showHorizontalInsert();

    public static native void showInsert();

    public static native void showReward(String str);

    public static native void showSplash(String str);

    public static native void showToast(String str);
}
