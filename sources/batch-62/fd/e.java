package fd;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.FullScreenContentCallback;
import io.bidmachine.ads.networks.gam_dynamic.InternalFullscreenAdPresentListener;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class e extends FullScreenContentCallback {

    @NonNull
    private final InternalFullscreenAdPresentListener a;

    public e(@NonNull InternalFullscreenAdPresentListener internalFullscreenAdPresentListener) {
        this.a = internalFullscreenAdPresentListener;
    }

    public void onAdClicked() {
        this.a.onAdClicked();
    }

    public void onAdDismissedFullScreenContent() {
        this.a.onAdComplete();
        this.a.onAdClosed();
    }

    public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
        this.a.onAdShowFailed(n.a(BMError.InternalUnknownError, adError));
    }

    public void onAdImpression() {
        this.a.onAdShown();
    }
}
