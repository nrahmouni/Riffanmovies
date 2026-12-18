package io.bidmachine;

import androidx.annotation.NonNull;
import io.bidmachine.FullScreenAdRequest;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.models.AdObjectParams;
import io.bidmachine.unified.UnifiedFullscreenAd;
import io.bidmachine.unified.UnifiedFullscreenAdCallback;
import io.bidmachine.unified.UnifiedFullscreenAdRequestParams;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class FullScreenAdObject<AdRequestType extends FullScreenAdRequest<AdRequestType>> extends AdObjectImpl<AdRequestType, AdObjectParams, UnifiedFullscreenAd, UnifiedFullscreenAdCallback, UnifiedFullscreenAdRequestParams> {
    private final AtomicBoolean isShowing;
    private final b thresholdTask;

    public class a extends b {
        public a() {
            super(null);
        }

        @Override // io.bidmachine.FullScreenAdObject.b
        public void onTracked() {
            FullScreenAdObject.this.getProcessCallback().processVisibilityTrackerImpression();
        }
    }

    public static final class c extends AdObjectImpl.BaseUnifiedAdCallback implements UnifiedFullscreenAdCallback {
        public void onAdClosed() {
            ((AdObjectImpl.BaseUnifiedAdCallback) this).processCallback.processClosed();
        }

        public void onAdFinished() {
            ((AdObjectImpl.BaseUnifiedAdCallback) this).processCallback.processFinished();
        }

        public void onAdLoaded() {
            ((AdObjectImpl.BaseUnifiedAdCallback) this).processCallback.processLoadSuccess();
        }

        public c(@NonNull AdProcessCallback adProcessCallback) {
            super(adProcessCallback);
        }
    }

    public static abstract class b implements Runnable {
        private b() {
        }

        public abstract void onTracked();

        public /* synthetic */ b(a aVar) {
            this();
        }

        public void cancel() {
            Utils.cancelBackgroundThreadTask(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            onTracked();
        }

        public void start(long j) {
            Utils.onBackgroundThread(this, j);
        }
    }

    private void cancelImpressionThresholdTask() {
        this.thresholdTask.cancel();
    }

    private void startImpressionThresholdTask() {
        this.thresholdTask.start(getParams().getVisibilityParams().getTimeThresholdMs());
    }

    @NonNull
    public UnifiedFullscreenAdCallback createUnifiedCallback(@NonNull AdProcessCallback adProcessCallback) {
        return new c(adProcessCallback);
    }

    public void onClosed(boolean z) {
        this.isShowing.set(false);
        super.onClosed(z);
        cancelImpressionThresholdTask();
    }

    public void onShowFailed() {
        this.isShowing.set(false);
        super.onShowFailed();
    }

    public void show(@NonNull ContextProvider contextProvider) throws Throwable {
        if (this.isShowing.get()) {
            Logger.d("Fullscreen ad already showing, please wait until the ad closes");
            return;
        }
        this.isShowing.set(true);
        ((UnifiedFullscreenAd) getUnifiedAd()).show(contextProvider, (UnifiedFullscreenAdCallback) getUnifiedAdCallback());
        getProcessCallback().processFillAd();
    }

    public FullScreenAdObject(@NonNull ContextProvider contextProvider, @NonNull AdProcessCallback adProcessCallback, @NonNull AdRequestType adrequesttype, @NonNull AdObjectParams adObjectParams, @NonNull UnifiedFullscreenAd unifiedFullscreenAd) {
        super(contextProvider, adProcessCallback, adrequesttype, adObjectParams, unifiedFullscreenAd);
        this.isShowing = new AtomicBoolean(false);
        this.thresholdTask = new a();
    }

    public void onFinished() {
        super.onFinished();
        cancelImpressionThresholdTask();
    }

    public void onImpression() {
        super.onImpression();
        cancelImpressionThresholdTask();
    }

    public void onShown() {
        super.onShown();
        startImpressionThresholdTask();
    }
}
