package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgrr extends zzgyv implements zzhah {
    private static final zzgrr zza;
    private static volatile zzhao zzb;
    private int zzc;
    private zzgrx zzd;
    private zzgti zze;

    static {
        zzgrr zzgrrVar = new zzgrr();
        zza = zzgrrVar;
        zzgyv.zzbZ(zzgrr.class, zzgrrVar);
    }

    public static zzgrp zza() {
        return (zzgrp) zza.zzaZ();
    }

    public static zzgrr zzc(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzgrr) zzgyv.zzbr(zza, zzgxnVar, zzgyfVar);
    }

    public final zzgrx zzd() {
        zzgrx zzgrxVar = this.zzd;
        return zzgrxVar == null ? zzgrx.zzd() : zzgrxVar;
    }

    public final zzgti zzf() {
        zzgti zzgtiVar = this.zze;
        return zzgtiVar == null ? zzgti.zzf() : zzgtiVar;
    }

    private zzgrr() {
    }

    public static /* synthetic */ void zzg(zzgrr zzgrrVar, zzgrx zzgrxVar) {
        zzgrxVar.getClass();
        zzgrrVar.zzd = zzgrxVar;
        zzgrrVar.zzc |= 1;
    }

    public static /* synthetic */ void zzh(zzgrr zzgrrVar, zzgti zzgtiVar) {
        zzgtiVar.getClass();
        zzgrrVar.zze = zzgtiVar;
        zzgrrVar.zzc |= 2;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzgrq zzgrqVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzgrr.class) {
                                        zzgyqVar = zzb;
                                        if (zzgyqVar == null) {
                                            zzgyqVar = new zzgyq(zza);
                                            zzb = zzgyqVar;
                                        }
                                    }
                                }
                                return zzgyqVar;
                            }
                            throw null;
                        }
                        return zza;
                    }
                    return new zzgrp(zzgrqVar);
                }
                return new zzgrr();
            }
            return zzgyv.zzbQ(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzc", "zzd", "zze"});
        }
        return (byte) 1;
    }
}
