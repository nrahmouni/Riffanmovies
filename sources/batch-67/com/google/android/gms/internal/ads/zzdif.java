package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
final class zzdif implements zzgcx {
    public final /* synthetic */ String zza = "Google";
    public final /* synthetic */ zzdih zzb;

    public zzdif(zzdih zzdihVar, String str, boolean z) {
        this.zzb = zzdihVar;
    }

    public final void zza(Throwable th) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfC)).booleanValue()) {
            com.google.android.gms.ads.internal.zzv.zzp().zzv(th, "omid native display exp");
        }
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzdih zzdihVar = this.zzb;
        zzdihVar.zze.zzT((zzcfe) obj);
        zzcai zzcaiVarZzp = zzdihVar.zze.zzp();
        zzecz zzeczVarZzf = zzdihVar.zzf(this.zza, true);
        if (zzeczVarZzf != null && zzcaiVarZzp != null) {
            zzcaiVarZzp.zzc(zzeczVarZzf);
        } else if (zzcaiVarZzp != null) {
            zzcaiVarZzp.cancel(false);
        }
    }
}
