package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgtf extends zzgyv implements zzhah {
    private static final zzgtf zza;
    private static volatile zzhao zzb;
    private int zzc;
    private int zzd;
    private zzgtl zze;
    private zzgxn zzf = zzgxn.zzb;

    public static zzgtf zzd() {
        return zza;
    }

    public final int zza() {
        return this.zzd;
    }

    public final zzgxn zzh() {
        return this.zzf;
    }

    static {
        zzgtf zzgtfVar = new zzgtf();
        zza = zzgtfVar;
        zzgyv.zzbZ(zzgtf.class, zzgtfVar);
    }

    public static zzgtd zzb() {
        return (zzgtd) zza.zzaZ();
    }

    public static zzgtf zzf(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzgtf) zzgyv.zzbr(zza, zzgxnVar, zzgyfVar);
    }

    public static zzhao zzi() {
        return zza.zzbN();
    }

    public final zzgtl zzg() {
        zzgtl zzgtlVar = this.zze;
        return zzgtlVar == null ? zzgtl.zzf() : zzgtlVar;
    }

    private zzgtf() {
    }

    public static /* synthetic */ void zzk(zzgtf zzgtfVar, zzgtl zzgtlVar) {
        zzgtlVar.getClass();
        zzgtfVar.zze = zzgtlVar;
        zzgtfVar.zzc |= 1;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzgte zzgteVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzgtf.class) {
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
                    return new zzgtd(zzgteVar);
                }
                return new zzgtf();
            }
            return zzgyv.zzbQ(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zzc", "zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
