package com.google.ads.mediation.unity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationBannerListener;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.services.banners.BannerErrorInfo;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.UnityBannerSize;
import d3.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@Keep
public class UnityBannerAd extends UnityMediationAdapter implements MediationBannerAdapter {
    private String bannerPlacementId;
    private BannerView bannerView;
    private e3.a eventAdapter;
    private String gameId;
    private MediationBannerListener mediationBannerListener;
    private BannerView.IListener unityBannerListener = new a();

    public class a extends BannerView.Listener {
        public a() {
        }

        public final void a(String str, BannerView bannerView) {
            if (bannerView != null) {
                Log.d(UnityMediationAdapter.TAG, String.format(str, bannerView.getPlacementId()));
            }
        }

        public void onBannerClick(BannerView bannerView) {
            a("Unity Ads banner ad was clicked for placement ID: %s", bannerView);
            UnityBannerAd.this.eventAdapter.a(UnityAdsAdapterUtils.AdEvent.CLICKED);
            UnityBannerAd.this.eventAdapter.a(UnityAdsAdapterUtils.AdEvent.OPENED);
        }

        public void onBannerFailedToLoad(BannerView bannerView, BannerErrorInfo bannerErrorInfo) {
            UnityBannerAd.this.sendBannerFailedToLoad(UnityAdsAdapterUtils.j(bannerErrorInfo), bannerErrorInfo.errorMessage);
        }

        public void onBannerLeftApplication(BannerView bannerView) {
            a("Unity Ads banner ad left application for placement ID: %s", bannerView);
            UnityBannerAd.this.eventAdapter.a(UnityAdsAdapterUtils.AdEvent.LEFT_APPLICATION);
        }

        public void onBannerLoaded(BannerView bannerView) {
            a("Unity Ads finished loading banner ad for placement ID: %s", bannerView);
            UnityBannerAd.this.eventAdapter.a(UnityAdsAdapterUtils.AdEvent.LOADED);
        }

        public void onBannerShown(BannerView bannerView) {
            a("Unity Ads banner ad was shown for placement ID: %s", bannerView);
            UnityBannerAd.this.eventAdapter.a(UnityAdsAdapterUtils.AdEvent.IMPRESSION);
        }
    }

    public class b implements IUnityAdsInitializationListener {
        public final /* synthetic */ Activity a;
        public final /* synthetic */ UnityBannerSize b;
        public final /* synthetic */ Context c;

        public void onInitializationComplete() {
            Log.d(UnityMediationAdapter.TAG, String.format("Unity Ads is initialized for game ID '%s' and can now load banner ad with placement ID: %s", UnityBannerAd.this.gameId, UnityBannerAd.this.bannerPlacementId));
            if (UnityBannerAd.this.bannerView == null) {
                UnityBannerAd.this.bannerView = new BannerView(this.a, UnityBannerAd.this.bannerPlacementId, this.b);
            }
            UnityAdsAdapterUtils.l(MobileAds.getRequestConfiguration().getTagForChildDirectedTreatment(), this.c);
            UnityBannerAd.this.bannerView.setListener(UnityBannerAd.this.unityBannerListener);
            UnityBannerAd.this.bannerView.load();
        }

        public void onInitializationFailed(UnityAds.UnityAdsInitializationError unityAdsInitializationError, String str) {
            AdError adErrorC = UnityAdsAdapterUtils.c(unityAdsInitializationError, String.format(UnityMediationBannerAd.ERROR_MSG_INITIALIZATION_FAILED_FOR_GAME_ID, UnityBannerAd.this.gameId, str));
            Log.w(UnityMediationAdapter.TAG, adErrorC.toString());
            if (UnityBannerAd.this.mediationBannerListener != null) {
                UnityBannerAd.this.mediationBannerListener.onAdFailedToLoad(UnityBannerAd.this, adErrorC);
            }
        }

        public b(Activity activity, UnityBannerSize unityBannerSize, Context context) {
            this.a = activity;
            this.b = unityBannerSize;
            this.c = context;
        }
    }

    public void onPause() {
    }

    public void onResume() {
    }

    @NonNull
    public View getBannerView() {
        return this.bannerView;
    }

    public void onDestroy() {
        BannerView bannerView = this.bannerView;
        if (bannerView != null) {
            bannerView.destroy();
        }
        this.bannerView = null;
        this.mediationBannerListener = null;
        this.unityBannerListener = null;
    }

    public void requestBannerAd(@NonNull Context context, @NonNull MediationBannerListener mediationBannerListener, @NonNull Bundle bundle, @NonNull AdSize adSize, @NonNull MediationAdRequest mediationAdRequest, @Nullable Bundle bundle2) {
        this.mediationBannerListener = mediationBannerListener;
        this.eventAdapter = new e3.a(mediationBannerListener, this);
        this.gameId = bundle.getString(UnityMediationAdapter.KEY_GAME_ID);
        String string = bundle.getString(UnityMediationAdapter.KEY_PLACEMENT_ID);
        this.bannerPlacementId = string;
        if (!UnityAdsAdapterUtils.a(this.gameId, string)) {
            sendBannerFailedToLoad(UnityMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS, UnityMediationAdapter.ERROR_MSG_MISSING_PARAMETERS);
            return;
        }
        if (!(context instanceof Activity)) {
            sendBannerFailedToLoad(UnityMediationAdapter.ERROR_CONTEXT_NOT_ACTIVITY, UnityMediationAdapter.ERROR_MSG_NON_ACTIVITY);
            return;
        }
        Activity activity = (Activity) context;
        UnityBannerSize unityBannerSizeK = UnityAdsAdapterUtils.k(context, adSize);
        if (unityBannerSizeK == null) {
            sendBannerFailedToLoad(UnityMediationAdapter.ERROR_BANNER_SIZE_MISMATCH, String.format("There is no matching Unity Ads ad size for Google ad size: %s", adSize));
        } else {
            e.a().b(context, this.gameId, new b(activity, unityBannerSizeK, context));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendBannerFailedToLoad(int i, String str) {
        AdError adErrorB = UnityAdsAdapterUtils.b(i, str);
        Log.w(UnityMediationAdapter.TAG, adErrorB.toString());
        MediationBannerListener mediationBannerListener = this.mediationBannerListener;
        if (mediationBannerListener != null) {
            mediationBannerListener.onAdFailedToLoad(this, adErrorB);
        }
    }
}
