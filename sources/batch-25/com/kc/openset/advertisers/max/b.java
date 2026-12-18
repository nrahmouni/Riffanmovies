package com.kc.openset.advertisers.max;

import android.app.Activity;
import android.view.View;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxAdView;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.base.bridge.BaseBannerBridge;
import com.kc.openset.ad.base.bridge.LossAdData;
import com.kc.openset.ad.base.bridge.WinAdData;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class b extends BaseBannerBridge {
    private WeakReference<MaxAdView> a;
    private MaxAd b;

    @com.qihoo.SdkProtected.OSETSDK.a
    public class a implements MaxAdViewAdListener {
        public final /* synthetic */ MaxAdView a;

        static {
            OSETSDKProtected.interface11(197);
        }

        public a(MaxAdView maxAdView) {
            this.a = maxAdView;
        }

        public native void onAdClicked(MaxAd maxAd);

        public native void onAdCollapsed(MaxAd maxAd);

        public native void onAdDisplayFailed(MaxAd maxAd, MaxError maxError);

        public native void onAdDisplayed(MaxAd maxAd);

        public native void onAdExpanded(MaxAd maxAd);

        public native void onAdHidden(MaxAd maxAd);

        public native void onAdLoadFailed(String str, MaxError maxError);

        public native void onAdLoaded(MaxAd maxAd);
    }

    static {
        OSETSDKProtected.interface11(198);
    }

    public static native /* synthetic */ MaxAd a(b bVar, MaxAd maxAd);

    private native void a(MaxAdView maxAdView);

    public static native /* synthetic */ void a(b bVar);

    public static native /* synthetic */ void a(b bVar, View view);

    public static native /* synthetic */ void a(b bVar, String str, String str2);

    public static native /* synthetic */ void b(b bVar, View view);

    public static native /* synthetic */ void b(b bVar, String str, String str2);

    public static native /* synthetic */ void c(b bVar, View view);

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
