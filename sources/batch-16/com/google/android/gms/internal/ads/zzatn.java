package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzatn extends zzgyv implements zzhah {
    private static final zzatn zza;
    private static volatile zzhao zzb;
    private int zzc;
    private long zzd = -1L;
    private long zze = -1L;
    private long zzf = -1L;
    private long zzg = -1L;
    private long zzh = -1L;
    private long zzi = -1L;
    private long zzj = -1L;
    private long zzk = -1L;

    public static /* synthetic */ void zzc(zzatn zzatnVar, long j) {
        zzatnVar.zzc |= 32;
        zzatnVar.zzi = j;
    }

    public static /* synthetic */ void zzd(zzatn zzatnVar, long j) {
        zzatnVar.zzc |= 4;
        zzatnVar.zzf = j;
    }

    public static /* synthetic */ void zzf(zzatn zzatnVar, long j) {
        zzatnVar.zzc |= 1;
        zzatnVar.zzd = j;
    }

    public static /* synthetic */ void zzg(zzatn zzatnVar, long j) {
        zzatnVar.zzc |= 8;
        zzatnVar.zzg = j;
    }

    public static /* synthetic */ void zzh(zzatn zzatnVar, long j) {
        zzatnVar.zzc |= 16;
        zzatnVar.zzh = j;
    }

    static {
        zzatn zzatnVar = new zzatn();
        zza = zzatnVar;
        zzgyv.zzbZ(zzatn.class, zzatnVar);
    }

    public static zzatm zza() {
        return (zzatm) zza.zzaZ();
    }

    private zzatn() {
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
                                    synchronized (zzatn.class) {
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
                    return new zzatm(zzaugVar);
                }
                return new zzatn();
            }
            return zzgyv.zzbQ(zza, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဂ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        return (byte) 1;
    }
}
