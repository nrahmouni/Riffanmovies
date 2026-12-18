package io.bidmachine.ads.networks.adaptiverendering;

import io.bidmachine.AdsType;
import io.bidmachine.ContextProvider;
import io.bidmachine.HeaderBiddingAdRequestParams;
import io.bidmachine.HeaderBiddingAdapter;
import io.bidmachine.HeaderBiddingCollectParamsCallback;
import io.bidmachine.InitializationParams;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.NetworkConfigParams;
import io.bidmachine.NetworkInitializationCallback;
import io.bidmachine.iab.mraid.MraidNativeFeature;
import io.bidmachine.rendering.Rendering;
import io.bidmachine.unified.UnifiedAdRequestParams;
import io.bidmachine.unified.UnifiedBannerAd;
import io.bidmachine.unified.UnifiedFullscreenAd;
import java.util.HashMap;
import jh.n;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: AdaptiveRenderingAdapter.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class AdaptiveRenderingAdapter extends HeaderBiddingAdapter {
    public static final String ADAPTER_SDK_VERSION_NAME = "2.5.2";
    public static final String ADAPTER_VERSION_NAME = "3.3.0.1";
    public static final Companion Companion = new Companion(null);
    public static final String KEY = "adaptive_rendering";

    /* JADX INFO: compiled from: AdaptiveRenderingAdapter.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    public AdaptiveRenderingAdapter() {
        super(KEY, ADAPTER_SDK_VERSION_NAME, ADAPTER_VERSION_NAME, 1, new AdsType[]{AdsType.Banner, AdsType.Interstitial, AdsType.Rewarded});
    }

    public boolean isNetworkInitializationStatusCheckSupported() {
        return false;
    }

    public boolean isNetworkInitialized(ContextProvider contextProvider) throws Throwable {
        p.g(contextProvider, "contextProvider");
        return false;
    }

    public UnifiedBannerAd createBanner() {
        return new AdaptiveRenderingBannerAd();
    }

    public UnifiedFullscreenAd createInterstitial() {
        return new AdaptiveRenderingFullscreenAd();
    }

    public UnifiedFullscreenAd createRewarded() {
        return new AdaptiveRenderingFullscreenAd();
    }

    @Override // io.bidmachine.HeaderBiddingAdapter
    public void onCollectHeaderBiddingParams(ContextProvider contextProvider, UnifiedAdRequestParams unifiedAdRequestParams, NetworkAdUnit networkAdUnit, HeaderBiddingAdRequestParams headerBiddingAdRequestParams, HeaderBiddingCollectParamsCallback headerBiddingCollectParamsCallback) throws Throwable {
        p.g(contextProvider, "contextProvider");
        p.g(unifiedAdRequestParams, "adRequestParams");
        p.g(networkAdUnit, "networkAdUnit");
        p.g(headerBiddingAdRequestParams, "hbAdRequestParams");
        p.g(headerBiddingCollectParamsCallback, "collectCallback");
        HashMap map = new HashMap();
        String[] supportedFeatures = MraidNativeFeature.getSupportedFeatures(contextProvider.getApplicationContext());
        p.f(supportedFeatures, "getSupportedFeatures(con….getApplicationContext())");
        map.put("features", n.O(supportedFeatures, ",", null, null, 0, null, null, 62, null));
        headerBiddingCollectParamsCallback.onCollectFinished(map);
    }

    public void onNetworkInitialize(ContextProvider contextProvider, InitializationParams initializationParams, NetworkConfigParams networkConfigParams, NetworkInitializationCallback networkInitializationCallback) throws Throwable {
        p.g(contextProvider, "contextProvider");
        p.g(initializationParams, "initializationParams");
        p.g(networkConfigParams, "networkConfigParams");
        p.g(networkInitializationCallback, "callback");
        Rendering.initialize(contextProvider.getApplicationContext());
        networkInitializationCallback.onSuccess();
    }

    public void setLogging(boolean z) throws Throwable {
        Rendering.setLoggingEnabled(z);
    }
}
