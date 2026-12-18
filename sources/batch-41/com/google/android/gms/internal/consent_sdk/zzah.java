package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* JADX INFO: compiled from: com.google.android.ump:user-messaging-platform@@3.2.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzah extends zza {
    public final zzdr zza;
    public final zzdr zzb;
    public final zzdr zzc;
    public final zzdr zzd;
    public final zzdr zze;
    public final zzdr zzf;
    public final zzdr zzg;
    public final zzdr zzh;
    public final zzdr zzi;
    public final zzdr zzj;
    public final zzdr zzk;
    public final zzdr zzl;
    public final zzdr zzm;
    private final zzah zzn = this;

    public final zzj zzb() {
        return (zzj) this.zzm.zza();
    }

    public final zzbo zzc() {
        return (zzbo) this.zze.zza();
    }

    public zzah(Application application) {
        zzdo zzdoVarZzb = zzdp.zzb(application);
        this.zza = zzdoVarZzb;
        zzdr zzdrVarZzb = zzdn.zzb(new zzar(zzdoVarZzb));
        this.zzb = zzdrVarZzb;
        zzdr zzdrVarZzb2 = zzdn.zzb(zzae.zza);
        this.zzc = zzdrVarZzb2;
        zzag zzagVar = new zzag(this);
        this.zzd = zzagVar;
        zzav zzavVar = zzau.zza;
        zzdr zzdrVarZzb3 = zzdn.zzb(new zzbp(zzagVar, zzavVar));
        this.zze = zzdrVarZzb3;
        zzq zzqVar = new zzq(zzdoVarZzb, zzdrVarZzb);
        this.zzf = zzqVar;
        zzdr zzdrVarZzb4 = zzdn.zzb(new zzf(zzavVar));
        this.zzg = zzdrVarZzb4;
        zzdr zzdrVarZzb5 = zzdn.zzb(new zzan(zzdoVarZzb));
        this.zzh = zzdrVarZzb5;
        zzdr zzdrVarZzb6 = zzdn.zzb(new zzm(zzdoVarZzb, zzdrVarZzb5));
        this.zzi = zzdrVarZzb6;
        zzap zzapVar = new zzap(zzdoVarZzb, zzdrVarZzb, zzdrVarZzb6, zzavVar);
        this.zzj = zzapVar;
        zzac zzacVar = new zzac(zzdrVarZzb4, zzapVar, zzdrVarZzb);
        this.zzk = zzacVar;
        zzx zzxVar = new zzx(zzdoVarZzb, zzdrVarZzb2, zzas.zza, zzavVar, zzdrVarZzb, zzdrVarZzb3, zzqVar, zzacVar, zzdrVarZzb4);
        this.zzl = zzxVar;
        this.zzm = zzdn.zzb(new zzk(zzdrVarZzb, zzxVar, zzdrVarZzb3));
    }
}
