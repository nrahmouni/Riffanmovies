package com.kc.openset.bridge;

import android.app.Activity;
import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.listener.OSETAppOpenListener;
import com.kc.openset.ad.listener.OSETInterstitialListener;
import com.kc.openset.ad.listener.OSETRewardListener;
import com.kc.openset.listener.OSETInitListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class UnityBridge {
    private static final Handler a;

    @com.qihoo.SdkProtected.OSETSDK.a
    public class a implements OSETAppOpenListener {
        public final /* synthetic */ OSETAppOpenListener a;
        public final /* synthetic */ ViewGroup b;
        public final /* synthetic */ FrameLayout c;

        static {
            OSETSDKProtected.interface11(273);
        }

        public a(OSETAppOpenListener oSETAppOpenListener, ViewGroup viewGroup, FrameLayout frameLayout) {
            this.a = oSETAppOpenListener;
            this.b = viewGroup;
            this.c = frameLayout;
        }

        public native void onClick();

        public native void onClose();

        public native void onError(String str, String str2);

        public native void onShow();
    }

    public static native /* synthetic */ void $r8$lambda$3sdDP8pmY9zqT3nALAPdHeTX0ao(Activity activity, OSETInterstitialListener oSETInterstitialListener);

    public static native /* synthetic */ void $r8$lambda$8vtezEbOHJuIbHsTCu62DgVz3SE(Activity activity, OSETInterstitialListener oSETInterstitialListener);

    public static native /* synthetic */ void $r8$lambda$D8HacKqB9pPkWAayesA18ohIF5M(Activity activity, String str, String str2);

    public static native /* synthetic */ void $r8$lambda$DQ8slq6ZaR2Zhax8Ej2Q6V8420c(String str);

    public static native /* synthetic */ void $r8$lambda$SPY5Vfr_3tPRYPNStGVYE5HPDI0(Activity activity, String str, String str2);

    public static native /* synthetic */ void $r8$lambda$Yx6zK8rY5DrVkmwrwheHQuNHuBE(Activity activity, String str, String str2);

    public static native /* synthetic */ void $r8$lambda$cHv8GnDPNBvK85YVQNEzN2Z83Og(Activity activity, String str, OSETAppOpenListener oSETAppOpenListener);

    /* JADX INFO: renamed from: $r8$lambda$rB6yTFN3v-226LW0begn5GxUcBs, reason: not valid java name */
    public static native /* synthetic */ void m874$r8$lambda$rB6yTFN3v226LW0begn5GxUcBs(String str, Activity activity, OSETRewardListener oSETRewardListener);

    static {
        OSETSDKProtected.interface11(274);
        a = new Handler(Looper.getMainLooper());
    }

    private static native /* synthetic */ void a(Activity activity, OSETInterstitialListener oSETInterstitialListener);

    private static native /* synthetic */ void a(Activity activity, String str, OSETAppOpenListener oSETAppOpenListener);

    private static native /* synthetic */ void a(Activity activity, String str, String str2);

    private static native /* synthetic */ void a(String str);

    private static native /* synthetic */ void a(String str, Activity activity, OSETRewardListener oSETRewardListener);

    private static native /* synthetic */ void b(Activity activity, OSETInterstitialListener oSETInterstitialListener);

    private static native /* synthetic */ void b(Activity activity, String str, String str2);

    private static native /* synthetic */ void c(Activity activity, String str, String str2);

    public static native void initSdk(Application application, String str, String str2, OSETInitListener oSETInitListener);

    public static native void preLoadHorizontal(Activity activity, String str, String str2);

    public static native void preLoadInsert(Activity activity, String str, String str2);

    public static native void preLoadReward(Activity activity, String str, String str2);

    public static native void showInsert(Activity activity, OSETInterstitialListener oSETInterstitialListener);

    public static native void showInsertHorizontal(Activity activity, OSETInterstitialListener oSETInterstitialListener);

    public static native void showReward(Activity activity, String str, OSETRewardListener oSETRewardListener);

    public static native void showSplash(Activity activity, String str, OSETAppOpenListener oSETAppOpenListener);

    public static native void showToast(String str);
}
