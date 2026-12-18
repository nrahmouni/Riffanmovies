package com.kc.openset.ad;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.ViewGroup;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.OnVerifyResultListener;
import com.kc.openset.ad.config.AdType;
import com.kc.openset.ad.config.AdapterType;
import com.kc.openset.ad.config.DataType;
import com.kc.openset.ad.listener.AdLoadCacheListener;
import com.kc.openset.ad.listener.OSETBaseListener;
import com.kc.openset.bean.OSETLogUploadBean;
import com.kc.openset.util.l;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public abstract class BaseAdCache {
    private static final long CLICK_TIME_INTERVAL = 500;
    public static final int DEFAULT_CACHE_NUMBER = 5;
    private static final int DEFAULT_GROUP_TIME_OUT = 6000;
    private static final double DEFAULT_RECORD_LOW_PRICE = -1000.0d;
    private static final int DEFAULT_TOTAL_TIME_OUT = 60000;
    private static final String TAG = OSETSDKProtected.getString2(80);
    private static final int TYPE_GROUP_TIME_OUT = 100;
    private static final int TYPE_TOTAL_TIME_OUT = 101;
    private static WeakReference<Context> mContext;
    private static WeakReference<Activity> mLoadActivity;
    private Queue<com.kc.openset.ad.c> adSortInfoBeans;
    private WeakReference<ViewGroup> container;
    private DataType dataType;
    public OSETBaseListener osetBaseListener;
    private WeakReference<Activity> showActivity;
    private long startTime;
    public String mPosId = "";
    private final List<com.kc.openset.ad.d> mBiddingList = new ArrayList();
    private final List<com.kc.openset.ad.d> mDataList = new ArrayList();
    private boolean afterLoadingShow = false;
    private double currentBiddingBestPrice = DEFAULT_RECORD_LOW_PRICE;
    private int mCurrentNumberOfSingleTask = 0;
    private final com.kc.openset.util.f mCacheSortList = new com.kc.openset.util.f();
    private int mCacheSortNumber = 5;
    private int groupTimeOut = DEFAULT_GROUP_TIME_OUT;
    private int totalTimeOut = DEFAULT_TOTAL_TIME_OUT;
    private ArrayList<f> currentLoadGroup = new ArrayList<>();
    private final com.kc.openset.ad.a adFactory = new com.kc.openset.ad.a();
    private final AtomicInteger mAtoTaskCompletedNumber = new AtomicInteger(0);
    private final AtomicBoolean mAtoHasSuccessData = new AtomicBoolean(false);
    private boolean isStarted = false;
    private long lastShowTime = 0L;
    private final Handler timeOutHandler = new a(Looper.getMainLooper());
    private boolean isLoad = false;
    public final AdLoadCacheListener adLoadListener = new c();

    @com.qihoo.SdkProtected.OSETSDK.a
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == BaseAdCache.TYPE_GROUP_TIME_OUT) {
                Iterator it = BaseAdCache.access$000(BaseAdCache.this).iterator();
                while (it.hasNext()) {
                    BaseAdCache.access$100(BaseAdCache.this, (f) it.next(), OSETLogUploadBean.ResultType.TIMEOUT);
                }
                l.h(BaseAdCache.this.getTag(), "组超时");
                l.h(BaseAdCache.this.getTag(), "组超时后剩余未加载广告=" + BaseAdCache.access$000(BaseAdCache.this).toString());
            } else {
                if (i != BaseAdCache.TYPE_TOTAL_TIME_OUT) {
                    return;
                }
                BaseAdCache.access$300(BaseAdCache.this).removeCallbacksAndMessages(null);
                l.h(BaseAdCache.this.getTag(), "全局超时");
                l.h(BaseAdCache.this.getTag(), "全局超时后剩余当前组广告=" + BaseAdCache.access$000(BaseAdCache.this).toString());
                l.h(BaseAdCache.this.getTag(), "全局超时后剩余未加载广告=" + BaseAdCache.access$400(BaseAdCache.this).toString());
                Iterator it2 = BaseAdCache.access$000(BaseAdCache.this).iterator();
                while (it2.hasNext()) {
                    BaseAdCache.access$100(BaseAdCache.this, (f) it2.next(), OSETLogUploadBean.ResultType.TOTAL_TIMEOUT);
                }
                while (!BaseAdCache.access$400(BaseAdCache.this).isEmpty()) {
                    com.kc.openset.ad.c cVar = (com.kc.openset.ad.c) BaseAdCache.access$400(BaseAdCache.this).poll();
                    if (cVar != null) {
                        Iterator it3 = cVar.b().iterator();
                        while (it3.hasNext()) {
                            BaseAdCache.access$100(BaseAdCache.this, (f) it3.next(), OSETLogUploadBean.ResultType.TIMEOUT);
                        }
                    }
                }
            }
            BaseAdCache.access$200(BaseAdCache.this);
        }
    }

    @com.qihoo.SdkProtected.OSETSDK.a
    public class b implements OSETHttpUtils.ICallBack {
        static {
            OSETSDKProtected.interface11(31);
        }

        public b() {
        }

        public native void onLoadFail(String str, String str2);

        public native void onSuccess(com.kc.openset.ad.b bVar);
    }

    @com.qihoo.SdkProtected.OSETSDK.a
    public class c implements AdLoadCacheListener {
        static {
            OSETSDKProtected.interface11(32);
        }

        public c() {
        }

        @Override // com.kc.openset.ad.listener.AdLoadCacheListener
        public native void onFail(String str, String str2);

        @Override // com.kc.openset.ad.listener.AdLoadCacheListener
        public native void onFail(String str, String str2, com.kc.openset.ad.d dVar);

        @Override // com.kc.openset.ad.listener.AdLoadCacheListener
        public native void onSuccess(com.kc.openset.ad.d dVar);

        @Override // com.kc.openset.ad.listener.AdLoadCacheListener
        public native void onTimeOut(com.kc.openset.ad.d dVar);
    }

    @com.qihoo.SdkProtected.OSETSDK.a
    public static /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            OSETSDKProtected.interface11(33);
            int[] iArr = new int[DataType.values().length];
            a = iArr;
            try {
                iArr[DataType.BIDDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[DataType.FP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[DataType.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        OSETSDKProtected.interface11(34);
    }

    public static native /* synthetic */ ArrayList access$000(BaseAdCache baseAdCache);

    public static native /* synthetic */ void access$100(BaseAdCache baseAdCache, f fVar, OSETLogUploadBean.ResultType resultType);

    public static native /* synthetic */ AtomicInteger access$1000(BaseAdCache baseAdCache);

    public static native /* synthetic */ int access$1100(BaseAdCache baseAdCache);

    public static native /* synthetic */ void access$1200(BaseAdCache baseAdCache, String str, OSETLogUploadBean.ResultType resultType);

    public static native /* synthetic */ DataType access$1300(BaseAdCache baseAdCache);

    public static native /* synthetic */ void access$1400(BaseAdCache baseAdCache);

    public static native /* synthetic */ void access$1500(BaseAdCache baseAdCache);

    public static native /* synthetic */ AtomicBoolean access$1600(BaseAdCache baseAdCache);

    public static native /* synthetic */ void access$1700(BaseAdCache baseAdCache, com.kc.openset.ad.d dVar);

    public static native /* synthetic */ void access$1800(BaseAdCache baseAdCache, com.kc.openset.ad.d dVar);

    public static native /* synthetic */ void access$200(BaseAdCache baseAdCache);

    public static native /* synthetic */ Handler access$300(BaseAdCache baseAdCache);

    public static native /* synthetic */ Queue access$400(BaseAdCache baseAdCache);

    public static native /* synthetic */ Queue access$402(BaseAdCache baseAdCache, Queue queue);

    public static native /* synthetic */ int access$500(BaseAdCache baseAdCache);

    public static native /* synthetic */ int access$502(BaseAdCache baseAdCache, int i);

    public static native /* synthetic */ int access$600(BaseAdCache baseAdCache);

    public static native /* synthetic */ int access$602(BaseAdCache baseAdCache, int i);

    public static native /* synthetic */ int access$700(BaseAdCache baseAdCache);

    public static native /* synthetic */ int access$702(BaseAdCache baseAdCache, int i);

    public static native /* synthetic */ com.kc.openset.util.f access$800(BaseAdCache baseAdCache);

    public static native /* synthetic */ void access$900(BaseAdCache baseAdCache, com.kc.openset.ad.c cVar);

    private native void biddingAdFail();

    private native void biddingAdSuccess(com.kc.openset.ad.d dVar);

    private native void dealWithBiddingData();

    private native Context getContext();

    private native Activity getLoadActivity();

    private native void groupLoadComplete();

    private native boolean isCanShow();

    private native void load();

    private native void loadAd(com.kc.openset.ad.c cVar);

    private native void loadSuccess();

    private native void loadTimeOut();

    private native void markImpUser();

    private native void normalAdFail();

    private native void normalAdSuccess(com.kc.openset.ad.d dVar);

    private native void removeList(String str, OSETLogUploadBean.ResultType resultType);

    private native void requestResultLogUpLoad(f fVar, OSETLogUploadBean.ResultType resultType);

    private native void toBiddingWithNormal();

    private native void toShow(Activity activity, ViewGroup viewGroup, OSETBaseListener oSETBaseListener);

    public native boolean adTypeCheck();

    public native void bindOtherData(f fVar);

    public abstract AdType getAdType();

    public abstract AdapterType getAdapterType();

    public native String getTag();

    public native boolean isShowByActivity();

    public native void loadFailForClient(String str, String str2);

    public native BaseAdCache setContext(Activity activity);

    public native void setInitContext(Context context);

    public native BaseAdCache setPosId(String str);

    public native BaseAdCache setUserId(String str);

    public native void showAd(Activity activity, ViewGroup viewGroup, OSETBaseListener oSETBaseListener);

    public native void showAd(Activity activity, OSETBaseListener oSETBaseListener);

    public native void startLoad();

    public native void verify(String str, OnVerifyResultListener onVerifyResultListener);
}
