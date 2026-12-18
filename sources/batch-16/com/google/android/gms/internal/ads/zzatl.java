package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzatl extends zzgyv implements zzhah {
    private static final zzatl zza;
    private static volatile zzhao zzb;
    private int zzc;
    private long zzw;
    private long zzx;
    private long zzd = -1L;
    private long zze = -1L;
    private long zzf = -1L;
    private long zzg = -1L;
    private long zzh = -1L;
    private long zzi = -1L;
    private int zzj = zzbch$zzq.zzf;
    private long zzk = -1L;
    private long zzl = -1L;
    private long zzm = -1L;
    private int zzn = zzbch$zzq.zzf;
    private long zzo = -1L;
    private long zzp = -1L;
    private long zzu = -1L;
    private long zzv = -1L;
    private long zzy = -1L;
    private long zzz = -1L;
    private long zzA = -1L;
    private long zzB = -1L;

    public static /* synthetic */ void zzc(zzatl zzatlVar) {
        zzatlVar.zzc &= -9;
        zzatlVar.zzg = -1L;
    }

    public static /* synthetic */ void zzd(zzatl zzatlVar, long j) {
        zzatlVar.zzc |= 8;
        zzatlVar.zzg = j;
    }

    public static /* synthetic */ void zzf(zzatl zzatlVar, long j) {
        zzatlVar.zzc |= 32;
        zzatlVar.zzi = j;
    }

    public static /* synthetic */ void zzg(zzatl zzatlVar, long j) {
        zzatlVar.zzc |= 4096;
        zzatlVar.zzp = j;
    }

    public static /* synthetic */ void zzh(zzatl zzatlVar, long j) {
        zzatlVar.zzc |= 512;
        zzatlVar.zzm = j;
    }

    public static /* synthetic */ void zzi(zzatl zzatlVar, long j) {
        zzatlVar.zzc |= 2048;
        zzatlVar.zzo = j;
    }

    public static /* synthetic */ void zzj(zzatl zzatlVar, long j) {
        zzatlVar.zzc |= 4;
        zzatlVar.zzf = j;
    }

    public static /* synthetic */ void zzk(zzatl zzatlVar, long j) {
        zzatlVar.zzc |= 16;
        zzatlVar.zzh = j;
    }

    public static /* synthetic */ void zzl(zzatl zzatlVar, long j) {
        zzatlVar.zzc |= 128;
        zzatlVar.zzk = j;
    }

    public static /* synthetic */ void zzm(zzatl zzatlVar, long j) {
        zzatlVar.zzc |= 131072;
        zzatlVar.zzy = j;
    }

    public static /* synthetic */ void zzn(zzatl zzatlVar, long j) {
        zzatlVar.zzc |= 1;
        zzatlVar.zzd = j;
    }

    public static /* synthetic */ void zzo(zzatl zzatlVar, long j) {
        zzatlVar.zzc |= 262144;
        zzatlVar.zzz = j;
    }

    public static /* synthetic */ void zzp(zzatl zzatlVar, long j) {
        zzatlVar.zzc |= 2;
        zzatlVar.zze = j;
    }

    public static /* synthetic */ void zzq(zzatl zzatlVar, long j) {
        zzatlVar.zzc |= 256;
        zzatlVar.zzl = j;
    }

    public static /* synthetic */ void zzr(zzatl zzatlVar, long j) {
        zzatlVar.zzc |= 32768;
        zzatlVar.zzw = j;
    }

    public static /* synthetic */ void zzs(zzatl zzatlVar, long j) {
        zzatlVar.zzc |= 65536;
        zzatlVar.zzx = j;
    }

    public static /* synthetic */ void zzt(zzatl zzatlVar, long j) {
        zzatlVar.zzc |= 8192;
        zzatlVar.zzu = j;
    }

    public static /* synthetic */ void zzu(zzatl zzatlVar, long j) {
        zzatlVar.zzc |= 16384;
        zzatlVar.zzv = j;
    }

    public static /* synthetic */ void zzv(zzatl zzatlVar, int i) {
        zzatlVar.zzn = i - 1;
        zzatlVar.zzc |= 1024;
    }

    public static /* synthetic */ void zzw(zzatl zzatlVar, int i) {
        zzatlVar.zzj = i - 1;
        zzatlVar.zzc |= 64;
    }

    static {
        zzatl zzatlVar = new zzatl();
        zza = zzatlVar;
        zzgyv.zzbZ(zzatl.class, zzatlVar);
    }

    public static zzatk zza() {
        return (zzatk) zza.zzaZ();
    }

    private zzatl() {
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
                                    synchronized (zzatl.class) {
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
                    return new zzatk(zzaugVar);
                }
                return new zzatl();
            }
            zzgzb zzgzbVar = zzatw.zza;
            return zzgyv.zzbQ(zza, "\u0001\u0015\u0000\u0001\u0001\u0015\u0015\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007᠌\u0006\bဂ\u0007\tဂ\b\nဂ\t\u000b᠌\n\fဂ\u000b\rဂ\f\u000eဂ\r\u000fဂ\u000e\u0010ဂ\u000f\u0011ဂ\u0010\u0012ဂ\u0011\u0013ဂ\u0012\u0014ဂ\u0013\u0015ဂ\u0014", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", zzgzbVar, "zzk", "zzl", "zzm", "zzn", zzgzbVar, "zzo", "zzp", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB"});
        }
        return (byte) 1;
    }
}
