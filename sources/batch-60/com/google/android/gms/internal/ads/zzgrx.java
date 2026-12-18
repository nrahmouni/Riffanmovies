package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgrx extends zzgyv implements zzhah {
    private static final zzgrx zza;
    private static volatile zzhao zzb;
    private int zzc;
    private zzgsa zzd;
    private int zze;

    public static zzgrx zzd() {
        return zza;
    }

    public final int zza() {
        return this.zze;
    }

    static {
        zzgrx zzgrxVar = new zzgrx();
        zza = zzgrxVar;
        zzgyv.zzbZ(zzgrx.class, zzgrxVar);
    }

    public static zzgrv zzb() {
        return (zzgrv) zza.zzaZ();
    }

    public final zzgsa zzf() {
        zzgsa zzgsaVar = this.zzd;
        return zzgsaVar == null ? zzgsa.zzd() : zzgsaVar;
    }

    private zzgrx() {
    }

    public static /* synthetic */ void zzh(zzgrx zzgrxVar, zzgsa zzgsaVar) {
        zzgsaVar.getClass();
        zzgrxVar.zzd = zzgsaVar;
        zzgrxVar.zzc |= 1;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzgrw zzgrwVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzgrx.class) {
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
                    return new zzgrv(zzgrwVar);
                }
                return new zzgrx();
            }
            return zzgyv.zzbQ(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b", new Object[]{"zzc", "zzd", "zze"});
        }
        return (byte) 1;
    }
}
