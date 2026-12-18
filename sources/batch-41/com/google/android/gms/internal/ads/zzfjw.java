package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzfjw extends zzbaw {
    public final /* synthetic */ zzgdv zza;
    public final /* synthetic */ com.google.android.gms.ads.internal.client.zzfv zzb;
    public final /* synthetic */ zzfjx zzc;

    public final void zzb(int i) {
    }

    public zzfjw(zzfjx zzfjxVar, zzgdv zzgdvVar, com.google.android.gms.ads.internal.client.zzfv zzfvVar) {
        this.zza = zzgdvVar;
        this.zzb = zzfvVar;
        this.zzc = zzfjxVar;
    }

    public final void zzd(zzbau zzbauVar) {
        zzfjt.zza(zzbauVar, this.zza);
    }

    public final void zzc(com.google.android.gms.ads.internal.client.zze zzeVar) {
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to load app open ad with error parcel: " + zzeVar.zzb().toString() + " for ad unit: " + this.zzb.zza);
        zzfkv.zzu(this.zzc, zzeVar);
    }
}
