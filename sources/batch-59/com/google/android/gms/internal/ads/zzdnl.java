package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzdnl implements zzgcx {
    public final /* synthetic */ zzfbt zza;
    public final /* synthetic */ zzfbw zzb;
    public final /* synthetic */ zzcml zzc;
    public final /* synthetic */ zzdnr zzd;

    public zzdnl(zzdnr zzdnrVar, zzfbt zzfbtVar, zzfbw zzfbwVar, zzcml zzcmlVar) {
        this.zza = zzfbtVar;
        this.zzb = zzfbwVar;
        this.zzc = zzcmlVar;
        this.zzd = zzdnrVar;
    }

    public final void zza(Throwable th) {
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcfe zzcfeVar = (zzcfe) obj;
        zzfbt zzfbtVar = this.zza;
        zzcfeVar.zzW(zzfbtVar, this.zzb);
        zzcgw zzcgwVarZzN = zzcfeVar.zzN();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzkr)).booleanValue() && zzcgwVarZzN != null) {
            zzcml zzcmlVar = this.zzc;
            zzdnr zzdnrVar = this.zzd;
            zzcgwVarZzN.zzM(zzcmlVar, zzdnrVar.zzi, zzdnrVar.zzj);
            zzcgwVarZzN.zzO(zzcmlVar, zzdnrVar.zzi, zzdnrVar.zzd);
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzni)).booleanValue() || zzcgwVarZzN == null) {
            return;
        }
        zzcgwVarZzN.zzP(zzfbtVar);
    }
}
