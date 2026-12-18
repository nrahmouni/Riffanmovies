package com.kc.openset.advertisers.max;

import android.app.Activity;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.base.bridge.BaseRewardBridge;
import com.kc.openset.ad.base.bridge.LossAdData;
import com.kc.openset.ad.base.bridge.WinAdData;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class h extends BaseRewardBridge {
    private static boolean c = true;
    private MaxAd a;
    private MaxRewardedAd b;

    @com.qihoo.SdkProtected.OSETSDK.a
    public class a implements MaxRewardedAdListener {
        static {
            OSETSDKProtected.interface11(210);
        }

        public a() {
        }

        public native void onAdClicked(MaxAd maxAd);

        public native void onAdDisplayFailed(MaxAd maxAd, MaxError maxError);

        public native void onAdDisplayed(MaxAd maxAd);

        public native void onAdHidden(MaxAd maxAd);

        public native void onAdLoadFailed(String str, MaxError maxError);

        public native void onAdLoaded(MaxAd maxAd);

        public native void onUserRewarded(MaxAd maxAd, MaxReward maxReward);
    }

    static {
        OSETSDKProtected.interface11(211);
    }

    public static native /* synthetic */ MaxAd a(h hVar, MaxAd maxAd);

    private native void a(MaxRewardedAd maxRewardedAd);

    public static native /* synthetic */ void a(h hVar);

    public static native /* synthetic */ void a(h hVar, String str, String str2);

    public static native /* synthetic */ boolean a(boolean z);

    public static native /* synthetic */ void b(h hVar);

    public static native /* synthetic */ void b(h hVar, String str, String str2);

    public static native /* synthetic */ void c(h hVar);

    public static native /* synthetic */ void d(h hVar);

    public static native /* synthetic */ void e(h hVar);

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
