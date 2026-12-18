package com.kc.openset.advertisers.max;

import android.app.Activity;
import android.view.ViewGroup;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxAppOpenAd;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.base.bridge.BaseSplashBridge;
import com.kc.openset.ad.base.bridge.LossAdData;
import com.kc.openset.ad.base.bridge.WinAdData;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class a extends BaseSplashBridge {
    private MaxAppOpenAd a;
    private MaxAd b;

    /* JADX INFO: renamed from: com.kc.openset.advertisers.max.a$a, reason: collision with other inner class name */
    @com.qihoo.SdkProtected.OSETSDK.a
    public class C0011a implements MaxAdListener {
        static {
            OSETSDKProtected.interface11(195);
        }

        public C0011a() {
        }

        public native void onAdClicked(MaxAd maxAd);

        public native void onAdDisplayFailed(MaxAd maxAd, MaxError maxError);

        public native void onAdDisplayed(MaxAd maxAd);

        public native void onAdHidden(MaxAd maxAd);

        public native void onAdLoadFailed(String str, MaxError maxError);

        public native void onAdLoaded(MaxAd maxAd);
    }

    static {
        OSETSDKProtected.interface11(196);
    }

    public static native /* synthetic */ MaxAd a(a aVar, MaxAd maxAd);

    private native void a(MaxAppOpenAd maxAppOpenAd);

    public static native /* synthetic */ void a(a aVar);

    public static native /* synthetic */ void a(a aVar, String str, String str2);

    public static native /* synthetic */ void b(a aVar);

    public static native /* synthetic */ void b(a aVar, String str, String str2);

    public static native /* synthetic */ void c(a aVar);

    public static native /* synthetic */ void d(a aVar);

    public native void bidFail(WinAdData winAdData, boolean z);

    public native void bidSuccess(LossAdData lossAdData);

    public native void destroyAd();

    public native String getAdFront();

    public native String getAdvertisers();

    public native double getEcpm();

    public native String getLogTag();

    public native String getParentAdId();

    public native boolean isUsable();

    public native void toLoadAd();

    public native void toShowAd(Activity activity, ViewGroup viewGroup);
}
