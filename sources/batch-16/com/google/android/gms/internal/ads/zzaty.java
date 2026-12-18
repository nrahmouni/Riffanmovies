package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzaty extends zzgyv implements zzhah {
    private static final zzaty zza;
    private static volatile zzhao zzb;
    private int zzc;
    private long zzf;
    private long zzh;
    private long zzi;
    private String zzd = "";
    private String zze = "";
    private String zzg = "D";

    public static /* synthetic */ void zzc(zzaty zzatyVar, String str) {
        zzatyVar.zzc |= 1;
        zzatyVar.zzd = "0.460000000";
    }

    public static /* synthetic */ void zzg(zzaty zzatyVar, long j) {
        zzatyVar.zzc |= 4;
        zzatyVar.zzf = j;
    }

    public static /* synthetic */ void zzh(zzaty zzatyVar, long j) {
        zzatyVar.zzc |= 32;
        zzatyVar.zzi = j;
    }

    public static /* synthetic */ void zzi(zzaty zzatyVar, long j) {
        zzatyVar.zzc |= 16;
        zzatyVar.zzh = j;
    }

    static {
        zzaty zzatyVar = new zzaty();
        zza = zzatyVar;
        zzgyv.zzbZ(zzaty.class, zzatyVar);
    }

    public static zzatx zza() {
        return (zzatx) zza.zzaZ();
    }

    private zzaty() {
    }

    public static /* synthetic */ void zzd(zzaty zzatyVar, String str) {
        str.getClass();
        zzatyVar.zzc |= 2;
        zzatyVar.zze = str;
    }

    public static /* synthetic */ void zzf(zzaty zzatyVar, String str) {
        str.getClass();
        zzatyVar.zzc |= 8;
        zzatyVar.zzg = str;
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
                                    synchronized (zzaty.class) {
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
                    return new zzatx(zzaugVar);
                }
                return new zzaty();
            }
            return zzgyv.zzbQ(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ဈ\u0003\u0005ဂ\u0004\u0006ဂ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
