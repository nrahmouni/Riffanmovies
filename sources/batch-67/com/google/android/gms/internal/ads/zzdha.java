package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class zzdha implements zzhfy {
    private final zzhgh zza;
    private final zzhgh zzb;
    private final zzhgh zzc;
    private final zzhgh zzd;
    private final zzhgh zze;
    private final zzhgh zzf;

    public zzdha(zzhgh zzhghVar, zzhgh zzhghVar2, zzhgh zzhghVar3, zzhgh zzhghVar4, zzhgh zzhghVar5, zzhgh zzhghVar6) {
        this.zza = zzhghVar;
        this.zzb = zzhghVar2;
        this.zzc = zzhghVar3;
        this.zzd = zzhghVar4;
        this.zze = zzhghVar5;
        this.zzf = zzhghVar6;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        zzcgz zzcgzVar = (zzcgz) this.zza.zzb();
        zzcuy zzcuyVarZza = ((zzcvj) this.zzb).zza();
        zzdbp zzdbpVarZza = ((zzdck) this.zzc).zza();
        zzdgp zzdgpVarZza = ((zzdgr) this.zzd).zza();
        zzcyo zzcyoVarZza = ((zzcom) this.zze).zza();
        zzegt zzegtVar = (zzegt) this.zzf.zzb();
        zzcpr zzcprVarZzd = zzcgzVar.zzd();
        zzcprVarZzd.zzi(zzcuyVarZza.zzl());
        zzcprVarZzd.zzf(zzdbpVarZza);
        zzcprVarZzd.zzd(zzdgpVarZza);
        zzcprVarZzd.zze(new zzeiz(null));
        zzcprVarZzd.zzg(new zzcqn(zzcyoVarZza, null));
        zzcprVarZzd.zzc(new zzcok(null));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdS)).booleanValue()) {
            zzcprVarZzd.zzj(zzehc.zzb(zzegtVar));
        }
        zzcqy zzcqyVarZzb = zzcprVarZzd.zzk().zzb();
        zzhgg.zzb(zzcqyVarZzb);
        return zzcqyVarZzb;
    }
}
