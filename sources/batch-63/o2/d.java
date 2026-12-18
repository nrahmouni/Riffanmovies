package o2;

import androidx.annotation.VisibleForTesting;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@VisibleForTesting
public final class d extends FullScreenContentCallback {

    @VisibleForTesting
    public final AbstractAdViewAdapter b;

    @VisibleForTesting
    public final MediationInterstitialListener c;

    public d(AbstractAdViewAdapter abstractAdViewAdapter, MediationInterstitialListener mediationInterstitialListener) {
        this.b = abstractAdViewAdapter;
        this.c = mediationInterstitialListener;
    }

    public final void onAdDismissedFullScreenContent() {
        this.c.onAdClosed(this.b);
    }

    public final void onAdShowedFullScreenContent() {
        this.c.onAdOpened(this.b);
    }
}
