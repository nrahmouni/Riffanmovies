package ad;

import androidx.annotation.NonNull;
import io.bidmachine.ads.networks.gam.InternalGAMAd;
import io.bidmachine.ads.networks.gam.InternalGAMAdPresentListener;
import io.bidmachine.unified.UnifiedAdCallback;
import io.bidmachine.utils.BMError;

/* JADX INFO: compiled from: GAMBaseAdListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class b<GAMAdType extends InternalGAMAd, UnifiedAdCallbackType extends UnifiedAdCallback> implements x<GAMAdType>, InternalGAMAdPresentListener {

    @NonNull
    private final UnifiedAdCallbackType callback;

    @Override // ad.x, ad.y
    public abstract /* synthetic */ void onAdLoaded(@NonNull GAMAdType gamadtype);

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

    @Override // ad.x
    public void onAdLoadFailed(@NonNull BMError bMError) {
        this.callback.onAdLoadFailed(bMError);
    }

    public void onAdShowFailed(@NonNull BMError bMError) {
        this.callback.onAdShowFailed(bMError);
    }

    public void onAdShown() {
        this.callback.onAdShown();
    }

    public b(@NonNull UnifiedAdCallbackType unifiedadcallbacktype) {
        this.callback = unifiedadcallbacktype;
    }
}
