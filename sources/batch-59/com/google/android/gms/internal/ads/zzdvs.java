package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzdvs extends InterstitialAdLoadCallback {
    public final /* synthetic */ String zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ zzdvy zzc;

    public zzdvs(zzdvy zzdvyVar, String str, String str2) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = zzdvyVar;
    }

    public final void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
        zzdvy.zzd(this.zzc, zzdvy.zzc(loadAdError), this.zzb);
    }

    public final /* bridge */ /* synthetic */ void onAdLoaded(@NonNull Object obj) {
        String str = this.zzb;
        this.zzc.zzg(this.zza, (InterstitialAd) obj, str);
    }
}
