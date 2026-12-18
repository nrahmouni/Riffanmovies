package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzcit implements zzeyi {
    public final zzhgh zza;
    public final zzhgh zzb;
    public final zzhgh zzc;
    public final zzhgh zzd;
    public final zzhgh zze;
    public final zzhgh zzf;
    private final Context zzg;
    private final com.google.android.gms.ads.internal.client.zzr zzh;
    private final String zzi;
    private final zzcij zzj;

    public final zzejw zza() {
        zzeyf zzeyfVar = (zzeyf) this.zzf.zzb();
        zzekq zzekqVar = (zzekq) this.zzc.zzb();
        zzcij zzcijVar = this.zzj;
        return new zzejw(this.zzg, this.zzh, this.zzi, zzeyfVar, zzekqVar, zzchu.zzc(zzcijVar.zzbo), (zzdsc) zzcijVar.zzK.zzb());
    }

    public zzcit(zzcij zzcijVar, Context context, String str, com.google.android.gms.ads.internal.client.zzr zzrVar) {
        this.zzj = zzcijVar;
        this.zzg = context;
        this.zzh = zzrVar;
        this.zzi = str;
        zzhfy zzhfyVarZza = zzhfz.zza(context);
        this.zza = zzhfyVarZza;
        zzhfy zzhfyVarZza2 = zzhfz.zza(zzrVar);
        this.zzb = zzhfyVarZza2;
        zzhgh zzhghVarZzc = zzhfx.zzc(new zzekr(zzcijVar.zzK));
        this.zzc = zzhghVarZzc;
        zzhgh zzhghVarZzc2 = zzhfx.zzc(zzekw.zza());
        this.zzd = zzhghVarZzc2;
        zzhgh zzhghVarZzc3 = zzhfx.zzc(zzdaw.zza());
        this.zze = zzhghVarZzc3;
        this.zzf = zzhfx.zzc(new zzeyg(zzhfyVarZza, zzcijVar.zza, zzhfyVarZza2, zzcijVar.zzR, zzhghVarZzc, zzhghVarZzc2, zzfcq.zza(), zzhghVarZzc3));
    }
}
