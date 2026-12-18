package com.kc.openset.advertisers.max;

import android.app.Activity;
import android.view.View;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.base.bridge.BaseNativeViewBridge;
import com.kc.openset.ad.base.bridge.LossAdData;
import com.kc.openset.ad.base.bridge.WinAdData;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class g extends BaseNativeViewBridge {
    private MaxAd a;
    private MaxNativeAdLoader b;
    private WeakReference<MaxNativeAdView> c;

    @com.qihoo.SdkProtected.OSETSDK.a
    public class a extends MaxNativeAdListener {
        public a() {
        }

        public void onNativeAdClicked(MaxAd maxAd) {
            super.onNativeAdClicked(maxAd);
            g.a(g.this, maxAd);
            g gVar = g.this;
            g.a(gVar, g.b(gVar));
        }

        public void onNativeAdExpired(MaxAd maxAd) {
            super.onNativeAdExpired(maxAd);
            g.a(g.this, maxAd);
            g.b(g.this, String.valueOf(70031), "广告已过期");
        }

        public void onNativeAdLoadFailed(String str, MaxError maxError) {
            super.onNativeAdLoadFailed(str, maxError);
            g.a(g.this, String.valueOf(maxError.getCode()), maxError.getMessage());
        }

        public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
            super.onNativeAdLoaded(maxNativeAdView, maxAd);
            g.a(g.this, new WeakReference(maxNativeAdView));
            g.a(g.this, maxAd);
            g.a(g.this);
        }
    }

    static {
        OSETSDKProtected.interface11(209);
    }

    public static native /* synthetic */ MaxAd a(g gVar, MaxAd maxAd);

    private native MaxNativeAdView a();

    public static native /* synthetic */ WeakReference a(g gVar, WeakReference weakReference);

    private native void a(MaxNativeAdLoader maxNativeAdLoader);

    public static native /* synthetic */ void a(g gVar);

    public static native /* synthetic */ void a(g gVar, View view);

    public static native /* synthetic */ void a(g gVar, String str, String str2);

    public static native /* synthetic */ MaxNativeAdView b(g gVar);

    public static native /* synthetic */ void b(g gVar, String str, String str2);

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
