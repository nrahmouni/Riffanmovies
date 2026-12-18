package com.kc.openset.advertisers.max;

import android.app.Activity;
import android.view.View;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.base.bridge.BaseNativeBridge;
import com.kc.openset.ad.base.bridge.LossAdData;
import com.kc.openset.ad.base.bridge.WinAdData;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class f extends BaseNativeBridge {
    private MaxAd a;
    private MaxNativeAdLoader b;
    private WeakReference<MaxNativeAdView> c;

    @com.qihoo.SdkProtected.OSETSDK.a
    public class a extends MaxNativeAdListener {
        public a() {
        }

        public void onNativeAdClicked(MaxAd maxAd) {
            super.onNativeAdClicked(maxAd);
            f.a(f.this, maxAd);
            f fVar = f.this;
            f.a(fVar, f.b(fVar));
        }

        public void onNativeAdExpired(MaxAd maxAd) {
            super.onNativeAdExpired(maxAd);
            f.a(f.this, maxAd);
            f.b(f.this, String.valueOf(70031), "广告已过期");
        }

        public void onNativeAdLoadFailed(String str, MaxError maxError) {
            super.onNativeAdLoadFailed(str, maxError);
            f.a(f.this, String.valueOf(maxError.getCode()), maxError.getMessage());
        }

        public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
            super.onNativeAdLoaded(maxNativeAdView, maxAd);
            f.a(f.this, new WeakReference(maxNativeAdView));
            f.a(f.this, maxAd);
            f.a(f.this);
        }
    }

    static {
        OSETSDKProtected.interface11(207);
    }

    public static native /* synthetic */ MaxAd a(f fVar, MaxAd maxAd);

    private native MaxNativeAdView a();

    public static native /* synthetic */ WeakReference a(f fVar, WeakReference weakReference);

    private native void a(MaxNativeAdLoader maxNativeAdLoader);

    public static native /* synthetic */ void a(f fVar);

    public static native /* synthetic */ void a(f fVar, View view);

    public static native /* synthetic */ void a(f fVar, String str, String str2);

    public static native /* synthetic */ MaxNativeAdView b(f fVar);

    public static native /* synthetic */ void b(f fVar, String str, String str2);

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
