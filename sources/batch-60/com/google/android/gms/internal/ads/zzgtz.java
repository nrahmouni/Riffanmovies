package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgtz extends zzgyv implements zzhah {
    private static final zzgtz zza;
    private static volatile zzhao zzb;
    private int zzc;
    private zzgtp zzd;
    private int zze;
    private int zzf;
    private int zzg;

    public final int zza() {
        return this.zzf;
    }

    public final zzgut zzf() {
        zzgut zzgutVarZzb = zzgut.zzb(this.zzg);
        return zzgutVarZzb == null ? zzgut.UNRECOGNIZED : zzgutVarZzb;
    }

    public final boolean zzj() {
        return (this.zzc & 1) != 0;
    }

    public final int zzk() {
        int i = this.zze;
        int i2 = 3;
        if (i == 0) {
            i2 = 2;
        } else if (i != 1) {
            if (i != 2) {
                i2 = i != 3 ? 0 : 5;
            } else {
                i2 = 4;
            }
        }
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }

    static {
        zzgtz zzgtzVar = new zzgtz();
        zza = zzgtzVar;
        zzgyv.zzbZ(zzgtz.class, zzgtzVar);
    }

    public static zzgty zzc() {
        return (zzgty) zza.zzaZ();
    }

    public final zzgtp zzb() {
        zzgtp zzgtpVar = this.zzd;
        return zzgtpVar == null ? zzgtp.zzd() : zzgtpVar;
    }

    private zzgtz() {
    }

    public static /* synthetic */ void zzg(zzgtz zzgtzVar, zzgtp zzgtpVar) {
        zzgtpVar.getClass();
        zzgtzVar.zzd = zzgtpVar;
        zzgtzVar.zzc |= 1;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzgua zzguaVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzgtz.class) {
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
                    return new zzgty(zzguaVar);
                }
                return new zzgtz();
            }
            return zzgyv.zzbQ(zza, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
