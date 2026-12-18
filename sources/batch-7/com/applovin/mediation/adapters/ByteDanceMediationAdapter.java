package com.applovin.mediation.adapters;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import com.applovin.mediation.adapter.MaxSignalProvider;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest;
import com.bytedance.sdk.openadsdk.api.init.BiddingTokenCallback;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ByteDanceMediationAdapter extends MediationAdapterBase implements MaxSignalProvider, MaxInterstitialAdapter, MaxRewardedAdapter, MaxAdViewAdapter {
    private static final int ABNORMAL_MATERIAL_DATA_ERROR = 104;
    private static final int ADSLOT_EMPTY = 40004;
    private static final int ADSLOT_ID_ERROR = 40006;
    private static final int ADSLOT_SIZE_EMPTY = 40005;
    private static final int AD_DATA_ERROR = -4;
    private static final int APP_EMPTY = 40002;
    private static final int BANNER_AD_LOAD_IMAGE_ERROR = -5;
    private static final int CONTENT_TYPE = 40000;
    private static final int DEFAULT_IMAGE_TASK_TIMEOUT_SECONDS = 10;
    private static final int ERROR_ACCESS_METHOD_API_SDK = 40017;
    private static final int ERROR_ACCESS_METHOD_PASS = 40012;
    private static final int ERROR_ADTYPE_DIFFER = 40019;
    private static final int ERROR_AD_TYPE = 40011;
    private static final int ERROR_APK_SIGN_CHECK_ERROR = 40021;
    private static final int ERROR_CODE_ADCOUNT_ERROR = 40007;
    private static final int ERROR_CODE_CLICK_EVENT_ERROR = 60002;
    private static final int ERROR_IMAGE_SIZE = 40008;
    private static final int ERROR_MEDIA_ID = 40009;
    private static final int ERROR_MEDIA_TYPE = 40010;
    private static final int ERROR_NEW_REGISTER_LIMIT = 40020;
    private static final int ERROR_ORIGIN_AD_ERROR = 40022;
    private static final int ERROR_PACKAGE_NAME = 40018;
    private static final int ERROR_REDIRECT = 40014;
    private static final int ERROR_REQUEST_INVALID = 40015;
    private static final int ERROR_SLOT_ID_APP_ID_DIFFER = 40016;
    private static final int ERROR_SPLASH_AD_TYPE = 40013;
    private static final int ERROR_TEMPLATE_METHODS = 40029;
    private static final int ERROR_UNION_OS_ERROR = 40023;
    private static final int ERROR_UNION_SDK_NOT_INSTALLED = 40025;
    private static final int ERROR_UNION_SDK_TOO_OLD = 40024;
    private static final int ERROR_VERIFY_REWARD = 60007;
    private static final int FAIL_PARSE_RENDERING_RESULT_DATA_ERROR = 101;
    private static final int FREQUENT_CALL_ERROR = -8;
    private static final int INSERT_AD_LOAD_IMAGE_ERROR = -6;
    private static final int INVALID_MAIN_TEMPLATE_ERROR = 102;
    private static final int INVALID_TEMPLATE_DIFFERENCE_ERROR = 103;
    private static final String MAX_EXCHANGE_ID = "105";
    private static final int NET_ERROR = -2;
    private static final int NO_AD = 20001;
    private static final int NO_AD_PARSE = -3;
    private static final int OK = 20000;
    private static final int PARSE_FAIL = -1;
    private static final int RENDERING_ERROR = 106;
    private static final int RENDERING_TIMEOUT_ERROR = 107;
    private static final int REQUEST_BODY_ERROR = -9;
    private static final int REQUEST_PB_ERROR = 40001;
    private static final int ROR_CODE_SHOW_EVENT_ERROR = 60001;
    private static final int SPLASH_AD_LOAD_IMAGE_ERROR = -7;
    private static final int SPLASH_CACHE_EXPIRED_ERROR = -11;
    private static final int SPLASH_CACHE_PARSE_ERROR = -10;
    private static final int SPLASH_NOT_HAVE_CACHE_ERROR = -12;
    private static final int SYS_ERROR = 50001;
    private static final int TEMPLATE_DATA_PARSING_ERROR = 105;
    private static final int WAP_EMPTY = 40003;
    private static MaxAdapter.InitializationStatus status;
    private PAGBannerAd adViewAd;
    private PAGAppOpenAd appOpenAd;
    private AppOpenAdListener appOpenAdListener;
    private PAGInterstitialAd interstitialAd;
    private InterstitialAdListener interstitialAdListener;
    private PAGNativeAd nativeAd;
    private NativeAdListener nativeAdListener;
    private PAGRewardedAd rewardedAd;
    private RewardedAdListener rewardedAdListener;
    private static final AtomicBoolean initialized = new AtomicBoolean();
    private static final ExecutorService executor = Executors.newCachedThreadPool();

    public class AdViewListener implements PAGBannerAdLoadListener, PAGBannerAdInteractionListener {
        private final MaxAdFormat adFormat;
        private final String codeId;
        private final MaxAdViewAdapterListener listener;

        public AdViewListener(String str, MaxAdFormat maxAdFormat, MaxAdViewAdapterListener maxAdViewAdapterListener) {
            this.codeId = str;
            this.adFormat = maxAdFormat;
            this.listener = maxAdViewAdapterListener;
        }

        public void onAdClicked() {
            ByteDanceMediationAdapter.this.log(this.adFormat.getLabel() + " ad clicked: " + this.codeId);
            this.listener.onAdViewAdClicked();
        }

        public void onAdDismissed() {
            ByteDanceMediationAdapter.this.log(this.adFormat.getLabel() + " ad hidden: " + this.codeId);
            this.listener.onAdViewAdHidden();
        }

        public void onAdLoaded(PAGBannerAd pAGBannerAd) {
            if (pAGBannerAd == null) {
                ByteDanceMediationAdapter.this.log(this.adFormat.getLabel() + " ad(" + this.codeId + ") NO FILL'd");
                this.listener.onAdViewAdLoadFailed(MaxAdapterError.NO_FILL);
                return;
            }
            ByteDanceMediationAdapter.this.log(this.adFormat.getLabel() + " ad (" + this.codeId + ") loaded");
            ByteDanceMediationAdapter.this.adViewAd = pAGBannerAd;
            Bundle bundle = new Bundle(2);
            PAGBannerSize bannerSize = ByteDanceMediationAdapter.this.adViewAd.getBannerSize();
            bundle.putInt("ad_width", bannerSize.getWidth());
            bundle.putInt("ad_height", bannerSize.getHeight());
            ByteDanceMediationAdapter.this.adViewAd.setAdInteractionListener(this);
            this.listener.onAdViewAdLoaded(pAGBannerAd.getBannerView(), bundle);
        }

        public void onAdShowed() {
            ByteDanceMediationAdapter.this.log(this.adFormat.getLabel() + " ad displayed: " + this.codeId);
            this.listener.onAdViewAdDisplayed();
        }

        public void onError(int i, String str) {
            MaxAdapterError maxError = ByteDanceMediationAdapter.toMaxError(i, str);
            ByteDanceMediationAdapter.this.log(this.adFormat.getLabel() + " ad (" + this.codeId + ") failed to load with error: " + maxError);
            this.listener.onAdViewAdLoadFailed(maxError);
        }
    }

    public class AppOpenAdListener implements PAGAppOpenAdLoadListener, PAGAppOpenAdInteractionListener {
        private final String codeId;
        private final MaxAppOpenAdapterListener listener;

        public AppOpenAdListener(String str, MaxAppOpenAdapterListener maxAppOpenAdapterListener) {
            this.codeId = str;
            this.listener = maxAppOpenAdapterListener;
        }

        public void onAdClicked() {
            ByteDanceMediationAdapter.this.log("App open ad clicked: " + this.codeId);
            this.listener.onAppOpenAdClicked();
        }

        public void onAdDismissed() {
            ByteDanceMediationAdapter.this.log("App open ad hidden: " + this.codeId);
            this.listener.onAppOpenAdHidden();
        }

        public void onAdLoaded(PAGAppOpenAd pAGAppOpenAd) {
            if (pAGAppOpenAd == null) {
                ByteDanceMediationAdapter.this.log("App open ad(" + this.codeId + ") NO FILL'd");
                this.listener.onAppOpenAdLoadFailed(MaxAdapterError.NO_FILL);
                return;
            }
            ByteDanceMediationAdapter.this.log("App open ad loaded: " + this.codeId);
            ByteDanceMediationAdapter.this.appOpenAd = pAGAppOpenAd;
            this.listener.onAppOpenAdLoaded();
        }

        public void onAdShowed() {
            ByteDanceMediationAdapter.this.log("App open ad displayed: " + this.codeId);
            this.listener.onAppOpenAdDisplayed();
        }

        public void onError(int i, String str) {
            MaxAdapterError maxError = ByteDanceMediationAdapter.toMaxError(i, str);
            ByteDanceMediationAdapter.this.log("App open ad (" + this.codeId + ") failed to load with error: " + maxError);
            this.listener.onAppOpenAdLoadFailed(maxError);
        }
    }

    public class InterstitialAdListener implements PAGInterstitialAdLoadListener, PAGInterstitialAdInteractionListener {
        private final String codeId;
        private final MaxInterstitialAdapterListener listener;

        public InterstitialAdListener(String str, MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
            this.codeId = str;
            this.listener = maxInterstitialAdapterListener;
        }

        public void onAdClicked() {
            ByteDanceMediationAdapter.this.log("Interstitial ad clicked: " + this.codeId);
            this.listener.onInterstitialAdClicked();
        }

        public void onAdDismissed() {
            ByteDanceMediationAdapter.this.log("Interstitial ad hidden: " + this.codeId);
            this.listener.onInterstitialAdHidden();
        }

        public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
            if (pAGInterstitialAd == null) {
                ByteDanceMediationAdapter.this.log("Interstitial ad(" + this.codeId + ") NO FILL'd");
                this.listener.onInterstitialAdLoadFailed(MaxAdapterError.NO_FILL);
                return;
            }
            ByteDanceMediationAdapter.this.log("Interstitial ad loaded: " + this.codeId);
            ByteDanceMediationAdapter.this.interstitialAd = pAGInterstitialAd;
            this.listener.onInterstitialAdLoaded();
        }

        public void onAdShowed() {
            ByteDanceMediationAdapter.this.log("Interstitial ad displayed: " + this.codeId);
            this.listener.onInterstitialAdDisplayed();
        }

        public void onError(int i, String str) {
            MaxAdapterError maxError = ByteDanceMediationAdapter.toMaxError(i, str);
            ByteDanceMediationAdapter.this.log("Interstitial ad (" + this.codeId + ") failed to load with error: " + maxError);
            this.listener.onInterstitialAdLoadFailed(maxError);
        }
    }

    public class MaxByteDanceNativeAd extends MaxNativeAd {
        public MaxByteDanceNativeAd(MaxNativeAd.Builder builder) {
            super(builder);
        }

        public boolean prepareForInteraction(List<View> list, ViewGroup viewGroup) {
            PAGNativeAd pAGNativeAd = ByteDanceMediationAdapter.this.nativeAd;
            if (pAGNativeAd == null) {
                ByteDanceMediationAdapter.this.e("Failed to register native ad view for interaction. Native ad is null");
                return false;
            }
            ByteDanceMediationAdapter.this.d("Preparing views for interaction: " + list + " with container: " + viewGroup);
            pAGNativeAd.registerViewForInteraction(viewGroup, list, null, null, ByteDanceMediationAdapter.this.nativeAdListener);
            return true;
        }
    }

    public class NativeAdListener implements PAGNativeAdLoadListener, PAGNativeAdInteractionListener, PAGVideoAdListener {
        public final String codeId;
        public final Context context;
        public final MaxNativeAdAdapterListener listener;
        public final Bundle serverParameters;

        public NativeAdListener(MaxAdapterResponseParameters maxAdapterResponseParameters, Context context, MaxNativeAdAdapterListener maxNativeAdAdapterListener) {
            this.codeId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
            this.serverParameters = maxAdapterResponseParameters.getServerParameters();
            this.context = context;
            this.listener = maxNativeAdAdapterListener;
        }

        public void onAdClicked() {
            ByteDanceMediationAdapter.this.log("Native ad clicked: " + this.codeId);
            this.listener.onNativeAdClicked();
        }

        public void onAdDismissed() {
            ByteDanceMediationAdapter.this.log("Native ad hidden: " + this.codeId);
        }

        public void onAdLoaded(PAGNativeAd pAGNativeAd) {
            if (pAGNativeAd == null) {
                ByteDanceMediationAdapter.this.log("Native ad(" + this.codeId + ") NO FILL'd");
                this.listener.onNativeAdLoadFailed(MaxAdapterError.NO_FILL);
                return;
            }
            ByteDanceMediationAdapter.this.log("Native ad loaded: " + this.codeId + ". Preparing assets...");
            final PAGNativeAdData nativeAdData = pAGNativeAd.getNativeAdData();
            ByteDanceMediationAdapter.this.nativeAd = pAGNativeAd;
            if (!AppLovinSdkUtils.isValidString(BundleUtils.getString("template", "", this.serverParameters)) || !TextUtils.isEmpty(nativeAdData.getTitle())) {
                ByteDanceMediationAdapter.this.getCachingExecutorService().execute(new Runnable() { // from class: com.applovin.mediation.adapters.ByteDanceMediationAdapter.NativeAdListener.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Future futureCreateDrawableFuture;
                        Drawable drawable;
                        if (nativeAdData.getIcon() == null || !StringUtils.isValidString(nativeAdData.getIcon().getImageUrl())) {
                            futureCreateDrawableFuture = null;
                        } else {
                            String imageUrl = nativeAdData.getIcon().getImageUrl();
                            ByteDanceMediationAdapter.this.log("Adding native ad icon (" + imageUrl + ") to queue to be fetched");
                            NativeAdListener nativeAdListener = NativeAdListener.this;
                            futureCreateDrawableFuture = ByteDanceMediationAdapter.this.createDrawableFuture(imageUrl, nativeAdListener.context.getResources());
                        }
                        int i = BundleUtils.getInt("image_task_timeout_seconds", 10, NativeAdListener.this.serverParameters);
                        if (futureCreateDrawableFuture != null) {
                            try {
                                drawable = (Drawable) futureCreateDrawableFuture.get(i, TimeUnit.SECONDS);
                            } catch (Throwable th) {
                                ByteDanceMediationAdapter.this.e("Image fetching tasks failed", th);
                                drawable = null;
                            }
                        } else {
                            drawable = null;
                        }
                        final MaxNativeAd.MaxNativeAdImage maxNativeAdImage = drawable != null ? new MaxNativeAd.MaxNativeAdImage(drawable) : null;
                        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.mediation.adapters.ByteDanceMediationAdapter.NativeAdListener.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ByteDanceMediationAdapter.this.log("Creating native ad with assets");
                                MaxByteDanceNativeAd maxByteDanceNativeAd = ByteDanceMediationAdapter.this.new MaxByteDanceNativeAd(new MaxNativeAd.Builder().setAdFormat(MaxAdFormat.NATIVE).setTitle(nativeAdData.getTitle()).setBody(nativeAdData.getDescription()).setCallToAction(nativeAdData.getButtonText()).setIcon(maxNativeAdImage).setOptionsView(nativeAdData.getAdLogoView()).setMediaView(nativeAdData.getMediaView()));
                                ByteDanceMediationAdapter.this.log("Native ad fully loaded: " + NativeAdListener.this.codeId);
                                NativeAdListener.this.listener.onNativeAdLoaded(maxByteDanceNativeAd, null);
                            }
                        });
                    }
                });
                return;
            }
            ByteDanceMediationAdapter.this.e("Native ad (" + pAGNativeAd + ") does not have required assets.");
            this.listener.onNativeAdLoadFailed(MaxAdapterError.MISSING_REQUIRED_NATIVE_AD_ASSETS);
        }

        public void onAdShowed() {
            ByteDanceMediationAdapter.this.log("Native ad displayed: " + this.codeId);
            this.listener.onNativeAdDisplayed(null);
        }

        public void onVideoAdComplete() {
            ByteDanceMediationAdapter.this.log("Native ad video completed");
        }

        public void onVideoAdPaused() {
            ByteDanceMediationAdapter.this.log("Native ad video paused");
        }

        public void onVideoAdPlay() {
            ByteDanceMediationAdapter.this.log("Native ad video started playing");
        }

        public void onVideoError() {
            ByteDanceMediationAdapter.this.log("Native ad video error");
        }

        public void onError(int i, String str) {
            MaxAdapterError maxError = ByteDanceMediationAdapter.toMaxError(i, str);
            ByteDanceMediationAdapter.this.log("Native ad (" + this.codeId + ") failed to load with error: " + maxError);
            this.listener.onNativeAdLoadFailed(maxError);
        }
    }

    public class NativeAdViewListener implements PAGNativeAdLoadListener, PAGNativeAdInteractionListener, PAGVideoAdListener {
        public final WeakReference<Activity> activityRef;
        public final MaxAdFormat adFormat;
        public final String codeId;
        public final MaxAdViewAdapterListener listener;
        public final Bundle serverParameters;

        public NativeAdViewListener(MaxAdapterResponseParameters maxAdapterResponseParameters, @Nullable MaxAdFormat maxAdFormat, Activity activity, MaxAdViewAdapterListener maxAdViewAdapterListener) {
            this.codeId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
            this.serverParameters = maxAdapterResponseParameters.getServerParameters();
            this.adFormat = maxAdFormat;
            this.activityRef = new WeakReference<>(activity);
            this.listener = maxAdViewAdapterListener;
        }

        public void onAdClicked() {
            ByteDanceMediationAdapter.this.log("Native " + this.adFormat.getLabel() + " ad clicked: " + this.codeId);
            this.listener.onAdViewAdClicked();
        }

        public void onAdDismissed() {
            ByteDanceMediationAdapter.this.log("Native " + this.adFormat.getLabel() + " ad hidden: " + this.codeId);
            this.listener.onAdViewAdHidden();
        }

        public void onAdLoaded(final PAGNativeAd pAGNativeAd) {
            if (pAGNativeAd == null) {
                ByteDanceMediationAdapter.this.log("Native " + this.adFormat.getLabel() + "ad(" + this.codeId + ") NO FILL'd");
                this.listener.onAdViewAdLoadFailed(MaxAdapterError.NO_FILL);
                return;
            }
            ByteDanceMediationAdapter.this.log("Native " + this.adFormat.getLabel() + " ad loaded: " + this.codeId + ". Preparing assets...");
            final PAGNativeAdData nativeAdData = pAGNativeAd.getNativeAdData();
            ExecutorService cachingExecutorService = ByteDanceMediationAdapter.this.getCachingExecutorService();
            final Context context = ByteDanceMediationAdapter.this.getContext(this.activityRef.get());
            cachingExecutorService.execute(new Runnable() { // from class: com.applovin.mediation.adapters.ByteDanceMediationAdapter.NativeAdViewListener.1
                @Override // java.lang.Runnable
                public void run() {
                    Future futureCreateDrawableFuture;
                    Drawable drawable;
                    Resources resources = context.getResources();
                    if (nativeAdData.getIcon() == null || !StringUtils.isValidString(nativeAdData.getIcon().getImageUrl())) {
                        futureCreateDrawableFuture = null;
                    } else {
                        String imageUrl = nativeAdData.getIcon().getImageUrl();
                        ByteDanceMediationAdapter.this.log("Adding native ad icon (" + imageUrl + ") to queue to be fetched");
                        futureCreateDrawableFuture = ByteDanceMediationAdapter.this.createDrawableFuture(imageUrl, resources);
                    }
                    int i = BundleUtils.getInt("image_task_timeout_seconds", 10, NativeAdViewListener.this.serverParameters);
                    if (futureCreateDrawableFuture != null) {
                        try {
                            drawable = (Drawable) futureCreateDrawableFuture.get(i, TimeUnit.SECONDS);
                        } catch (Throwable th) {
                            ByteDanceMediationAdapter.this.e("Image fetching tasks failed", th);
                            drawable = null;
                        }
                    } else {
                        drawable = null;
                    }
                    final MaxNativeAd.MaxNativeAdImage maxNativeAdImage = drawable != null ? new MaxNativeAd.MaxNativeAdImage(drawable) : null;
                    AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.mediation.adapters.ByteDanceMediationAdapter.NativeAdViewListener.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ByteDanceMediationAdapter.this.log("Creating native ad with assets");
                            MaxNativeAd maxNativeAdBuild = new MaxNativeAd.Builder().setAdFormat(NativeAdViewListener.this.adFormat).setTitle(nativeAdData.getTitle()).setBody(nativeAdData.getDescription()).setCallToAction(nativeAdData.getButtonText()).setIcon(maxNativeAdImage).setOptionsView(nativeAdData.getAdLogoView()).setMediaView(nativeAdData.getMediaView()).build();
                            MaxNativeAdView maxNativeAdView = new MaxNativeAdView(maxNativeAdBuild, BundleUtils.getString("template", "", NativeAdViewListener.this.serverParameters), context);
                            ArrayList arrayList = new ArrayList(4);
                            if (AppLovinSdkUtils.isValidString(maxNativeAdBuild.getTitle()) && maxNativeAdView.getTitleTextView() != null) {
                                arrayList.add(maxNativeAdView.getTitleTextView());
                            }
                            if (AppLovinSdkUtils.isValidString(maxNativeAdBuild.getBody()) && maxNativeAdView.getBodyTextView() != null) {
                                arrayList.add(maxNativeAdView.getBodyTextView());
                            }
                            if (maxNativeAdBuild.getIcon() != null && maxNativeAdView.getIconImageView() != null) {
                                arrayList.add(maxNativeAdView.getIconImageView());
                            }
                            ViewGroup mediaContentViewGroup = maxNativeAdView.getMediaContentViewGroup();
                            if (maxNativeAdBuild.getMediaView() != null && mediaContentViewGroup != null) {
                                arrayList.add(mediaContentViewGroup);
                            }
                            ArrayList arrayList2 = new ArrayList();
                            if (AppLovinSdkUtils.isValidString(maxNativeAdBuild.getCallToAction()) && maxNativeAdView.getCallToActionButton() != null) {
                                arrayList2.add(maxNativeAdView.getCallToActionButton());
                            }
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            pAGNativeAd.registerViewForInteraction(maxNativeAdView, arrayList, arrayList2, null, NativeAdViewListener.this);
                            ByteDanceMediationAdapter.this.log("Native " + NativeAdViewListener.this.adFormat.getLabel() + " ad fully loaded: " + NativeAdViewListener.this.codeId);
                            NativeAdViewListener.this.listener.onAdViewAdLoaded(maxNativeAdView);
                        }
                    });
                }
            });
        }

        public void onAdShowed() {
            ByteDanceMediationAdapter.this.log("Native " + this.adFormat.getLabel() + " ad displayed: " + this.codeId);
            this.listener.onAdViewAdDisplayed();
        }

        public void onVideoAdComplete() {
            ByteDanceMediationAdapter.this.log("Native " + this.adFormat.getLabel() + " ad video completed");
        }

        public void onVideoAdPaused() {
            ByteDanceMediationAdapter.this.log("Native " + this.adFormat.getLabel() + " ad video paused");
        }

        public void onVideoAdPlay() {
            ByteDanceMediationAdapter.this.log("Native " + this.adFormat.getLabel() + " ad video loaded");
        }

        public void onVideoError() {
            ByteDanceMediationAdapter.this.log("Native " + this.adFormat.getLabel() + " ad video error");
        }

        public void onError(int i, String str) {
            MaxAdapterError maxError = ByteDanceMediationAdapter.toMaxError(i, str);
            ByteDanceMediationAdapter.this.log("Native " + this.adFormat.getLabel() + " ad (" + this.codeId + ") failed to load with error: " + maxError);
            this.listener.onAdViewAdLoadFailed(maxError);
        }
    }

    public class RewardedAdListener implements PAGRewardedAdLoadListener, PAGRewardedAdInteractionListener {
        private final String codeId;
        private boolean hasGrantedReward;
        private final MaxRewardedAdapterListener listener;

        public RewardedAdListener(String str, MaxRewardedAdapterListener maxRewardedAdapterListener) {
            this.codeId = str;
            this.listener = maxRewardedAdapterListener;
        }

        public void onAdClicked() {
            ByteDanceMediationAdapter.this.log("Rewarded ad clicked: " + this.codeId);
            this.listener.onRewardedAdClicked();
        }

        public void onAdDismissed() {
            ByteDanceMediationAdapter.this.log("Rewarded ad hidden: " + this.codeId);
            if (this.hasGrantedReward || ByteDanceMediationAdapter.this.shouldAlwaysRewardUser()) {
                MaxReward reward = ByteDanceMediationAdapter.this.getReward();
                ByteDanceMediationAdapter.this.log("Rewarded user with reward: " + reward);
                this.listener.onUserRewarded(reward);
            }
            this.listener.onRewardedAdHidden();
        }

        public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
            if (pAGRewardedAd == null) {
                ByteDanceMediationAdapter.this.log("Rewarded ad(" + this.codeId + ") NO FILL'd");
                this.listener.onRewardedAdLoadFailed(MaxAdapterError.NO_FILL);
                return;
            }
            ByteDanceMediationAdapter.this.log("Rewarded ad loaded: " + this.codeId);
            ByteDanceMediationAdapter.this.rewardedAd = pAGRewardedAd;
            this.listener.onRewardedAdLoaded();
        }

        public void onAdShowed() {
            ByteDanceMediationAdapter.this.log("Rewarded ad displayed: " + this.codeId);
            this.listener.onRewardedAdDisplayed();
        }

        public void onUserEarnedReward(PAGRewardItem pAGRewardItem) {
            ByteDanceMediationAdapter.this.log("Rewarded user with reward: " + pAGRewardItem.getRewardAmount() + " " + pAGRewardItem.getRewardName());
            this.hasGrantedReward = true;
        }

        public void onUserEarnedRewardFail(int i, String str) {
            ByteDanceMediationAdapter.this.log("Failed to reward user with error: " + i + " " + str);
            this.hasGrantedReward = false;
        }

        public void onError(int i, String str) {
            MaxAdapterError maxError = ByteDanceMediationAdapter.toMaxError(i, str);
            ByteDanceMediationAdapter.this.log("Rewarded ad (" + this.codeId + ") failed to load with error: " + maxError);
            this.listener.onRewardedAdLoadFailed(maxError);
        }
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public String getAdapterVersion() {
        return "7.2.0.6.0";
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public void onDestroy() {
        this.interstitialAdListener = null;
        this.interstitialAd = null;
        this.appOpenAdListener = null;
        this.appOpenAd = null;
        this.rewardedAdListener = null;
        this.rewardedAd = null;
        PAGBannerAd pAGBannerAd = this.adViewAd;
        if (pAGBannerAd != null) {
            pAGBannerAd.destroy();
            this.adViewAd = null;
        }
        this.nativeAd = null;
        this.nativeAdListener = null;
    }

    private PAGBiddingRequest createBiddingRequestWithParameters(MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, Context context) {
        PAGBiddingRequest pAGBiddingRequest = new PAGBiddingRequest();
        if (maxAdapterSignalCollectionParameters.getAdFormat().isAdViewAd()) {
            Object obj = maxAdapterSignalCollectionParameters.getLocalExtraParameters().get("adaptive_banner");
            pAGBiddingRequest.setBannerSize(toPAGBannerSize(maxAdapterSignalCollectionParameters.getAdFormat(), (obj instanceof String) && "true".equalsIgnoreCase((String) obj), maxAdapterSignalCollectionParameters, context));
        }
        pAGBiddingRequest.setAdxId(MAX_EXCHANGE_ID);
        String adUnitId = maxAdapterSignalCollectionParameters.getAdUnitId();
        Bundle bundle = BundleUtils.getBundle("placement_ids", Bundle.EMPTY, maxAdapterSignalCollectionParameters.getServerParameters());
        if (AppLovinSdkUtils.isValidString(adUnitId)) {
            String string = bundle.getString(adUnitId);
            if (AppLovinSdkUtils.isValidString(string)) {
                pAGBiddingRequest.setSlotId(string);
            } else {
                log("No valid slot ID found during signal collection");
            }
        }
        return pAGBiddingRequest;
    }

    private Callable<Drawable> createDrawableTask(final String str, final Resources resources) {
        return new Callable<Drawable>() { // from class: com.applovin.mediation.adapters.ByteDanceMediationAdapter.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Drawable call() throws Exception {
                return new BitmapDrawable(resources, BitmapFactory.decodeStream(new URL(str).openStream()));
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context getContext(@Nullable Activity activity) {
        return activity != null ? activity.getApplicationContext() : getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x002c */
    public static MaxAdapterError toMaxError(int i, String str) {
        MaxAdapterError maxAdapterError = MaxAdapterError.UNSPECIFIED;
        if (i == OK) {
            throw new IllegalStateException("Returned error code for success");
        }
        if (i == NO_AD) {
            maxAdapterError = MaxAdapterError.NO_FILL;
        } else if (i != ERROR_TEMPLATE_METHODS && i != SYS_ERROR && i != ERROR_VERIFY_REWARD) {
            switch (i) {
                case SPLASH_NOT_HAVE_CACHE_ERROR /* -12 */:
                case SPLASH_CACHE_PARSE_ERROR /* -10 */:
                case REQUEST_BODY_ERROR /* -9 */:
                case FREQUENT_CALL_ERROR /* -8 */:
                case SPLASH_AD_LOAD_IMAGE_ERROR /* -7 */:
                case INSERT_AD_LOAD_IMAGE_ERROR /* -6 */:
                case BANNER_AD_LOAD_IMAGE_ERROR /* -5 */:
                case -4:
                case -3:
                case -1:
                    maxAdapterError = MaxAdapterError.INVALID_CONFIGURATION;
                    break;
                case SPLASH_CACHE_EXPIRED_ERROR /* -11 */:
                    maxAdapterError = MaxAdapterError.AD_EXPIRED;
                    break;
                case -2:
                    maxAdapterError = MaxAdapterError.NO_CONNECTION;
                    break;
                default:
                    switch (i) {
                        default:
                            switch (i) {
                                default:
                                    switch (i) {
                                    }
                                case CONTENT_TYPE /* 40000 */:
                                case REQUEST_PB_ERROR /* 40001 */:
                                case APP_EMPTY /* 40002 */:
                                case WAP_EMPTY /* 40003 */:
                                case ADSLOT_EMPTY /* 40004 */:
                                case ADSLOT_SIZE_EMPTY /* 40005 */:
                                case ADSLOT_ID_ERROR /* 40006 */:
                                case ERROR_CODE_ADCOUNT_ERROR /* 40007 */:
                                case ERROR_IMAGE_SIZE /* 40008 */:
                                case ERROR_MEDIA_ID /* 40009 */:
                                case ERROR_MEDIA_TYPE /* 40010 */:
                                case ERROR_AD_TYPE /* 40011 */:
                                case ERROR_ACCESS_METHOD_PASS /* 40012 */:
                                case ERROR_SPLASH_AD_TYPE /* 40013 */:
                                case ERROR_REDIRECT /* 40014 */:
                                case ERROR_REQUEST_INVALID /* 40015 */:
                                case ERROR_SLOT_ID_APP_ID_DIFFER /* 40016 */:
                                case ERROR_ACCESS_METHOD_API_SDK /* 40017 */:
                                case ERROR_PACKAGE_NAME /* 40018 */:
                                case ERROR_ADTYPE_DIFFER /* 40019 */:
                                case ERROR_NEW_REGISTER_LIMIT /* 40020 */:
                                case ERROR_APK_SIGN_CHECK_ERROR /* 40021 */:
                                case ERROR_ORIGIN_AD_ERROR /* 40022 */:
                                case ERROR_UNION_OS_ERROR /* 40023 */:
                                case ERROR_UNION_SDK_TOO_OLD /* 40024 */:
                                case ERROR_UNION_SDK_NOT_INSTALLED /* 40025 */:
                                    maxAdapterError = MaxAdapterError.INVALID_CONFIGURATION;
                                    break;
                            }
                        case 101:
                        case 102:
                        case 103:
                        case 104:
                        case 105:
                        case 106:
                        case 107:
                            maxAdapterError = MaxAdapterError.INVALID_CONFIGURATION;
                            break;
                    }
                    break;
            }
        } else {
            maxAdapterError = MaxAdapterError.INVALID_CONFIGURATION;
        }
        return new MaxAdapterError(maxAdapterError, i, str);
    }

    private PAGBannerSize toPAGBannerSize(MaxAdFormat maxAdFormat, boolean z, MaxAdapterParameters maxAdapterParameters, Context context) {
        if (z && isAdaptiveAdViewFormat(maxAdFormat, maxAdapterParameters)) {
            return getAdaptiveAdSize(maxAdapterParameters, context);
        }
        if (maxAdFormat == MaxAdFormat.BANNER) {
            return PAGBannerSize.BANNER_W_320_H_50;
        }
        if (maxAdFormat == MaxAdFormat.LEADER) {
            return PAGBannerSize.BANNER_W_728_H_90;
        }
        if (maxAdFormat == MaxAdFormat.MREC) {
            return PAGBannerSize.BANNER_W_300_H_250;
        }
        throw new IllegalArgumentException("Unsupported ad view ad format: " + maxAdFormat.getLabel());
    }

    public void collectSignal(MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, @Nullable Activity activity, final MaxSignalCollectionListener maxSignalCollectionListener) {
        log("Collecting signal...");
        Context context = getContext(activity);
        PAGSdk.getBiddingToken(context, createBiddingRequestWithParameters(maxAdapterSignalCollectionParameters, context), new BiddingTokenCallback() { // from class: com.applovin.mediation.adapters.ByteDanceMediationAdapter.2
            public void onBiddingTokenCollected(String str) {
                ByteDanceMediationAdapter.this.log("Signal collection successful");
                maxSignalCollectionListener.onSignalCollected(str);
            }
        });
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public void initialize(MaxAdapterInitializationParameters maxAdapterInitializationParameters, @Nullable Activity activity, final MaxAdapter.OnCompletionListener onCompletionListener) {
        if (!initialized.compareAndSet(false, true)) {
            onCompletionListener.onCompletion(status, null);
            return;
        }
        status = MaxAdapter.InitializationStatus.INITIALIZING;
        Bundle serverParameters = maxAdapterInitializationParameters.getServerParameters();
        String string = serverParameters.getString("app_id");
        log("Initializing SDK with app id: " + string + "...");
        PAGConfig.Builder builder = new PAGConfig.Builder();
        builder.setUserData(createAdConfigData(serverParameters, Boolean.TRUE));
        Boolean boolHasUserConsent = maxAdapterInitializationParameters.hasUserConsent();
        if (boolHasUserConsent != null) {
            builder.setGDPRConsent(boolHasUserConsent.booleanValue() ? 1 : 0);
        }
        Boolean boolIsDoNotSell = maxAdapterInitializationParameters.isDoNotSell();
        if (boolIsDoNotSell != null) {
            builder.setPAConsent(!boolIsDoNotSell.booleanValue() ? 1 : 0);
        }
        PAGSdk.init(getContext(activity), builder.appId(string).debugLog(maxAdapterInitializationParameters.isTesting()).setAdxId(MAX_EXCHANGE_ID).supportMultiProcess(false).build(), new PAGSdk.PAGInitCallback() { // from class: com.applovin.mediation.adapters.ByteDanceMediationAdapter.1
            public void fail(int i, String str) {
                ByteDanceMediationAdapter.this.log("SDK failed to initialize with code: " + i + " and message: " + str);
                MaxAdapter.InitializationStatus unused = ByteDanceMediationAdapter.status = MaxAdapter.InitializationStatus.INITIALIZED_FAILURE;
                onCompletionListener.onCompletion(ByteDanceMediationAdapter.status, str);
            }

            public void success() {
                ByteDanceMediationAdapter.this.log("SDK initialized");
                MaxAdapter.InitializationStatus unused = ByteDanceMediationAdapter.status = MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS;
                onCompletionListener.onCompletion(ByteDanceMediationAdapter.status, null);
            }
        });
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    @Nullable
    public Boolean shouldLoadAdsOnUiThread(MaxAdFormat maxAdFormat) {
        return Boolean.FALSE;
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    @Nullable
    public Boolean shouldShowAdsOnUiThread(MaxAdFormat maxAdFormat) {
        return Boolean.TRUE;
    }

    public ByteDanceMediationAdapter(AppLovinSdk appLovinSdk) {
        super(appLovinSdk);
    }

    private String createAdConfigData(Bundle bundle, Boolean bool) {
        if (bool.booleanValue()) {
            return String.format("[{\"name\":\"mediation\",\"value\":\"MAX\"},{\"name\":\"adapter_version\",\"value\":\"%s\"}]", getAdapterVersion());
        }
        return String.format("[{\"name\":\"mediation\",\"value\":\"MAX\"},{\"name\":\"adapter_version\",\"value\":\"%s\"},{\"name\":\"hybrid_id\",\"value\":\"%s\"}]", getAdapterVersion(), BundleUtils.getString("event_id", bundle));
    }

    private PAGBannerSize getAdaptiveAdSize(MaxAdapterParameters maxAdapterParameters, Context context) {
        int adaptiveAdViewWidth = getAdaptiveAdViewWidth(maxAdapterParameters, context);
        if (isInlineAdaptiveAdView(maxAdapterParameters)) {
            int inlineAdaptiveAdViewMaximumHeight = getInlineAdaptiveAdViewMaximumHeight(maxAdapterParameters);
            if (inlineAdaptiveAdViewMaximumHeight > 0) {
                return PAGBannerSize.getInlineAdaptiveBannerAdSize(adaptiveAdViewWidth, inlineAdaptiveAdViewMaximumHeight);
            }
            return PAGBannerSize.getCurrentOrientationInlineAdaptiveBannerAdSize(context, adaptiveAdViewWidth);
        }
        return PAGBannerSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(context, adaptiveAdViewWidth);
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public String getSdkVersion() {
        return PAGSdk.getSDKVersion();
    }

    public void loadAdViewAd(MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, @Nullable Activity activity, MaxAdViewAdapterListener maxAdViewAdapterListener) {
        String str;
        boolean z = maxAdapterResponseParameters.getServerParameters().getBoolean("is_native");
        String bidResponse = maxAdapterResponseParameters.getBidResponse();
        String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        boolean zIsValidString = AppLovinSdkUtils.isValidString(bidResponse);
        StringBuilder sb = new StringBuilder();
        sb.append("Loading ");
        String str2 = "";
        if (!zIsValidString) {
            str = "";
        } else {
            str = "bidding ";
        }
        sb.append(str);
        if (z) {
            str2 = "native ";
        }
        sb.append(str2);
        sb.append(maxAdFormat.getLabel());
        sb.append(" ad for code id \"");
        sb.append(thirdPartyAdPlacementId);
        sb.append("\"...");
        log(sb.toString());
        PAGConfig.setUserData(createAdConfigData(maxAdapterResponseParameters.getServerParameters(), Boolean.FALSE));
        if (z) {
            PAGNativeRequest pAGNativeRequest = new PAGNativeRequest();
            if (zIsValidString) {
                pAGNativeRequest.setAdString(bidResponse);
            }
            PAGNativeAd.loadAd(thirdPartyAdPlacementId, pAGNativeRequest, new NativeAdViewListener(maxAdapterResponseParameters, maxAdFormat, activity, maxAdViewAdapterListener));
            return;
        }
        PAGBannerRequest pAGBannerRequest = new PAGBannerRequest(toPAGBannerSize(maxAdFormat, maxAdapterResponseParameters.getServerParameters().getBoolean("adaptive_banner", false), maxAdapterResponseParameters, getContext(activity)));
        if (zIsValidString) {
            pAGBannerRequest.setAdString(bidResponse);
        }
        PAGBannerAd.loadAd(thirdPartyAdPlacementId, pAGBannerRequest, new AdViewListener(thirdPartyAdPlacementId, maxAdFormat, maxAdViewAdapterListener));
    }

    @Override // com.applovin.mediation.adapter.MaxAppOpenAdapter
    public void loadAppOpenAd(MaxAdapterResponseParameters maxAdapterResponseParameters, @Nullable Activity activity, MaxAppOpenAdapterListener maxAppOpenAdapterListener) {
        String str;
        String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        String bidResponse = maxAdapterResponseParameters.getBidResponse();
        boolean zIsValidString = AppLovinSdkUtils.isValidString(bidResponse);
        StringBuilder sb = new StringBuilder();
        sb.append("Loading ");
        if (zIsValidString) {
            str = "bidding ";
        } else {
            str = "";
        }
        sb.append(str);
        sb.append("app open ad for code id \"");
        sb.append(thirdPartyAdPlacementId);
        sb.append("\"...");
        log(sb.toString());
        PAGConfig.setUserData(createAdConfigData(maxAdapterResponseParameters.getServerParameters(), Boolean.FALSE));
        int i = getContext(activity).getApplicationInfo().icon;
        if (i <= 0) {
            log("App icon resource id could not be found");
        } else {
            PAGConfig.setAppIconId(i);
        }
        PAGAppOpenRequest pAGAppOpenRequest = new PAGAppOpenRequest();
        if (zIsValidString) {
            pAGAppOpenRequest.setAdString(bidResponse);
        }
        AppOpenAdListener appOpenAdListener = new AppOpenAdListener(thirdPartyAdPlacementId, maxAppOpenAdapterListener);
        this.appOpenAdListener = appOpenAdListener;
        PAGAppOpenAd.loadAd(thirdPartyAdPlacementId, pAGAppOpenRequest, appOpenAdListener);
    }

    public void loadInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, @Nullable Activity activity, MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        String str;
        String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        String bidResponse = maxAdapterResponseParameters.getBidResponse();
        boolean zIsValidString = AppLovinSdkUtils.isValidString(bidResponse);
        StringBuilder sb = new StringBuilder();
        sb.append("Loading ");
        if (zIsValidString) {
            str = "bidding ";
        } else {
            str = "";
        }
        sb.append(str);
        sb.append("interstitial ad for code id \"");
        sb.append(thirdPartyAdPlacementId);
        sb.append("\"...");
        log(sb.toString());
        PAGConfig.setUserData(createAdConfigData(maxAdapterResponseParameters.getServerParameters(), Boolean.FALSE));
        PAGInterstitialRequest pAGInterstitialRequest = new PAGInterstitialRequest();
        if (zIsValidString) {
            pAGInterstitialRequest.setAdString(bidResponse);
        }
        InterstitialAdListener interstitialAdListener = new InterstitialAdListener(thirdPartyAdPlacementId, maxInterstitialAdapterListener);
        this.interstitialAdListener = interstitialAdListener;
        PAGInterstitialAd.loadAd(thirdPartyAdPlacementId, pAGInterstitialRequest, interstitialAdListener);
    }

    public void loadNativeAd(MaxAdapterResponseParameters maxAdapterResponseParameters, @Nullable Activity activity, MaxNativeAdAdapterListener maxNativeAdAdapterListener) {
        String str;
        String bidResponse = maxAdapterResponseParameters.getBidResponse();
        boolean zIsValidString = AppLovinSdkUtils.isValidString(bidResponse);
        String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder sb = new StringBuilder();
        sb.append("Loading ");
        if (zIsValidString) {
            str = "bidding ";
        } else {
            str = "";
        }
        sb.append(str);
        sb.append("native ad for code id \"");
        sb.append(thirdPartyAdPlacementId);
        sb.append("\"...");
        log(sb.toString());
        PAGConfig.setUserData(createAdConfigData(maxAdapterResponseParameters.getServerParameters(), Boolean.FALSE));
        PAGNativeRequest pAGNativeRequest = new PAGNativeRequest();
        if (zIsValidString) {
            pAGNativeRequest.setAdString(bidResponse);
        }
        NativeAdListener nativeAdListener = new NativeAdListener(maxAdapterResponseParameters, getContext(activity), maxNativeAdAdapterListener);
        this.nativeAdListener = nativeAdListener;
        PAGNativeAd.loadAd(thirdPartyAdPlacementId, pAGNativeRequest, nativeAdListener);
    }

    public void loadRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, @Nullable Activity activity, MaxRewardedAdapterListener maxRewardedAdapterListener) {
        String str;
        String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        String bidResponse = maxAdapterResponseParameters.getBidResponse();
        boolean zIsValidString = AppLovinSdkUtils.isValidString(bidResponse);
        StringBuilder sb = new StringBuilder();
        sb.append("Loading ");
        if (zIsValidString) {
            str = "bidding ";
        } else {
            str = "";
        }
        sb.append(str);
        sb.append("rewarded ad for code id \"");
        sb.append(thirdPartyAdPlacementId);
        sb.append("\"...");
        log(sb.toString());
        PAGConfig.setUserData(createAdConfigData(maxAdapterResponseParameters.getServerParameters(), Boolean.FALSE));
        PAGRewardedRequest pAGRewardedRequest = new PAGRewardedRequest();
        if (zIsValidString) {
            pAGRewardedRequest.setAdString(bidResponse);
        }
        RewardedAdListener rewardedAdListener = new RewardedAdListener(thirdPartyAdPlacementId, maxRewardedAdapterListener);
        this.rewardedAdListener = rewardedAdListener;
        PAGRewardedAd.loadAd(thirdPartyAdPlacementId, pAGRewardedRequest, rewardedAdListener);
    }

    @Override // com.applovin.mediation.adapter.MaxAppOpenAdapter
    public void showAppOpenAd(MaxAdapterResponseParameters maxAdapterResponseParameters, @Nullable Activity activity, MaxAppOpenAdapterListener maxAppOpenAdapterListener) {
        log("Showing app open ad for code id \"" + maxAdapterResponseParameters.getThirdPartyAdPlacementId() + "\"...");
        this.appOpenAd.setAdInteractionListener(this.appOpenAdListener);
        this.appOpenAd.show(activity);
    }

    public void showInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, @Nullable Activity activity, MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        log("Showing interstitial ad for code id \"" + maxAdapterResponseParameters.getThirdPartyAdPlacementId() + "\"...");
        this.interstitialAd.setAdInteractionListener(this.interstitialAdListener);
        this.interstitialAd.show(activity);
    }

    public void showRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, @Nullable Activity activity, MaxRewardedAdapterListener maxRewardedAdapterListener) {
        log("Showing rewarded ad for code id \"" + maxAdapterResponseParameters.getThirdPartyAdPlacementId() + "\"...");
        configureReward(maxAdapterResponseParameters);
        this.rewardedAd.setAdInteractionListener(this.rewardedAdListener);
        this.rewardedAd.show(activity);
    }
}
