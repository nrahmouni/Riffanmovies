package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgrf extends zzgyv implements zzhah {
    private static final zzgrf zza;
    private static volatile zzhao zzb;
    private int zzc;
    private int zzd;
    private zzgxn zze = zzgxn.zzb;
    private zzgrl zzf;

    public final int zza() {
        return this.zzd;
    }

    public final zzgxn zzg() {
        return this.zze;
    }

    static {
        zzgrf zzgrfVar = new zzgrf();
        zza = zzgrfVar;
        zzgyv.zzbZ(zzgrf.class, zzgrfVar);
    }

    public static zzgrd zzb() {
        return (zzgrd) zza.zzaZ();
    }

    public static zzgrf zzd(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzgrf) zzgyv.zzbr(zza, zzgxnVar, zzgyfVar);
    }

    public static zzhao zzh() {
        return zza.zzbN();
    }

    public final zzgrl zzf() {
        zzgrl zzgrlVar = this.zzf;
        return zzgrlVar == null ? zzgrl.zzd() : zzgrlVar;
    }

    private zzgrf() {
    }

    public static /* synthetic */ void zzj(zzgrf zzgrfVar, zzgrl zzgrlVar) {
        zzgrlVar.getClass();
        zzgrfVar.zzf = zzgrlVar;
        zzgrfVar.zzc |= 1;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzgre zzgreVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzgrf.class) {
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
                    return new zzgrd(zzgreVar);
                }
                return new zzgrf();
            }
            return zzgyv.zzbQ(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003ဉ\u0000", new Object[]{"zzc", "zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
