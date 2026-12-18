package ed;

import androidx.annotation.NonNull;
import io.bidmachine.ads.networks.gam_dynamic.InternalAd;
import io.bidmachine.ads.networks.gam_dynamic.InternalAdPresentListener;
import io.bidmachine.unified.UnifiedAdCallback;
import io.bidmachine.utils.BMError;

/* JADX INFO: compiled from: GAMBaseAdListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class i<InternalAdType extends InternalAd, UnifiedAdCallbackType extends UnifiedAdCallback> implements c0<InternalAdType>, InternalAdPresentListener {

    @NonNull
    private final UnifiedAdCallbackType callback;

    public abstract /* synthetic */ void onAdLoaded(@NonNull InternalAdType internaladtype);

    @NonNull
    public UnifiedAdCallbackType getCallback() {
        return this.callback;
    }

    public void onAdClicked() {
        this.callback.onAdClicked();
    }

    public void onAdExpired() {
        this.callback.onAdExpired();
    }

    public void onAdLoadFailed(@NonNull BMError bMError) {
        this.callback.onAdLoadFailed(bMError);
    }

    public void onAdShowFailed(@NonNull BMError bMError) {
        this.callback.onAdShowFailed(bMError);
    }

    public void onAdShown() {
        this.callback.onAdShown();
    }

    public i(@NonNull UnifiedAdCallbackType unifiedadcallbacktype) {
        this.callback = unifiedadcallbacktype;
    }
}
