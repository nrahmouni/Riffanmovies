package com.google.ads.mediation.fyber;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fyber.inneractive.sdk.external.BidTokenProvider;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdSpotManager;
import com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListenerAdapter;
import com.fyber.inneractive.sdk.external.InneractiveAdViewUnitController;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerAdapter;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenUnitController;
import com.fyber.inneractive.sdk.external.InneractiveMediationName;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.OnFyberMarketplaceInitializedListener;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.MediationUtils;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationBannerListener;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbSignalData;
import com.google.android.gms.ads.mediation.rtb.SignalCallbacks;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class FyberMediationAdapter extends RtbAdapter implements MediationBannerAdapter, MediationInterstitialAdapter {
    public static final int ERROR_AD_NOT_READY = 106;
    public static final int ERROR_BANNER_SIZE_MISMATCH = 103;
    public static final int ERROR_CONTEXT_NOT_ACTIVITY_INSTANCE = 107;
    public static final String ERROR_DOMAIN = "com.google.ads.mediation.dtexchange";
    public static final int ERROR_INVALID_SERVER_PARAMETERS = 101;
    public static final int ERROR_WRONG_CONTROLLER_TYPE = 105;
    public static final String KEY_MUTE_VIDEO = "muteVideo";
    public static final String k = "FyberMediationAdapter";
    public static final InneractiveMediationName l = InneractiveMediationName.ADMOB;
    public AdSize a;
    public InneractiveAdSpot b;
    public ViewGroup c;
    public MediationBannerListener d;
    public MediationInterstitialListener e;
    public WeakReference<Activity> f;
    public InneractiveAdSpot g;
    public r2.a h;
    public r2.b i;
    public r2.e j;

    public class a implements OnFyberMarketplaceInitializedListener {
        public final /* synthetic */ MediationAdLoadCallback a;
        public final /* synthetic */ MediationRewardedAdConfiguration b;

        public a(MediationAdLoadCallback mediationAdLoadCallback, MediationRewardedAdConfiguration mediationRewardedAdConfiguration) {
            this.a = mediationAdLoadCallback;
            this.b = mediationRewardedAdConfiguration;
        }

        public void onFyberMarketplaceInitialized(OnFyberMarketplaceInitializedListener.FyberInitStatus fyberInitStatus) {
            if (fyberInitStatus != OnFyberMarketplaceInitializedListener.FyberInitStatus.SUCCESSFULLY) {
                AdError adErrorB = r2.c.b(fyberInitStatus);
                Log.w(FyberMediationAdapter.k, adErrorB.getMessage());
                this.a.onFailure(adErrorB);
            } else {
                FyberMediationAdapter.this.j = new r2.e(this.b, this.a);
                FyberMediationAdapter.this.j.d();
            }
        }
    }

    public class b implements OnFyberMarketplaceInitializedListener {
        public final /* synthetic */ InitializationCompleteCallback a;

        public b(InitializationCompleteCallback initializationCompleteCallback) {
            this.a = initializationCompleteCallback;
        }

        public void onFyberMarketplaceInitialized(OnFyberMarketplaceInitializedListener.FyberInitStatus fyberInitStatus) {
            if (fyberInitStatus == OnFyberMarketplaceInitializedListener.FyberInitStatus.SUCCESSFULLY) {
                this.a.onInitializationSucceeded();
                return;
            }
            AdError adErrorB = r2.c.b(fyberInitStatus);
            Log.w(FyberMediationAdapter.k, adErrorB.getMessage());
            this.a.onInitializationFailed(adErrorB.getMessage());
        }
    }

    public class c implements OnFyberMarketplaceInitializedListener {
        public final /* synthetic */ Bundle a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ AdSize c;
        public final /* synthetic */ Bundle d;

        public c(Bundle bundle, Context context, AdSize adSize, Bundle bundle2) {
            this.a = bundle;
            this.b = context;
            this.c = adSize;
            this.d = bundle2;
        }

        public void onFyberMarketplaceInitialized(OnFyberMarketplaceInitializedListener.FyberInitStatus fyberInitStatus) {
            if (fyberInitStatus != OnFyberMarketplaceInitializedListener.FyberInitStatus.SUCCESSFULLY) {
                AdError adErrorB = r2.c.b(fyberInitStatus);
                Log.w(FyberMediationAdapter.k, adErrorB.getMessage());
                FyberMediationAdapter.this.d.onAdFailedToLoad(FyberMediationAdapter.this, adErrorB);
                return;
            }
            String string = this.a.getString("spotId");
            if (TextUtils.isEmpty(string)) {
                AdError adError = new AdError(FyberMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS, "Cannot render banner ad. Please define a valid spot id on the AdMob UI.", FyberMediationAdapter.ERROR_DOMAIN);
                Log.w(FyberMediationAdapter.k, adError.getMessage());
                FyberMediationAdapter.this.d.onAdFailedToLoad(FyberMediationAdapter.this, adError);
                return;
            }
            FyberMediationAdapter.this.b = InneractiveAdSpotManager.get().createSpot();
            FyberMediationAdapter.this.b.addUnitController(new InneractiveAdViewUnitController());
            FyberMediationAdapter.this.c = new RelativeLayout(this.b);
            FyberMediationAdapter.this.b.setRequestListener(FyberMediationAdapter.this.s());
            FyberMediationAdapter.this.a = this.c;
            r2.c.e(this.d);
            FyberMediationAdapter.this.b.requestAd(new InneractiveAdRequest(string));
        }
    }

    public class d implements InneractiveAdSpot.RequestListener {
        public d() {
        }

        public void onInneractiveSuccessfulAdRequest(InneractiveAdSpot inneractiveAdSpot) {
            if (!(FyberMediationAdapter.this.b.getSelectedUnitController() instanceof InneractiveAdViewUnitController)) {
                AdError adError = new AdError(FyberMediationAdapter.ERROR_WRONG_CONTROLLER_TYPE, String.format("Unexpected controller type. Expected: %s. Actual: %s", InneractiveUnitController.class.getName(), FyberMediationAdapter.this.b.getSelectedUnitController().getClass().getName()), FyberMediationAdapter.ERROR_DOMAIN);
                Log.w(FyberMediationAdapter.k, adError.getMessage());
                FyberMediationAdapter.this.d.onAdFailedToLoad(FyberMediationAdapter.this, adError);
                FyberMediationAdapter.this.b.destroy();
            }
            InneractiveAdViewUnitController inneractiveAdViewUnitController = (InneractiveAdViewUnitController) FyberMediationAdapter.this.b.getSelectedUnitController();
            inneractiveAdViewUnitController.setEventsListener(FyberMediationAdapter.this.r());
            inneractiveAdViewUnitController.bindView(FyberMediationAdapter.this.c);
            Context context = FyberMediationAdapter.this.c.getContext();
            float f = context.getResources().getDisplayMetrics().density;
            int iRound = Math.round(inneractiveAdViewUnitController.getAdContentWidth() / f);
            int iRound2 = Math.round(inneractiveAdViewUnitController.getAdContentHeight() / f);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new AdSize(iRound, iRound2));
            if (MediationUtils.findClosestSize(context, FyberMediationAdapter.this.a, arrayList) != null) {
                FyberMediationAdapter.this.d.onAdLoaded(FyberMediationAdapter.this);
                return;
            }
            AdError adError2 = new AdError(FyberMediationAdapter.ERROR_BANNER_SIZE_MISMATCH, String.format("The loaded ad size did not match the requested ad size. Requested ad size: %dx%d. Loaded ad size: %dx%d.", Integer.valueOf(Math.round(FyberMediationAdapter.this.a.getWidthInPixels(context) / f)), Integer.valueOf(Math.round(FyberMediationAdapter.this.a.getHeightInPixels(context) / f)), Integer.valueOf(iRound), Integer.valueOf(iRound2)), FyberMediationAdapter.ERROR_DOMAIN);
            Log.w(FyberMediationAdapter.k, adError2.getMessage());
            FyberMediationAdapter.this.d.onAdFailedToLoad(FyberMediationAdapter.this, adError2);
        }

        public void onInneractiveFailedAdRequest(InneractiveAdSpot inneractiveAdSpot, InneractiveErrorCode inneractiveErrorCode) {
            AdError adErrorA = r2.c.a(inneractiveErrorCode);
            Log.w(FyberMediationAdapter.k, adErrorA.getMessage());
            FyberMediationAdapter.this.d.onAdFailedToLoad(FyberMediationAdapter.this, adErrorA);
            if (inneractiveAdSpot != null) {
                inneractiveAdSpot.destroy();
            }
        }
    }

    public class e extends InneractiveAdViewEventsListenerAdapter {
        public void onAdImpression(InneractiveAdSpot inneractiveAdSpot) {
        }

        public e() {
        }

        public void onAdClicked(InneractiveAdSpot inneractiveAdSpot) {
            FyberMediationAdapter.this.d.onAdClicked(FyberMediationAdapter.this);
            FyberMediationAdapter.this.d.onAdOpened(FyberMediationAdapter.this);
        }

        public void onAdWillCloseInternalBrowser(InneractiveAdSpot inneractiveAdSpot) {
            FyberMediationAdapter.this.d.onAdClosed(FyberMediationAdapter.this);
        }

        public void onAdWillOpenExternalApp(InneractiveAdSpot inneractiveAdSpot) {
            FyberMediationAdapter.this.d.onAdLeftApplication(FyberMediationAdapter.this);
        }
    }

    public class f implements OnFyberMarketplaceInitializedListener {
        public final /* synthetic */ Bundle a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ Bundle c;

        public f(Bundle bundle, Context context, Bundle bundle2) {
            this.a = bundle;
            this.b = context;
            this.c = bundle2;
        }

        public void onFyberMarketplaceInitialized(OnFyberMarketplaceInitializedListener.FyberInitStatus fyberInitStatus) {
            if (fyberInitStatus != OnFyberMarketplaceInitializedListener.FyberInitStatus.SUCCESSFULLY) {
                AdError adErrorB = r2.c.b(fyberInitStatus);
                Log.w(FyberMediationAdapter.k, adErrorB.getMessage());
                FyberMediationAdapter.this.e.onAdFailedToLoad(FyberMediationAdapter.this, adErrorB);
                return;
            }
            String string = this.a.getString("spotId");
            if (TextUtils.isEmpty(string)) {
                AdError adError = new AdError(FyberMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS, "Cannot render interstitial ad. Please define a valid spot id on the AdMob UI.", FyberMediationAdapter.ERROR_DOMAIN);
                Log.w(FyberMediationAdapter.k, adError.getMessage());
                FyberMediationAdapter.this.e.onAdFailedToLoad(FyberMediationAdapter.this, adError);
                return;
            }
            if (!(this.b instanceof Activity)) {
                AdError adError2 = new AdError(FyberMediationAdapter.ERROR_CONTEXT_NOT_ACTIVITY_INSTANCE, "Cannot request an interstitial ad without an activity context.", FyberMediationAdapter.ERROR_DOMAIN);
                Log.w(FyberMediationAdapter.k, adError2.getMessage());
                if (FyberMediationAdapter.this.e != null) {
                    FyberMediationAdapter.this.e.onAdFailedToLoad(FyberMediationAdapter.this, adError2);
                    return;
                }
                return;
            }
            FyberMediationAdapter.this.f = new WeakReference((Activity) this.b);
            FyberMediationAdapter.this.g = InneractiveAdSpotManager.get().createSpot();
            FyberMediationAdapter.this.g.addUnitController(new InneractiveFullscreenUnitController());
            FyberMediationAdapter.this.g.setRequestListener(FyberMediationAdapter.this.t());
            r2.c.e(this.c);
            FyberMediationAdapter.this.g.requestAd(new InneractiveAdRequest(string));
        }
    }

    public class g implements InneractiveAdSpot.RequestListener {
        public g() {
        }

        public void onInneractiveSuccessfulAdRequest(InneractiveAdSpot inneractiveAdSpot) {
            if (!(FyberMediationAdapter.this.g.getSelectedUnitController() instanceof InneractiveFullscreenUnitController)) {
                AdError adError = new AdError(FyberMediationAdapter.ERROR_WRONG_CONTROLLER_TYPE, String.format("Unexpected controller type. Expected: %s. Actual: %s", InneractiveUnitController.class.getName(), FyberMediationAdapter.this.b.getSelectedUnitController().getClass().getName()), FyberMediationAdapter.ERROR_DOMAIN);
                Log.w(FyberMediationAdapter.k, adError.getMessage());
                FyberMediationAdapter.this.e.onAdFailedToLoad(FyberMediationAdapter.this, adError);
                FyberMediationAdapter.this.g.destroy();
            }
            ((InneractiveFullscreenUnitController) FyberMediationAdapter.this.g.getSelectedUnitController()).setEventsListener(FyberMediationAdapter.this.u());
            FyberMediationAdapter.this.e.onAdLoaded(FyberMediationAdapter.this);
        }

        public void onInneractiveFailedAdRequest(InneractiveAdSpot inneractiveAdSpot, InneractiveErrorCode inneractiveErrorCode) {
            AdError adErrorA = r2.c.a(inneractiveErrorCode);
            Log.w(FyberMediationAdapter.k, adErrorA.getMessage());
            FyberMediationAdapter.this.e.onAdFailedToLoad(FyberMediationAdapter.this, adErrorA);
        }
    }

    public class h extends InneractiveFullscreenAdEventsListenerAdapter {
        public h() {
        }

        public void onAdClicked(InneractiveAdSpot inneractiveAdSpot) {
            FyberMediationAdapter.this.e.onAdClicked(FyberMediationAdapter.this);
        }

        public void onAdDismissed(InneractiveAdSpot inneractiveAdSpot) {
            FyberMediationAdapter.this.e.onAdClosed(FyberMediationAdapter.this);
        }

        public void onAdImpression(InneractiveAdSpot inneractiveAdSpot) {
            FyberMediationAdapter.this.e.onAdOpened(FyberMediationAdapter.this);
        }

        public void onAdWillOpenExternalApp(InneractiveAdSpot inneractiveAdSpot) {
            FyberMediationAdapter.this.e.onAdLeftApplication(FyberMediationAdapter.this);
        }
    }

    public void onPause() {
    }

    public void onResume() {
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    @NonNull
    public View getBannerView() {
        return this.c;
    }

    public void loadRtbBannerAd(@NonNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        r2.a aVar = new r2.a(mediationBannerAdConfiguration, mediationAdLoadCallback);
        this.h = aVar;
        aVar.a();
    }

    public void loadRtbInterstitialAd(@NonNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
        r2.b bVar = new r2.b(mediationInterstitialAdConfiguration, mediationAdLoadCallback);
        this.i = bVar;
        bVar.a();
    }

    public void loadRtbRewardedAd(@NonNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        this.j = new r2.e(mediationRewardedAdConfiguration, mediationAdLoadCallback);
        InneractiveAdManager.setMediationName(l);
        InneractiveAdManager.setMediationVersion(MobileAds.getVersion().toString());
        this.j.c();
    }

    public void onDestroy() {
        InneractiveAdSpot inneractiveAdSpot = this.b;
        if (inneractiveAdSpot != null) {
            inneractiveAdSpot.destroy();
            this.b = null;
        }
        InneractiveAdSpot inneractiveAdSpot2 = this.g;
        if (inneractiveAdSpot2 != null) {
            inneractiveAdSpot2.destroy();
            this.g = null;
        }
        WeakReference<Activity> weakReference = this.f;
        if (weakReference != null) {
            weakReference.clear();
            this.f = null;
        }
    }

    @NonNull
    public final InneractiveAdViewEventsListener r() {
        return new e();
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public void requestBannerAd(@NonNull Context context, @NonNull MediationBannerListener mediationBannerListener, @NonNull Bundle bundle, @NonNull AdSize adSize, @NonNull MediationAdRequest mediationAdRequest, @Nullable Bundle bundle2) {
        this.d = mediationBannerListener;
        String string = bundle.getString("applicationId");
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(ERROR_INVALID_SERVER_PARAMETERS, "App ID is null or empty.", ERROR_DOMAIN);
            Log.w(k, adError.getMessage());
            this.d.onAdFailedToLoad(this, adError);
        } else {
            InneractiveAdManager.setMediationName(l);
            InneractiveAdManager.setMediationVersion(MobileAds.getVersion().toString());
            InneractiveAdManager.initialize(context, string, new c(bundle, context, adSize, bundle2));
        }
    }

    public void requestInterstitialAd(@NonNull Context context, @NonNull MediationInterstitialListener mediationInterstitialListener, @NonNull Bundle bundle, @NonNull MediationAdRequest mediationAdRequest, @Nullable Bundle bundle2) {
        this.e = mediationInterstitialListener;
        String string = bundle.getString("applicationId");
        AdError adError = new AdError(ERROR_INVALID_SERVER_PARAMETERS, "App ID is null or empty.", ERROR_DOMAIN);
        if (TextUtils.isEmpty(string)) {
            Log.w(k, adError.getMessage());
            this.e.onAdFailedToLoad(this, adError);
        } else {
            InneractiveAdManager.setMediationName(l);
            InneractiveAdManager.setMediationVersion(MobileAds.getVersion().toString());
            InneractiveAdManager.initialize(context, string, new f(bundle, context, bundle2));
        }
    }

    @NonNull
    public final InneractiveAdSpot.RequestListener s() {
        return new d();
    }

    public void showInterstitial() {
        WeakReference<Activity> weakReference = this.f;
        Activity activity = weakReference == null ? null : weakReference.get();
        if (activity == null) {
            Log.w(k, "showInterstitial called, but activity reference was lost.");
            this.e.onAdOpened(this);
            this.e.onAdClosed(this);
        } else {
            if (!(this.g.getSelectedUnitController() instanceof InneractiveFullscreenUnitController)) {
                Log.w(k, "showInterstitial called, but wrong spot has been used (should not happen).");
                this.e.onAdOpened(this);
                this.e.onAdClosed(this);
                return;
            }
            InneractiveFullscreenUnitController inneractiveFullscreenUnitController = (InneractiveFullscreenUnitController) this.g.getSelectedUnitController();
            if (this.g.isReady()) {
                inneractiveFullscreenUnitController.show(activity);
                return;
            }
            Log.w(k, "showInterstitial called, but Ad has expired.");
            this.e.onAdOpened(this);
            this.e.onAdClosed(this);
        }
    }

    @NonNull
    public final InneractiveAdSpot.RequestListener t() {
        return new g();
    }

    @NonNull
    public final InneractiveFullscreenAdEventsListener u() {
        return new h();
    }

    public void collectSignals(@NonNull RtbSignalData rtbSignalData, @NonNull SignalCallbacks signalCallbacks) {
        String bidderToken = BidTokenProvider.getBidderToken();
        if (TextUtils.isEmpty(bidderToken)) {
            bidderToken = "";
        }
        signalCallbacks.onSuccess(bidderToken);
    }

    @NonNull
    public VersionInfo getSDKVersionInfo() {
        String strD = r2.c.d();
        String[] strArrSplit = strD.split("\\.");
        if (strArrSplit.length >= 3) {
            return new VersionInfo(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]));
        }
        Log.w(k, String.format("Unexpected SDK version format: %s. Returning 0.0.0 for SDK version.", strD));
        return new VersionInfo(0, 0, 0);
    }

    @NonNull
    public VersionInfo getVersionInfo() {
        String strC = r2.c.c();
        String[] strArrSplit = strC.split("\\.");
        if (strArrSplit.length >= 4) {
            return new VersionInfo(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), (Integer.parseInt(strArrSplit[2]) * 100) + Integer.parseInt(strArrSplit[3]));
        }
        Log.w(k, String.format("Unexpected adapter version format: %s. Returning 0.0.0 for adapter version.", strC));
        return new VersionInfo(0, 0, 0);
    }

    public void initialize(@NonNull Context context, @NonNull InitializationCompleteCallback initializationCompleteCallback, @NonNull List<MediationConfiguration> list) {
        if (r2.f.a().isInitialized()) {
            initializationCompleteCallback.onInitializationSucceeded();
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator<MediationConfiguration> it = list.iterator();
        while (it.hasNext()) {
            String string = it.next().getServerParameters().getString("applicationId");
            if (!TextUtils.isEmpty(string)) {
                hashSet.add(string);
            }
        }
        if (hashSet.isEmpty()) {
            AdError adError = new AdError(ERROR_INVALID_SERVER_PARAMETERS, "DT Exchange SDK requires an appId to be configured on the AdMob UI.", ERROR_DOMAIN);
            Log.w(k, adError.getMessage());
            initializationCompleteCallback.onInitializationFailed(adError.getMessage());
        } else {
            String str = (String) hashSet.iterator().next();
            if (hashSet.size() > 1) {
                Log.w(k, String.format("Multiple '%s' entries found: %s. Using '%s' to initialize the DT Exchange SDK.", "applicationId", hashSet, str));
            }
            InneractiveAdManager.initialize(context, str, new b(initializationCompleteCallback));
        }
    }

    public void loadRewardedAd(@NonNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        String string = mediationRewardedAdConfiguration.getServerParameters().getString("applicationId");
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(ERROR_INVALID_SERVER_PARAMETERS, "App ID is null or empty.", ERROR_DOMAIN);
            Log.w(k, adError.getMessage());
            mediationAdLoadCallback.onFailure(adError);
        } else {
            InneractiveAdManager.setMediationName(l);
            InneractiveAdManager.setMediationVersion(MobileAds.getVersion().toString());
            InneractiveAdManager.initialize(mediationRewardedAdConfiguration.getContext(), string, new a(mediationAdLoadCallback, mediationRewardedAdConfiguration));
        }
    }
}
