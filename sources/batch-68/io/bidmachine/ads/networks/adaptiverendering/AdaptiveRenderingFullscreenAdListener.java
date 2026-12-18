package io.bidmachine.ads.networks.adaptiverendering;

import android.content.Context;
import io.bidmachine.ads.networks.gam_dynamic.GAMConfig;
import io.bidmachine.core.Utils;
import io.bidmachine.rendering.ad.fullscreen.FullScreenAd;
import io.bidmachine.rendering.ad.fullscreen.FullScreenAdListener;
import io.bidmachine.rendering.model.BrokenCreativeEvent;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.rendering.view.PrivacySheetDialog;
import io.bidmachine.unified.UnifiedFullscreenAdCallback;
import io.bidmachine.utils.BMError;
import wh.p;

/* JADX INFO: compiled from: AdaptiveRenderingFullscreenAdListener.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class AdaptiveRenderingFullscreenAdListener implements FullScreenAdListener {
    private final Context applicationContext;
    private final UnifiedFullscreenAdCallback callback;
    private volatile boolean isShown;

    public void onAdAppeared(FullScreenAd fullScreenAd) {
        p.g(fullScreenAd, "fullScreenAd");
    }

    public void onAdDisappeared(FullScreenAd fullScreenAd) {
        p.g(fullScreenAd, "fullScreenAd");
    }

    public AdaptiveRenderingFullscreenAdListener(Context context, UnifiedFullscreenAdCallback unifiedFullscreenAdCallback) {
        p.g(context, GAMConfig.KEY_CONTEXT);
        p.g(unifiedFullscreenAdCallback, "callback");
        this.callback = unifiedFullscreenAdCallback;
        Context applicationContext = context.getApplicationContext();
        p.f(applicationContext, "context.applicationContext");
        this.applicationContext = applicationContext;
    }

    public void onAdClicked(FullScreenAd fullScreenAd) {
        p.g(fullScreenAd, "fullScreenAd");
        this.callback.onAdClicked();
    }

    public void onAdExpired(FullScreenAd fullScreenAd) {
        p.g(fullScreenAd, "fullScreenAd");
        this.callback.onAdExpired();
    }

    public void onAdFailToLoad(FullScreenAd fullScreenAd, Error error) {
        p.g(fullScreenAd, "fullScreenAd");
        p.g(error, "error");
        UnifiedFullscreenAdCallback unifiedFullscreenAdCallback = this.callback;
        BMError bMError = BMError.NoFill;
        p.f(bMError, "NoFill");
        unifiedFullscreenAdCallback.onAdLoadFailed(AdaptiveRenderingAdapterKt.toBMError(error, bMError));
    }

    public void onAdFailToShow(FullScreenAd fullScreenAd, Error error) {
        p.g(fullScreenAd, "fullScreenAd");
        p.g(error, "error");
        UnifiedFullscreenAdCallback unifiedFullscreenAdCallback = this.callback;
        BMError bMError = BMError.InternalUnknownError;
        p.f(bMError, "InternalUnknownError");
        unifiedFullscreenAdCallback.onAdShowFailed(AdaptiveRenderingAdapterKt.toBMError(error, bMError));
    }

    public void onAdFinished(FullScreenAd fullScreenAd) {
        p.g(fullScreenAd, "fullScreenAd");
        if (this.isShown) {
            this.callback.onAdFinished();
        }
        this.callback.onAdClosed();
    }

    public void onAdLoaded(FullScreenAd fullScreenAd) {
        p.g(fullScreenAd, "fullScreenAd");
        this.callback.onAdLoaded();
    }

    public void onAdShown(FullScreenAd fullScreenAd) {
        p.g(fullScreenAd, "fullScreenAd");
        this.isShown = true;
        this.callback.onAdShown();
    }

    public void onBrokenCreativeEvent(FullScreenAd fullScreenAd, BrokenCreativeEvent brokenCreativeEvent) {
        p.g(fullScreenAd, "fullScreenAd");
        p.g(brokenCreativeEvent, "brokenCreativeEvent");
        this.callback.onBrokenCreativeEvent(AdaptiveRenderingAdapterKt.toEventParams(brokenCreativeEvent));
    }

    public void onOpenPrivacySheet(FullScreenAd fullScreenAd, PrivacySheetParams privacySheetParams) {
        p.g(fullScreenAd, "fullScreenAd");
        p.g(privacySheetParams, "privacySheetParams");
        PrivacySheetDialog.Companion companion = PrivacySheetDialog.Companion;
        Context contextFindDialogContext = Utils.findDialogContext(this.applicationContext);
        p.f(contextFindDialogContext, "findDialogContext(applicationContext)");
        companion.show(contextFindDialogContext, privacySheetParams);
    }
}
