package id;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.Executable;
import io.bidmachine.core.Utils;
import io.bidmachine.iab.IabError;
import io.bidmachine.iab.mraid.MraidInterstitial;
import io.bidmachine.iab.mraid.MraidInterstitialListener;
import io.bidmachine.iab.utils.IabClickCallback;
import io.bidmachine.measurer.MraidOMSDKAdMeasurer;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.rendering.utils.UrlHandler;
import io.bidmachine.rendering.view.PrivacySheetDialog;
import io.bidmachine.unified.UnifiedFullscreenAdCallback;
import io.bidmachine.util.SafeExecutable;
import io.bidmachine.utils.IabUtils;

/* JADX INFO: compiled from: MraidFullScreenAdListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class l implements MraidInterstitialListener {

    @NonNull
    private final Context applicationContext;

    @NonNull
    private final UnifiedFullscreenAdCallback callback;

    @Nullable
    private final MraidOMSDKAdMeasurer mraidOMSDKAdMeasurer;

    public void onPlayVideo(@NonNull MraidInterstitial mraidInterstitial, @NonNull String str) {
    }

    public void onCalendarEvent(@NonNull MraidInterstitial mraidInterstitial, @NonNull String str, @NonNull final IabClickCallback iabClickCallback) {
        this.callback.onAdClicked();
        UrlHandler.openCalendar(this.applicationContext, str, new SafeExecutable() { // from class: id.i
            public final void onExecute(Object obj) {
                iabClickCallback.clickHandled();
            }
        });
    }

    public void onExpired(@NonNull MraidInterstitial mraidInterstitial, @NonNull IabError iabError) {
        this.callback.onAdExpired();
    }

    public void onLoadFailed(@NonNull MraidInterstitial mraidInterstitial, @NonNull IabError iabError) {
        this.callback.onAdLoadFailed(IabUtils.mapError(iabError));
    }

    public void onLoaded(@NonNull MraidInterstitial mraidInterstitial) {
        this.callback.onAdLoaded();
    }

    public void onOpenUrl(@NonNull MraidInterstitial mraidInterstitial, @NonNull String str, @NonNull final IabClickCallback iabClickCallback) {
        this.callback.onAdClicked();
        UrlHandler.openUrl(this.applicationContext, str, new SafeExecutable() { // from class: id.j
            public final void onExecute(Object obj) {
                iabClickCallback.clickHandled();
            }
        });
    }

    public void onShowFailed(@NonNull MraidInterstitial mraidInterstitial, @NonNull IabError iabError) {
        this.callback.onAdShowFailed(IabUtils.mapError(iabError));
    }

    public void onShown(@NonNull MraidInterstitial mraidInterstitial) {
        this.callback.onAdShown();
    }

    public void onStorePicture(@NonNull MraidInterstitial mraidInterstitial, @NonNull String str, @NonNull final IabClickCallback iabClickCallback) {
        this.callback.onAdClicked();
        UrlHandler.storePicture(this.applicationContext, str, new SafeExecutable() { // from class: id.k
            public final void onExecute(Object obj) {
                iabClickCallback.clickHandled();
            }
        });
    }

    public l(@NonNull Context context, @NonNull UnifiedFullscreenAdCallback unifiedFullscreenAdCallback, @Nullable MraidOMSDKAdMeasurer mraidOMSDKAdMeasurer) {
        this.applicationContext = context;
        this.callback = unifiedFullscreenAdCallback;
        this.mraidOMSDKAdMeasurer = mraidOMSDKAdMeasurer;
    }

    public void onClose(@NonNull MraidInterstitial mraidInterstitial) {
        if (mraidInterstitial.isShown()) {
            MraidOMSDKAdMeasurer mraidOMSDKAdMeasurer = this.mraidOMSDKAdMeasurer;
            if (mraidOMSDKAdMeasurer != null) {
                mraidOMSDKAdMeasurer.destroy();
            }
            this.callback.onAdFinished();
        }
        this.callback.onAdClosed();
    }

    public void onOpenPrivacySheet(@NonNull MraidInterstitial mraidInterstitial, @NonNull final PrivacySheetParams privacySheetParams) {
        Context contextPeekContext = mraidInterstitial.peekContext();
        if (contextPeekContext == null) {
            contextPeekContext = this.applicationContext;
        }
        Utils.ifNotNull(Utils.findDialogContext(contextPeekContext), new Executable() { // from class: id.h
            public final void execute(Object obj) {
                PrivacySheetDialog.show((Context) obj, privacySheetParams);
            }
        });
    }
}
