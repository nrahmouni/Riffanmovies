package io.bidmachine.ads.networks.adaptiverendering;

import android.content.Context;
import io.bidmachine.core.Utils;
import io.bidmachine.rendering.ad.view.AdView;
import io.bidmachine.rendering.ad.view.AdViewListener;
import io.bidmachine.rendering.model.BrokenCreativeEvent;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.rendering.view.PrivacySheetDialog;
import io.bidmachine.unified.UnifiedBannerAdCallback;
import io.bidmachine.utils.BMError;
import wh.p;

/* JADX INFO: compiled from: AdaptiveRenderingBannerAdListener.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class AdaptiveRenderingBannerAdListener implements AdViewListener {
    private final UnifiedBannerAdCallback callback;

    public void onAdAppeared(AdView adView) {
        p.g(adView, "adView");
    }

    public void onAdDisappeared(AdView adView) {
        p.g(adView, "adView");
    }

    public void onAdFinished(AdView adView) {
        p.g(adView, "adView");
    }

    public AdaptiveRenderingBannerAdListener(UnifiedBannerAdCallback unifiedBannerAdCallback) {
        p.g(unifiedBannerAdCallback, "callback");
        this.callback = unifiedBannerAdCallback;
    }

    public void onAdClicked(AdView adView) {
        p.g(adView, "adView");
        this.callback.onAdClicked();
    }

    public void onAdExpired(AdView adView) {
        p.g(adView, "adView");
        this.callback.onAdExpired();
    }

    public void onAdFailToLoad(AdView adView, Error error) {
        p.g(adView, "adView");
        p.g(error, "error");
        UnifiedBannerAdCallback unifiedBannerAdCallback = this.callback;
        BMError bMError = BMError.NoFill;
        p.f(bMError, "NoFill");
        unifiedBannerAdCallback.onAdLoadFailed(AdaptiveRenderingAdapterKt.toBMError(error, bMError));
    }

    public void onAdFailToShow(AdView adView, Error error) {
        p.g(adView, "adView");
        p.g(error, "error");
        UnifiedBannerAdCallback unifiedBannerAdCallback = this.callback;
        BMError bMError = BMError.InternalUnknownError;
        p.f(bMError, "InternalUnknownError");
        unifiedBannerAdCallback.onAdShowFailed(AdaptiveRenderingAdapterKt.toBMError(error, bMError));
    }

    public void onAdLoaded(AdView adView) {
        p.g(adView, "adView");
        this.callback.onAdLoaded(adView);
    }

    public void onAdShown(AdView adView) {
        p.g(adView, "adView");
        this.callback.onAdShown();
    }

    public void onBrokenCreativeEvent(AdView adView, BrokenCreativeEvent brokenCreativeEvent) {
        p.g(adView, "adView");
        p.g(brokenCreativeEvent, "brokenCreativeEvent");
        this.callback.onBrokenCreativeEvent(AdaptiveRenderingAdapterKt.toEventParams(brokenCreativeEvent));
    }

    public void onOpenPrivacySheet(AdView adView, PrivacySheetParams privacySheetParams) {
        p.g(adView, "adView");
        p.g(privacySheetParams, "privacySheetParams");
        PrivacySheetDialog.Companion companion = PrivacySheetDialog.Companion;
        Context contextFindDialogContext = Utils.findDialogContext(adView.getContext(), adView);
        p.f(contextFindDialogContext, "findDialogContext(adView.context, adView)");
        companion.show(contextFindDialogContext, privacySheetParams);
    }
}
