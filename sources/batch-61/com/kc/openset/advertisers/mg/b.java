package com.kc.openset.advertisers.mg;

import android.app.Activity;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.base.bridge.BaseInterstitialBridge;
import com.kc.openset.ad.base.bridge.LossAdData;
import com.kc.openset.ad.base.bridge.WinAdData;
import com.mbridge.msdk.interstitialvideo.out.InterstitialVideoListener;
import com.mbridge.msdk.interstitialvideo.out.MBBidInterstitialVideoHandler;
import com.mbridge.msdk.interstitialvideo.out.MBInterstitialVideoHandler;
import com.mbridge.msdk.mbbid.out.BidListennning;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class b extends BaseInterstitialBridge {
    private String a;
    private MBBidInterstitialVideoHandler b;
    private MBInterstitialVideoHandler c;
    private BidResponsed d;

    @com.qihoo.SdkProtected.OSETSDK.a
    public class a implements BidListennning {
        static {
            OSETSDKProtected.interface11(214);
        }

        public a() {
        }

        public native void onFailed(String str);

        public native void onSuccessed(BidResponsed bidResponsed);
    }

    /* JADX INFO: renamed from: com.kc.openset.advertisers.mg.b$b, reason: collision with other inner class name */
    @com.qihoo.SdkProtected.OSETSDK.a
    public class C0008b implements InterstitialVideoListener {
        static {
            OSETSDKProtected.interface11(215);
        }

        public C0008b() {
        }

        public native void onAdClose(MBridgeIds mBridgeIds, RewardInfo rewardInfo);

        public native void onAdCloseWithIVReward(MBridgeIds mBridgeIds, RewardInfo rewardInfo);

        public native void onAdShow(MBridgeIds mBridgeIds);

        public native void onEndcardShow(MBridgeIds mBridgeIds);

        public native void onLoadSuccess(MBridgeIds mBridgeIds);

        public native void onShowFail(MBridgeIds mBridgeIds, String str);

        public native void onVideoAdClicked(MBridgeIds mBridgeIds);

        public native void onVideoComplete(MBridgeIds mBridgeIds);

        public native void onVideoLoadFail(MBridgeIds mBridgeIds, String str);

        public native void onVideoLoadSuccess(MBridgeIds mBridgeIds);
    }

    @com.qihoo.SdkProtected.OSETSDK.a
    public class c implements InterstitialVideoListener {
        static {
            OSETSDKProtected.interface11(216);
        }

        public c() {
        }

        public native void onAdClose(MBridgeIds mBridgeIds, RewardInfo rewardInfo);

        public native void onAdCloseWithIVReward(MBridgeIds mBridgeIds, RewardInfo rewardInfo);

        public native void onAdShow(MBridgeIds mBridgeIds);

        public native void onEndcardShow(MBridgeIds mBridgeIds);

        public native void onLoadSuccess(MBridgeIds mBridgeIds);

        public native void onShowFail(MBridgeIds mBridgeIds, String str);

        public native void onVideoAdClicked(MBridgeIds mBridgeIds);

        public native void onVideoComplete(MBridgeIds mBridgeIds);

        public native void onVideoLoadFail(MBridgeIds mBridgeIds, String str);

        public native void onVideoLoadSuccess(MBridgeIds mBridgeIds);
    }

    static {
        OSETSDKProtected.interface11(217);
    }

    public static native /* synthetic */ BidResponsed a(b bVar, BidResponsed bidResponsed);

    public static native /* synthetic */ String a(b bVar, String str);

    private native void a();

    public static native /* synthetic */ void a(b bVar);

    public static native /* synthetic */ void a(b bVar, String str, String str2);

    private native void a(MBBidInterstitialVideoHandler mBBidInterstitialVideoHandler);

    private native void a(MBInterstitialVideoHandler mBInterstitialVideoHandler);

    private native void b();

    public static native /* synthetic */ void b(b bVar);

    public static native /* synthetic */ void b(b bVar, String str, String str2);

    public static native /* synthetic */ void c(b bVar);

    public static native /* synthetic */ void c(b bVar, String str, String str2);

    public static native /* synthetic */ void d(b bVar);

    public static native /* synthetic */ void d(b bVar, String str, String str2);

    public static native /* synthetic */ void e(b bVar);

    public static native /* synthetic */ void e(b bVar, String str, String str2);

    public static native /* synthetic */ void f(b bVar);

    public static native /* synthetic */ void g(b bVar);

    public static native /* synthetic */ void h(b bVar);

    public static native /* synthetic */ void i(b bVar);

    public native void bidFail(WinAdData winAdData, boolean z);

    public native void bidSuccess(LossAdData lossAdData);

    public native void destroyAd();

    public native String getAdFront();

    public native String getAdvertisers();

    public native double getEcpm();

    public native String getLogTag();

    public native String getParentAdId();

    public native String getRawEcpm();

    public native boolean isUsable();

    public native void toLoadAd();

    public native void toShowAd(Activity activity);
}
