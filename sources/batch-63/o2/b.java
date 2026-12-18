package o2;

import androidx.annotation.VisibleForTesting;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.admanager.AppEventListener;
import com.google.android.gms.ads.internal.client.zza;
import com.google.android.gms.ads.mediation.MediationBannerListener;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@VisibleForTesting
public final class b extends AdListener implements AppEventListener, zza {

    @VisibleForTesting
    public final AbstractAdViewAdapter c;

    @VisibleForTesting
    public final MediationBannerListener d;

    public b(AbstractAdViewAdapter abstractAdViewAdapter, MediationBannerListener mediationBannerListener) {
        this.c = abstractAdViewAdapter;
        this.d = mediationBannerListener;
    }

    public final void onAdClicked() {
        this.d.onAdClicked(this.c);
    }

    public final void onAdClosed() {
        this.d.onAdClosed(this.c);
    }

    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        this.d.onAdFailedToLoad(this.c, loadAdError);
    }

    public final void onAdLoaded() {
        this.d.onAdLoaded(this.c);
    }

    public final void onAdOpened() {
        this.d.onAdOpened(this.c);
    }

    public final void onAppEvent(String str, String str2) {
        this.d.zzb(this.c, str, str2);
    }
}
