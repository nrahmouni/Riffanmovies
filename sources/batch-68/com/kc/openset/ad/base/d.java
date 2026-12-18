package com.kc.openset.ad.base;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.config.AdType;
import com.kc.openset.ad.listener.OSETBaseListener;
import com.kc.openset.ad.listener.OSETInterstitialListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class d extends BaseAdLoad {
    private static final AdType b;
    private OSETInterstitialListener a;

    public static native /* synthetic */ void $r8$lambda$2iKroZylstayhRk9T2MNlP1GaL0(d dVar);

    public static native /* synthetic */ void $r8$lambda$9ZfXTKt_SPF7csl26vzw10geZuw(d dVar);

    /* JADX INFO: renamed from: $r8$lambda$RJTnuJIAKtlJH-gViV5SNS3kSDw, reason: not valid java name */
    public static native /* synthetic */ void m2$r8$lambda$RJTnuJIAKtlJHgViV5SNS3kSDw(d dVar);

    static {
        OSETSDKProtected.interface11(113);
        b = AdType.AD_TYPE_INTERSTITIAL;
    }

    private native /* synthetic */ void d();

    private native /* synthetic */ void e();

    private native /* synthetic */ void f();

    public native void bindListener(OSETBaseListener oSETBaseListener);

    public native void destroy();

    public native void doAdClick(View view);

    public native void doAdClose(View view);

    public native void doAdImp(View view);

    public native void doBidFail(String str);

    public native void doBidSuccess(String str);

    public native AdType getAdType();

    public native void showFailNotifyClient(String str, String str2);

    public native void skipNotifyClient();

    public native void toShowAd(Activity activity, ViewGroup viewGroup);
}
