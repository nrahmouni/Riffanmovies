package com.kc.openset.ad.base;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.NativeViewConfig;
import com.kc.openset.ad.base.bridge.AdBridge;
import com.kc.openset.ad.base.bridge.BridgeInterface;
import com.kc.openset.ad.config.AdType;
import com.kc.openset.ad.listener.AdLoadCacheListener;
import com.kc.openset.ad.listener.OSETBaseListener;
import com.kc.openset.bean.InitConfigBean;
import com.kc.openset.bean.OSETLogUploadBean;
import com.kc.openset.bean.Orientation;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public abstract class BaseAdLoad implements AdCoreAction {
    private static final int BID_AD_EXCEPTION_DEFAULT_PRICE = -1;
    private static final int BID_AD_IS_NULL_DEFAULT_PRICE = -1000;
    private static final int DEFAULT_AD_CACHE_TIME = 3600000;
    private static final int DEFAULT_REQUEST_TIMEOUT = 5000;
    private WeakReference<Activity> activityWeakReference;
    private AdBridge adBridge;
    public AdLoadCacheListener adLoadCacheListener;
    private WeakReference<Context> contextWeakReference;
    private WeakReference<Activity> showActivityWeakReference;
    public com.kc.openset.ad.f sortBean;
    private long startCacheTime;
    private long startTime;
    public String verifyStr;
    public static final String BIDDING_RESULT_TYPE_FAIL = OSETSDKProtected.getString2(189);
    public static final String BIDDING_RESULT_TYPE_SUCCESS = OSETSDKProtected.getString2(190);
    private static final String TAG = OSETSDKProtected.getString2(191);
    public boolean timeOut = false;
    public boolean isClick = false;
    private boolean loadSuccess = false;
    private final Handler initDelayHandler = new Handler(Looper.getMainLooper());
    public c activityLifeCycle = new c(this, null);

    @com.qihoo.SdkProtected.OSETSDK.a
    public class a implements BridgeInterface {
        static {
            OSETSDKProtected.interface11(66);
        }

        public a() {
        }

        public native void doAdClick(View view);

        public native void doAdClose(View view);

        public native void doAdImp(View view);

        public native void doAdLoadFailed(String str, String str2);

        public native void doAdLoadSuccess();

        public native void doAdRenderFail(View view, String str, String str2);

        public native void doAdRenderSuccess(View view);

        public native void doAdReward();

        public native void doAdShowFail(String str, String str2);

        public native void doAdSkip();

        public native void doAdVideoComplete(View view);

        public native void doAdVideoContinuePlay(View view);

        public native void doAdVideoEnd();

        public native void doAdVideoPause(View view);

        public native void doAdVideoStart();

        public native void doAdVideoStart(View view);

        public native void doBidFail(String str);

        public native void doBidSuccess(String str);

        public native Map<String, Object> getADNServicesInfo();

        public native Activity getActivity();

        public native int getAdObjIsNullBidDefaultPrice();

        public native Context getContext();

        public native int getDefaultCacheTime();

        public native int getDefaultLoadTimeout();

        public native String getErrorTypeLoad();

        public native String getErrorTypeOther();

        public native String getErrorTypePlay();

        public native int getExceptionBidDefaultPrice();

        public native String getMediaUid();

        public native NativeViewConfig getNativeViewConfig();

        public native Orientation getOrientation();

        public native String getPosId();

        public native double getPrice();

        public native String getRequestId();

        public native String getSsAdId();

        public native long getStartCacheTime();

        public native String getToken();

        public native String getUserId();

        @Deprecated
        public native ViewHolderManager.ViewHolder getViewHolder(Activity activity);

        public native boolean isBidding();

        public native boolean isLoadSuccess();

        public native void requestErrorLogUpLoad(String str, String str2);

        public native void requestErrorLogUpLoad(String str, String str2, String str3);

        public native void viewLoadToShow(View view);
    }

    @com.qihoo.SdkProtected.OSETSDK.a
    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            OSETSDKProtected.interface11(67);
            int[] iArr = new int[InitConfigBean.InitStatus.values().length];
            a = iArr;
            try {
                iArr[InitConfigBean.InitStatus.INIT_STATUS_INIT_FAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[InitConfigBean.InitStatus.INIT_STATUS_INITIALIZING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[InitConfigBean.InitStatus.INIT_STATUS_INIT_SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[InitConfigBean.InitStatus.INIT_STATUS_NORMAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @com.qihoo.SdkProtected.OSETSDK.a
    public class c extends SSActivityLifecycleCallbacks {
        private c() {
        }

        public /* synthetic */ c(BaseAdLoad baseAdLoad, a aVar) {
            this();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (Build.VERSION.SDK_INT >= 29) {
                j.a(activity, BaseAdLoad.this.activityLifeCycle);
            }
            BaseAdLoad.this.destroy();
            super.onActivityDestroyed(activity);
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$-6iVeUlg0GdOxZgEudYX0DfssxE, reason: not valid java name */
    public static native /* synthetic */ void m0$r8$lambda$6iVeUlg0GdOxZgEudYX0DfssxE(BaseAdLoad baseAdLoad);

    public static native /* synthetic */ void $r8$lambda$0xYU6Z7YID2T5jyyo4SnYRUBNAk(BaseAdLoad baseAdLoad, String str, String str2);

    /* JADX INFO: renamed from: $r8$lambda$MpyCG467f-Q0YNS7r6WyJmbM3Jk, reason: not valid java name */
    public static native /* synthetic */ void m1$r8$lambda$MpyCG467fQ0YNS7r6WyJmbM3Jk(BaseAdLoad baseAdLoad);

    public static native /* synthetic */ void $r8$lambda$m56FsiHn528ImqkB5UlxT4R3Qcw(BaseAdLoad baseAdLoad);

    public static native /* synthetic */ void $r8$lambda$uZknGsJJaQJg4xaB2NtBhWI9CUI(BaseAdLoad baseAdLoad, com.kc.openset.ad.d dVar);

    static {
        OSETSDKProtected.interface11(69);
    }

    private native /* synthetic */ void a();

    private native /* synthetic */ void a(com.kc.openset.ad.d dVar);

    private native /* synthetic */ void a(String str, String str2);

    private native /* synthetic */ void b();

    private native void bidFail(com.kc.openset.ad.d dVar, boolean z);

    private native void bidSuccess(com.kc.openset.ad.d dVar);

    private native void bindBridgeInterface();

    private native /* synthetic */ void c();

    private native String getAdFront();

    private native String getLastMethodName();

    private native String getParentAdId();

    private native String getRawEcpm();

    private native String getTag();

    private native boolean isLoadByActivity();

    private native boolean showByChecked(Activity activity, ViewGroup viewGroup, OSETBaseListener oSETBaseListener);

    private native void toLoadAd();

    public native void adActionLog(Class<?> cls);

    public native void bidResultTrack(String str, String str2);

    public native void biddingFail(com.kc.openset.ad.d dVar, boolean z);

    public native void biddingSuccess(com.kc.openset.ad.d dVar);

    public abstract void bindListener(OSETBaseListener oSETBaseListener);

    public native void clickTrackLogUpLoad();

    public native void closeTrackLogUpLoad();

    public native void destroy();

    public native void destroyAd();

    public abstract void doAdClick(View view);

    public abstract void doAdClose(View view);

    public abstract void doAdImp(View view);

    public native void doAdLoadFailed(String str);

    public native void doAdLoadFailed(String str, String str2);

    public native void doAdLoadSuccess();

    public native void doAdRenderFail(View view, String str, String str2);

    public native void doAdRenderSuccess(View view);

    public native void doAdReward();

    public native void doAdShowFail(String str, String str2);

    public native void doAdSkip();

    public native void doAdVideoComplete(View view);

    public native void doAdVideoContinuePlay(View view);

    public native void doAdVideoEnd();

    public native void doAdVideoPause(View view);

    public native void doAdVideoStart();

    public native void doAdVideoStart(View view);

    public abstract void doBidFail(String str);

    public abstract void doBidSuccess(String str);

    public native Map<String, Object> getADNServicesInfo();

    public native Activity getActivity();

    public native int getAdObjIsNullBidDefaultPrice();

    public native String getAdSpotId();

    public abstract AdType getAdType();

    public native String getAdvertisers();

    public native String getCategory();

    public native Context getContext();

    public native int getDefaultCacheTime();

    public native int getDefaultLoadTimeout();

    public native double getEcpm();

    public native String getErrorTypeLoad();

    public native String getErrorTypeOther();

    public native String getErrorTypePlay();

    public native int getExceptionBidDefaultPrice();

    public native String getLogTag();

    public native String getMediaUid();

    public native NativeViewConfig getNativeViewConfig();

    public native Orientation getOrientation();

    public native String getParentRequestId();

    public native String getPosId();

    public native double getPrice();

    public native String getRawPrice();

    public native String getRequestId();

    public native String getSsAdId();

    public native long getStartCacheTime();

    public native String getToken();

    public native int getUpr();

    public native double getUprDouble();

    public native String getUserId();

    public native ViewHolderManager.ViewHolder getViewHolder(Activity activity);

    public native void impTrackLogUpLoad();

    public native void init(Activity activity, Context context, com.kc.openset.ad.f fVar, AdBridge adBridge, AdLoadCacheListener adLoadCacheListener);

    public native boolean isBidding();

    public native boolean isBindActivityLifeCycle();

    public native boolean isInitBeforeLoad();

    public native boolean isLoadSuccess();

    public native boolean isUsable();

    public native void loadAd();

    public native void logError(String str, String str2, String str3, String str4);

    public native void markTimeOut();

    public native void report(OSETLogUploadBean oSETLogUploadBean);

    public native void requestErrorLogUpLoad(String str, String str2, String str3);

    public native void requestResultLogUpLoad(OSETLogUploadBean.ResultType resultType, String str, String str2);

    public native void requestSuccessLogUpLoad();

    public native boolean showAd(Activity activity, ViewGroup viewGroup, OSETBaseListener oSETBaseListener);

    public native boolean showAd(Activity activity, OSETBaseListener oSETBaseListener);

    public abstract void showFailNotifyClient(String str, String str2);

    public abstract void skipNotifyClient();

    public native void skipTrackLogUpLoad();

    public native void toShowAd(Activity activity);

    public native void toShowAd(Activity activity, ViewGroup viewGroup);

    public native void unregisterActivityLifecycle();

    public native void viewLoadToShow(View view);
}
