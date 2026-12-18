package com.yk.e;

import aj.c0;
import aj.o;
import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import c.l;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.facebook.ads.AdSettings;
import com.facebook.ads.AudienceNetworkAds;
import com.google.android.gms.ads.MobileAds;
import com.inmobi.sdk.InMobiSdk;
import com.ironsource.mediationsdk.IronSource;
import com.mbridge.msdk.out.MBridgeSDKFactory;
import com.mbridge.msdk.out.SDKInitStatusListener;
import com.mbridge.msdk.system.MBridgeSDKImpl;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.UnityAds;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleError;
import com.yk.e.inf.IComCallback;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;
import com.yk.e.util.UsLocalSaveHelper;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.BigoAdSdk;
import sg.bigo.ads.api.AdConfig;

/* JADX INFO: compiled from: ThirdPartySDK.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ILil {
    public static boolean I1I;
    public static boolean IL1Iii;
    public static boolean ILil;
    public static boolean Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean f0IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static HashMap f1IiL = new HashMap();

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final ArrayList f2L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static long f3iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean f4lLi1LL;

    /* JADX INFO: compiled from: ThirdPartySDK.java */
    public class I1I implements SDKInitStatusListener {
        public final /* synthetic */ IComCallback IL1Iii;

        public I1I(IComCallback iComCallback) {
            this.IL1Iii = iComCallback;
        }

        public final void onInitFail(String str) {
            AdLog.e("Mintegral SDK is initStatusInitFail, " + str);
            IComCallback iComCallback = this.IL1Iii;
            if (iComCallback != null) {
                iComCallback.onFailed(-1, str);
            }
        }

        public final void onInitSuccess() {
            AdLog.i("Mintegral SDK is initialized");
            ILil.I1I = true;
            IComCallback iComCallback = this.IL1Iii;
            if (iComCallback != null) {
                iComCallback.onSuccess();
            }
        }
    }

    /* JADX INFO: compiled from: ThirdPartySDK.java */
    public class IL1Iii implements IUnityAdsInitializationListener {
        public final /* synthetic */ IUnityAdsInitializationListener IL1Iii;

        public final void onInitializationComplete() {
            ILil.IL1Iii = true;
            AdLog.i("unityAd init success");
            IUnityAdsInitializationListener iUnityAdsInitializationListener = this.IL1Iii;
            if (iUnityAdsInitializationListener != null) {
                iUnityAdsInitializationListener.onInitializationComplete();
            }
        }

        public IL1Iii(IUnityAdsInitializationListener iUnityAdsInitializationListener) {
            this.IL1Iii = iUnityAdsInitializationListener;
        }

        public final void onInitializationFailed(UnityAds.UnityAdsInitializationError unityAdsInitializationError, String str) {
            AdLog.e("unityAd init failed " + str);
            IUnityAdsInitializationListener iUnityAdsInitializationListener = this.IL1Iii;
            if (iUnityAdsInitializationListener != null) {
                iUnityAdsInitializationListener.onInitializationFailed(unityAdsInitializationError, str);
            }
        }
    }

    /* JADX INFO: renamed from: com.yk.e.ILil$ILil, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ThirdPartySDK.java */
    public class C0000ILil implements InitializationListener {
        public final /* synthetic */ InitializationListener IL1Iii;

        public C0000ILil(InitializationListener initializationListener) {
            this.IL1Iii = initializationListener;
        }

        public final void onError(@NonNull VungleError vungleError) {
            StringBuilder sbIL1Iii = com.yk.e.I1I.IL1Iii("Vungle init failed, InitCallback - onError: ");
            sbIL1Iii.append(vungleError.getLocalizedMessage());
            AdLog.e(sbIL1Iii.toString());
            InitializationListener initializationListener = this.IL1Iii;
            if (initializationListener != null) {
                initializationListener.onError(vungleError);
            }
        }

        public final void onSuccess() {
            AdLog.i("Vungle init success");
            InitializationListener initializationListener = this.IL1Iii;
            if (initializationListener != null) {
                initializationListener.onSuccess();
            }
        }
    }

    /* JADX INFO: renamed from: com.yk.e.ILil$I丨L, reason: invalid class name */
    /* JADX INFO: compiled from: ThirdPartySDK.java */
    public class IL implements AudienceNetworkAds.InitListener {
        public final /* synthetic */ IComCallback IL1Iii;

        public IL(IComCallback iComCallback) {
            this.IL1Iii = iComCallback;
        }

        public final void onInitialized(AudienceNetworkAds.InitResult initResult) {
            StringBuilder sbIL1Iii = com.yk.e.I1I.IL1Iii("Facebook init: ");
            sbIL1Iii.append(initResult.getMessage());
            AdLog.i(sbIL1Iii.toString());
            IComCallback iComCallback = this.IL1Iii;
            if (iComCallback != null) {
                iComCallback.onSuccess();
            }
        }
    }

    public static void IL1Iii(Context context, PAGSdk.PAGInitCallback pAGInitCallback, String str) {
        if (!PAGSdk.isInitSuccess()) {
            new Thread(new com.yk.e.IL1Iii(context, pAGInitCallback, str)).start();
        } else {
            AdLog.i("pangle has success");
            pAGInitCallback.success();
        }
    }

    public static void ILil(Context context, IComCallback iComCallback) {
        if (o.d == null) {
            synchronized (o.class) {
                if (o.d == null) {
                    o.d = new o();
                }
            }
        }
        o.d.e(context, iComCallback);
    }

    static {
        ArrayList arrayList = new ArrayList();
        f2L11I = arrayList;
        arrayList.add("applovin");
        arrayList.add("admob");
    }

    public static void I1I(Context context, IComCallback iComCallback) {
        try {
            if (AudienceNetworkAds.isInitialized(context)) {
                AdLog.i("Facebook has init success");
                iComCallback.onSuccess();
            } else {
                if (Constant.debugFlag) {
                    AdSettings.turnOnSDKDebugger(context);
                }
                AudienceNetworkAds.buildInitSettings(context).withInitListener(new IL(iComCallback)).initialize();
            }
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
            iComCallback.onFailed(-1, e2.getMessage());
        }
    }

    public static void IL1Iii(Context context, String str, IUnityAdsInitializationListener iUnityAdsInitializationListener) {
        if (IL1Iii) {
            AdLog.i("unityAd has success");
            iUnityAdsInitializationListener.onInitializationComplete();
        } else {
            UnityAds.initialize(context, str, false, new IL1Iii(iUnityAdsInitializationListener));
        }
    }

    public static void ILil(Context context, String str, IComCallback iComCallback) {
        try {
            if (!Ilil) {
                IronSource.init(context, str, new IronSource.AD_UNIT[]{IronSource.AD_UNIT.INTERSTITIAL});
                Ilil = true;
            }
            AdLog.i("IronSource initialized");
            iComCallback.onSuccess();
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
            iComCallback.onFailed(-1, e2.getMessage());
        }
    }

    public static void IL1Iii(Context context, String str, InitializationListener initializationListener) {
        if (VungleAds.isInitialized()) {
            AdLog.i("Vungle has success");
            initializationListener.onSuccess();
        } else {
            VungleAds.init(context, str, new C0000ILil(initializationListener));
        }
    }

    public static void IL1Iii(Context context, IComCallback iComCallback) {
        if (UsLocalSaveHelper.getInstance().isStartCmp()) {
            c0.e().l(context, iComCallback);
            return;
        }
        try {
            if (ILil) {
                AdLog.i("Admob has success");
                iComCallback.onSuccess();
            } else {
                MobileAds.initialize(context, new I丨L(System.currentTimeMillis(), iComCallback));
            }
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
            iComCallback.onFailed(-1, e2.getMessage());
        }
    }

    public static void IL1Iii(Context context, String str, String str2, IComCallback iComCallback) {
        if (I1I) {
            AdLog.i("Mintegral has init success");
            iComCallback.onSuccess();
        } else {
            MBridgeSDKImpl mBridgeSDK = MBridgeSDKFactory.getMBridgeSDK();
            mBridgeSDK.init(mBridgeSDK.getMBConfigurationMap(str, str2), context, new I1I(iComCallback));
        }
    }

    public static void IL1Iii(Context context, String str, IComCallback iComCallback) {
        try {
            if (f0IL) {
                AdLog.i("Bigo has init success");
                iComCallback.onSuccess();
            } else {
                BigoAdSdk.initialize(context, new AdConfig.Builder().setAppId(str).setDebug(Constant.debugFlag).build(), new l丨Li1LL(iComCallback));
            }
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
            iComCallback.onFailed(-1, e2.getMessage());
        }
    }

    public static void IL1Iii(Context context, String str, l lVar) {
        try {
            if (!f4lLi1LL) {
                IronSource.init(context, str, new IronSource.AD_UNIT[]{IronSource.AD_UNIT.REWARDED_VIDEO});
                f4lLi1LL = true;
            }
            AdLog.i("IronSource initialized");
            lVar.onSuccess();
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
            lVar.onFailed(-1, e2.getMessage());
        }
    }

    public static void IL1Iii(Activity activity, String str, String str2, IComCallback iComCallback) {
        try {
            if (InMobiSdk.isSDKInitialized()) {
                AdLog.i("Inmobi has init success");
                iComCallback.onSuccess();
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("gdpr_consent_available", true);
                jSONObject.put("gdpr", "0");
                jSONObject.put("gdpr_consent", str2);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            if (Constant.debugFlag) {
                InMobiSdk.setLogLevel(InMobiSdk.LogLevel.DEBUG);
            }
            InMobiSdk.init(activity, str, jSONObject, new iI丨LLL1(iComCallback));
        } catch (Exception e3) {
            AdLog.e(e3.getMessage(), e3);
            iComCallback.onFailed(-1, e3.getMessage());
        }
    }

    public static long IL1Iii(String str) {
        try {
            Long l = (Long) f1IiL.get(str);
            if (l != null) {
                return l.longValue();
            }
            return 0L;
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
            return 0L;
        }
    }
}
