package o2;

import androidx.annotation.VisibleForTesting;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.formats.UnifiedNativeAd;
import com.google.android.gms.ads.formats.zzf;
import com.google.android.gms.ads.formats.zzg;
import com.google.android.gms.ads.formats.zzi;
import com.google.android.gms.ads.mediation.MediationNativeListener;
import com.google.android.gms.internal.ads.zzbhi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@VisibleForTesting
public final class e extends AdListener implements zzi, zzg, zzf {

    @VisibleForTesting
    public final AbstractAdViewAdapter c;

    @VisibleForTesting
    public final MediationNativeListener d;

    public e(AbstractAdViewAdapter abstractAdViewAdapter, MediationNativeListener mediationNativeListener) {
        this.c = abstractAdViewAdapter;
        this.d = mediationNativeListener;
    }

    public final void onAdLoaded() {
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

    public final void onAdImpression() {
        this.d.onAdImpression(this.c);
    }

    public final void onAdOpened() {
        this.d.onAdOpened(this.c);
    }

    public final void zza(UnifiedNativeAd unifiedNativeAd) {
        this.d.onAdLoaded(this.c, new a(unifiedNativeAd));
    }

    public final void zzb(zzbhi zzbhiVar, String str) {
        this.d.zze(this.c, zzbhiVar, str);
    }

    public final void zzc(zzbhi zzbhiVar) {
        this.d.zzd(this.c, zzbhiVar);
    }
}
