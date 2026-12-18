package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgti extends zzgyv implements zzhah {
    private static final zzgti zza;
    private static volatile zzhao zzb;
    private int zzc;
    private zzgtl zzd;
    private int zze;
    private int zzf;

    public static zzgti zzf() {
        return zza;
    }

    public final int zza() {
        return this.zze;
    }

    public final int zzb() {
        return this.zzf;
    }

    static {
        zzgti zzgtiVar = new zzgti();
        zza = zzgtiVar;
        zzgyv.zzbZ(zzgti.class, zzgtiVar);
    }

    public static zzgtg zzc() {
        return (zzgtg) zza.zzaZ();
    }

    public static zzgti zzg(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzgti) zzgyv.zzbr(zza, zzgxnVar, zzgyfVar);
    }

    public final zzgtl zzh() {
        zzgtl zzgtlVar = this.zzd;
        return zzgtlVar == null ? zzgtl.zzf() : zzgtlVar;
    }

    private zzgti() {
    }

    public static /* synthetic */ void zzj(zzgti zzgtiVar, zzgtl zzgtlVar) {
        zzgtlVar.getClass();
        zzgtiVar.zzd = zzgtlVar;
        zzgtiVar.zzc |= 1;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzgth zzgthVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzgti.class) {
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
                    return new zzgtg(zzgthVar);
                }
                return new zzgti();
            }
            return zzgyv.zzbQ(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\u000b", new Object[]{"zzc", "zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
