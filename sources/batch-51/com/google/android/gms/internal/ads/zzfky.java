package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzfky extends zzbwz {
    public final /* synthetic */ zzgdv zza;
    public final /* synthetic */ zzbwt zzb;
    public final /* synthetic */ zzfkz zzc;

    public final void zze(int i) {
    }

    public zzfky(zzfkz zzfkzVar, zzgdv zzgdvVar, zzbwt zzbwtVar) {
        this.zza = zzgdvVar;
        this.zzb = zzbwtVar;
        this.zzc = zzfkzVar;
    }

    public final void zzg() {
        zzfjt.zza(this.zzb, this.zza);
    }

    public final void zzf(com.google.android.gms.ads.internal.client.zze zzeVar) {
        String string = zzeVar.zzb().toString();
        zzfkz zzfkzVar = this.zzc;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to load rewarded ad with error: " + string + ", adUnitId: " + zzfkzVar.zze.zza);
        zzfkzVar.zzL(zzeVar);
    }
}
