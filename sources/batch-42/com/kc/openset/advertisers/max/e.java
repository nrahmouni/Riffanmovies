package com.kc.openset.advertisers.max;

import android.app.Activity;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.base.bridge.BaseInterstitialBridge;
import com.kc.openset.ad.base.bridge.LossAdData;
import com.kc.openset.ad.base.bridge.WinAdData;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class e extends BaseInterstitialBridge {
    private MaxAd a;
    private MaxInterstitialAd b;

    @com.qihoo.SdkProtected.OSETSDK.a
    public class a implements MaxAdListener {
        static {
            OSETSDKProtected.interface11(204);
        }

        public a() {
        }

        public native void onAdClicked(MaxAd maxAd);

        public native void onAdDisplayFailed(MaxAd maxAd, MaxError maxError);

        public native void onAdDisplayed(MaxAd maxAd);

        public native void onAdHidden(MaxAd maxAd);

        public native void onAdLoadFailed(String str, MaxError maxError);

        public native void onAdLoaded(MaxAd maxAd);
    }

    static {
        OSETSDKProtected.interface11(205);
    }

    public static native /* synthetic */ MaxAd a(e eVar, MaxAd maxAd);

    private native void a(MaxInterstitialAd maxInterstitialAd);

    public static native /* synthetic */ void a(e eVar);

    public static native /* synthetic */ void a(e eVar, String str, String str2);

    public static native /* synthetic */ void b(e eVar);

    public static native /* synthetic */ void b(e eVar, String str, String str2);

    public static native /* synthetic */ void c(e eVar);

    public static native /* synthetic */ void d(e eVar);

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

    public native void toShowAd(Activity activity);
}
