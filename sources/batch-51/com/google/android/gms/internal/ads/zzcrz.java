package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzcrz {
    private final zzdxt zza;
    private final zzfco zzb;
    private final zzfgs zzc;
    private final zzckz zzd;
    private final zzeha zze;
    private final zzdbd zzf;

    @Nullable
    private zzfcf zzg;
    private final zzdzb zzh;
    private final zzcuu zzi;
    private final Executor zzj;
    private final zzdym zzk;
    private final zzedj zzl;

    public zzcrz(zzdxt zzdxtVar, zzfco zzfcoVar, zzfgs zzfgsVar, zzckz zzckzVar, zzeha zzehaVar, zzdbd zzdbdVar, @Nullable zzfcf zzfcfVar, zzdzb zzdzbVar, zzcuu zzcuuVar, Executor executor, zzdym zzdymVar, zzedj zzedjVar) {
        this.zza = zzdxtVar;
        this.zzb = zzfcoVar;
        this.zzc = zzfgsVar;
        this.zzd = zzckzVar;
        this.zze = zzehaVar;
        this.zzf = zzdbdVar;
        this.zzg = zzfcfVar;
        this.zzh = zzdzbVar;
        this.zzi = zzcuuVar;
        this.zzj = executor;
        this.zzk = zzdymVar;
        this.zzl = zzedjVar;
    }

    public final zzdbd zzc() {
        return this.zzf;
    }

    public final void zzk(zzfcf zzfcfVar) {
        this.zzg = zzfcfVar;
    }

    public static /* synthetic */ zzfcf zzd(zzcrz zzcrzVar, zzfcf zzfcfVar) {
        zzcrzVar.zzd.zza(zzfcfVar);
        return zzfcfVar;
    }

    public static /* synthetic */ o5.i zze(zzcrz zzcrzVar, zzfei zzfeiVar, zzbvo zzbvoVar) {
        zzbvoVar.zzi = zzfeiVar;
        return zzcrzVar.zzh.zze(zzbvoVar);
    }

    public final com.google.android.gms.ads.internal.client.zze zza(Throwable th) {
        return zzfdp.zzb(th, this.zzl);
    }

    public final o5.i zzf(final zzfei zzfeiVar) {
        zzffy zzffyVarZza = this.zzc.zzb(zzfgm.zzx, this.zzi.zzc()).zzf(new zzgci() { // from class: com.google.android.gms.internal.ads.zzcrv
            public final o5.i zza(Object obj) {
                return zzcrz.zze(this.zza, zzfeiVar, (zzbvo) obj);
            }
        }).zza();
        zzgdb.zzr(zzffyVarZza, new zzcrx(this), this.zzj);
        return zzffyVarZza;
    }

    public final o5.i zzg(zzbvo zzbvoVar) {
        zzffy zzffyVarZza = this.zzc.zzb(zzfgm.zzy, this.zzh.zzf(zzbvoVar)).zza();
        zzgdb.zzr(zzffyVarZza, new zzcry(this), this.zzj);
        return zzffyVarZza;
    }

    public final o5.i zzh(o5.i iVar) {
        zzfgi zzfgiVarZzf = this.zzc.zzb(zzfgm.zzd, iVar).zze(new zzffw() { // from class: com.google.android.gms.internal.ads.zzcru
            public final Object zza(Object obj) {
                zzfcf zzfcfVar = (zzfcf) obj;
                zzcrz.zzd(this.zza, zzfcfVar);
                return zzfcfVar;
            }
        }).zzf(this.zze);
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfM)).booleanValue()) {
            zzfgiVarZzf = zzfgiVarZzf.zzi(((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfN)).intValue(), TimeUnit.SECONDS);
        }
        return zzfgiVarZzf.zza();
    }

    public final o5.i zzi() {
        com.google.android.gms.ads.internal.client.zzm zzmVar = this.zzb.zzd;
        if (zzmVar.zzx == null && zzmVar.zzs == null) {
            return zzj(this.zzi.zzc());
        }
        zzfgs zzfgsVar = this.zzc;
        zzdxt zzdxtVar = this.zza;
        return zzfgc.zzc(zzdxtVar.zze(), zzfgm.zzA, zzfgsVar).zza();
    }

    public final o5.i zzj(o5.i iVar) {
        zzfcf zzfcfVar = this.zzg;
        if (zzfcfVar != null) {
            zzfgs zzfgsVar = this.zzc;
            return zzfgc.zzc(zzgdb.zzh(zzfcfVar), zzfgm.zzc, zzfgsVar).zza();
        }
        com.google.android.gms.ads.internal.zzv.zzc().zzj();
        zzfgi zzfgiVarZzb = this.zzc.zzb(zzfgm.zzc, iVar);
        final zzdym zzdymVar = this.zzk;
        Objects.requireNonNull(zzdymVar);
        return zzfgiVarZzb.zzf(new zzgci() { // from class: com.google.android.gms.internal.ads.zzcrw
            public final o5.i zza(Object obj) {
                return zzdymVar.zzc((zzbvo) obj);
            }
        }).zza();
    }
}
