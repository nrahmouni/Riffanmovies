package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzasz extends zzgyv implements zzhah {
    private static final zzasz zza;
    private static volatile zzhao zzb;
    private int zzc;
    private long zzd = -1L;
    private int zze = zzbch$zzq.zzf;
    private int zzf = zzbch$zzq.zzf;

    static {
        zzasz zzaszVar = new zzasz();
        zza = zzaszVar;
        zzgyv.zzbZ(zzasz.class, zzaszVar);
    }

    private zzasz() {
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
                                    synchronized (zzasz.class) {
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
                    return new zzasy(zzaugVar);
                }
                return new zzasz();
            }
            zzgzb zzgzbVar = zzatw.zza;
            return zzgyv.zzbQ(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzc", "zzd", "zze", zzgzbVar, "zzf", zzgzbVar});
        }
        return (byte) 1;
    }
}
