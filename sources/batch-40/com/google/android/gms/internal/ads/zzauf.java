package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzauf extends zzgyv implements zzhah {
    private static final zzauf zza;
    private static volatile zzhao zzb;
    private int zzc;
    private zzgzh zzd = zzgyv.zzbK();
    private zzgxn zze = zzgxn.zzb;
    private int zzf = 1;
    private int zzg = 1;

    public static /* synthetic */ void zzd(zzauf zzaufVar, zzgxn zzgxnVar) {
        zzaufVar.zzc |= 1;
        zzaufVar.zze = zzgxnVar;
    }

    public static /* synthetic */ void zzf(zzauf zzaufVar, int i) {
        zzaufVar.zzg = i - 1;
        zzaufVar.zzc |= 4;
    }

    public static /* synthetic */ void zzg(zzauf zzaufVar, int i) {
        zzaufVar.zzf = 4;
        zzaufVar.zzc |= 2;
    }

    static {
        zzauf zzaufVar = new zzauf();
        zza = zzaufVar;
        zzgyv.zzbZ(zzauf.class, zzaufVar);
    }

    public static zzaue zza() {
        return (zzaue) zza.zzaZ();
    }

    public static /* synthetic */ void zzc(zzauf zzaufVar, zzgxn zzgxnVar) {
        zzgzh zzgzhVar = zzaufVar.zzd;
        if (!zzgzhVar.zzc()) {
            zzaufVar.zzd = zzgyv.zzbL(zzgzhVar);
        }
        zzaufVar.zzd.add(zzgxnVar);
    }

    private zzauf() {
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzaug zzaugVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzauf.class) {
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
                    return new zzaue(zzaugVar);
                }
                return new zzauf();
            }
            return zzgyv.zzbQ(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001c\u0002ည\u0000\u0003᠌\u0001\u0004᠌\u0002", new Object[]{"zzc", "zzd", "zze", "zzf", zzatz.zza, "zzg", zzatv.zza});
        }
        return (byte) 1;
    }
}
