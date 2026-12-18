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
public class e extends BaseAdLoad {
    private static final AdType b;
    private OSETInterstitialListener a;

    /* JADX INFO: renamed from: $r8$lambda$PHE51kuJRLRtIBuUrX01ZKKa-To, reason: not valid java name */
    public static native /* synthetic */ void m3$r8$lambda$PHE51kuJRLRtIBuUrX01ZKKaTo(e eVar);

    /* JADX INFO: renamed from: $r8$lambda$aA543UDmZ-gKsFV1hruUMXEj1Eg, reason: not valid java name */
    public static native /* synthetic */ void m4$r8$lambda$aA543UDmZgKsFV1hruUMXEj1Eg(e eVar);

    /* JADX INFO: renamed from: $r8$lambda$okD59E_gZA-gYES2TMOkm1y9lgE, reason: not valid java name */
    public static native /* synthetic */ void m5$r8$lambda$okD59E_gZAgYES2TMOkm1y9lgE(e eVar);

    static {
        OSETSDKProtected.interface11(117);
        b = AdType.AD_INTERSTITIAL_TYPE_HORIZONTAL;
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
