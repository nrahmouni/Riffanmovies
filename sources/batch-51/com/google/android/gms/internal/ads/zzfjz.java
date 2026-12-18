package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzfjz extends com.google.android.gms.ads.internal.client.zzbm {
    public final /* synthetic */ zzgdv zza;
    public final /* synthetic */ com.google.android.gms.ads.internal.client.zzbx zzb;
    public final /* synthetic */ zzfka zzc;

    public zzfjz(zzfka zzfkaVar, zzgdv zzgdvVar, com.google.android.gms.ads.internal.client.zzbx zzbxVar) {
        this.zza = zzgdvVar;
        this.zzb = zzbxVar;
        this.zzc = zzfkaVar;
    }

    public final void zzc() {
        zzfjt.zza(this.zzb, this.zza);
    }

    public final void zzb(com.google.android.gms.ads.internal.client.zze zzeVar) {
        String string = zzeVar.zzb().toString();
        zzfka zzfkaVar = this.zzc;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to load interstitial ad with error: " + string + " for ad unit: " + zzfkaVar.zze.zza);
        zzfkaVar.zzL(zzeVar);
    }
}
