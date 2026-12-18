package com.google.android.gms.ads.internal.client;

import com.google.android.gms.ads.LoadAdError;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
final class zzem extends zzbc {
    public final /* synthetic */ zzen zza;

    public zzem(zzen zzenVar) {
        this.zza = zzenVar;
    }

    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        zzen zzenVar = this.zza;
        zzenVar.zze.zzb(zzenVar.zzi());
        super.onAdFailedToLoad(loadAdError);
    }

    public final void onAdLoaded() {
        zzen zzenVar = this.zza;
        zzenVar.zze.zzb(zzenVar.zzi());
        super.onAdLoaded();
    }
}
