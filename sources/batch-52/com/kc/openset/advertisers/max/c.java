package com.kc.openset.advertisers.max;

import android.app.Activity;
import android.view.View;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.base.bridge.BaseDrawNativeBridge;
import com.kc.openset.ad.base.bridge.LossAdData;
import com.kc.openset.ad.base.bridge.WinAdData;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class c extends BaseDrawNativeBridge {
    private MaxAd a;
    private MaxNativeAdLoader b;
    private WeakReference<MaxNativeAdView> c;

    @com.qihoo.SdkProtected.OSETSDK.a
    public class a extends MaxNativeAdListener {
        public a() {
        }

        public void onNativeAdClicked(MaxAd maxAd) {
            super.onNativeAdClicked(maxAd);
            c.a(c.this, maxAd);
            c cVar = c.this;
            c.a(cVar, c.b(cVar));
        }

        public void onNativeAdExpired(MaxAd maxAd) {
            super.onNativeAdExpired(maxAd);
            c.a(c.this, maxAd);
            c.b(c.this, String.valueOf(70031), "广告已过期");
        }

        public void onNativeAdLoadFailed(String str, MaxError maxError) {
            super.onNativeAdLoadFailed(str, maxError);
            c.a(c.this, String.valueOf(maxError.getCode()), maxError.getMessage());
        }

        public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
            super.onNativeAdLoaded(maxNativeAdView, maxAd);
            c.a(c.this, new WeakReference(maxNativeAdView));
            c.a(c.this, maxAd);
            c.a(c.this);
        }
    }

    static {
        OSETSDKProtected.interface11(200);
    }

    public static native /* synthetic */ MaxAd a(c cVar, MaxAd maxAd);

    private native MaxNativeAdView a();

    public static native /* synthetic */ WeakReference a(c cVar, WeakReference weakReference);

    private native void a(MaxNativeAdLoader maxNativeAdLoader);

    public static native /* synthetic */ void a(c cVar);

    public static native /* synthetic */ void a(c cVar, View view);

    public static native /* synthetic */ void a(c cVar, String str, String str2);

    public static native /* synthetic */ MaxNativeAdView b(c cVar);

    public static native /* synthetic */ void b(c cVar, String str, String str2);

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
