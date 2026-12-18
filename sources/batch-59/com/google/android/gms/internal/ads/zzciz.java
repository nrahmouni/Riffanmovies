package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzciz implements zzdtn {
    public final zzhgh zza;
    public final zzhgh zzb;
    public final zzhgh zzc;
    public final zzhgh zzd;
    private final Context zze;
    private final zzblc zzf;
    private final zzcij zzg;
    private final zzciz zzh = this;

    @Override // com.google.android.gms.internal.ads.zzdtn
    public final zzdte zzb() {
        return new zzciw(this.zzg, this.zzh, null);
    }

    public final zzdti zzc() {
        return zzdtj.zzc(this.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzdtn
    public final zzdtk zzd() {
        return (zzdtk) this.zzd.zzb();
    }

    public zzciz(zzcij zzcijVar, Context context, zzblc zzblcVar) {
        this.zzg = zzcijVar;
        this.zze = context;
        this.zzf = zzblcVar;
        zzhfy zzhfyVarZza = zzhfz.zza(this);
        this.zza = zzhfyVarZza;
        zzhfy zzhfyVarZza2 = zzhfz.zza(zzblcVar);
        this.zzb = zzhfyVarZza2;
        zzdtj zzdtjVar = new zzdtj(zzhfyVarZza2);
        this.zzc = zzdtjVar;
        this.zzd = zzhfx.zzc(new zzdtl(zzhfyVarZza, zzdtjVar));
    }
}
