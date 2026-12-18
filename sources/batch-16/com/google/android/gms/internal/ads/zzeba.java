package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzeba implements zzfgt {
    private final zzeao zza;
    private final zzeas zzb;

    public zzeba(zzeao zzeaoVar, zzeas zzeasVar) {
        this.zza = zzeaoVar;
        this.zzb = zzeasVar;
    }

    public final void zzdE(zzfgm zzfgmVar, String str) {
    }

    public final void zzd(zzfgm zzfgmVar, String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzgq)).booleanValue() && zzfgm.zzd == zzfgmVar) {
            zzeao zzeaoVar = this.zza;
            if (zzeaoVar.zzc() != 0) {
                zzeaoVar.zzf(com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - zzeaoVar.zzc());
            }
        }
    }

    public final void zzdF(zzfgm zzfgmVar, String str, Throwable th) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzgq)).booleanValue() && zzfgm.zzd == zzfgmVar) {
            zzeao zzeaoVar = this.zza;
            if (zzeaoVar.zzc() != 0) {
                zzeaoVar.zzf(com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - zzeaoVar.zzc());
            }
        }
    }

    public final void zzdG(zzfgm zzfgmVar, String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzgq)).booleanValue()) {
            if (zzfgm.zzd == zzfgmVar) {
                this.zza.zzg(com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime());
                return;
            }
            if (zzfgm.zzA == zzfgmVar || zzfgm.zzc == zzfgmVar) {
                zzeao zzeaoVar = this.zza;
                zzeaoVar.zzh(com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime());
                final zzeas zzeasVar = this.zzb;
                final long jZzd = zzeaoVar.zzd();
                zzeasVar.zza.zza(new zzffw() { // from class: com.google.android.gms.internal.ads.zzear
                    public final Object zza(Object obj) {
                        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                        if (zzeasVar.zzf()) {
                            return null;
                        }
                        long j = jZzd;
                        zzbch.zzaf.zza.zza zzaVarZzn = zzbch.zzaf.zza.zzn();
                        zzaVarZzn.zzP(j);
                        byte[] bArrZzaV = ((zzbch.zzaf.zza) zzaVarZzn.zzbn()).zzaV();
                        zzeaz.zzf(sQLiteDatabase, false, false);
                        zzeaz.zzc(sQLiteDatabase, j, bArrZzaV);
                        return null;
                    }
                });
            }
        }
    }
}
