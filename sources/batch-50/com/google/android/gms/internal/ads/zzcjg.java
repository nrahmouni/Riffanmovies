package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzcjg implements zzfbn {
    public final zzhgh zza;
    public final zzhgh zzb;
    public final zzhgh zzc;
    public final zzhgh zzd;
    public final zzhgh zze;
    public final zzhgh zzf;
    public final zzhgh zzg;
    public final zzhgh zzh;
    private final zzcij zzi;

    public final zzfbk zza() {
        return (zzfbk) this.zzh.zzb();
    }

    public final zzfbq zzb() {
        return (zzfbq) this.zzf.zzb();
    }

    public zzcjg(zzcij zzcijVar, Context context, String str) {
        this.zzi = zzcijVar;
        zzhfy zzhfyVarZza = zzhfz.zza(context);
        this.zza = zzhfyVarZza;
        zzhgh zzhghVar = zzcijVar.zzbg;
        zzezn zzeznVar = new zzezn(zzhfyVarZza, zzhghVar, zzcijVar.zzbh);
        this.zzb = zzeznVar;
        zzhgh zzhghVarZzc = zzhfx.zzc(new zzfax(zzhghVar));
        this.zzc = zzhghVarZzc;
        zzhgh zzhghVarZzc2 = zzhfx.zzc(zzfcl.zza());
        this.zzd = zzhghVarZzc2;
        zzhgh zzhghVarZzc3 = zzhfx.zzc(new zzfbh(zzhfyVarZza, zzcijVar.zza, zzcijVar.zzR, zzeznVar, zzhghVarZzc, zzfcq.zza(), zzhghVarZzc2));
        this.zze = zzhghVarZzc3;
        this.zzf = zzhfx.zzc(new zzfbr(zzhghVarZzc3, zzhghVarZzc, zzhghVarZzc2));
        zzhfy zzhfyVarZzc = zzhfz.zzc(str);
        this.zzg = zzhfyVarZzc;
        this.zzh = zzhfx.zzc(new zzfbl(zzhfyVarZzc, zzhghVarZzc3, zzhfyVarZza, zzhghVarZzc, zzhghVarZzc2, zzcijVar.zzj, zzcijVar.zzT, zzcijVar.zzK));
    }
}
