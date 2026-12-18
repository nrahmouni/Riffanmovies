package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzayq extends zzgyv implements zzhah {
    private static final zzayq zza;
    private static volatile zzhao zzb;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private long zzf;
    private long zzg;
    private long zzh;

    public static zzayq zzg() {
        return zza;
    }

    public static /* synthetic */ void zzm(zzayq zzayqVar, long j) {
        zzayqVar.zzc |= 8;
        zzayqVar.zzg = j;
    }

    public static /* synthetic */ void zzn(zzayq zzayqVar, long j) {
        zzayqVar.zzc |= 4;
        zzayqVar.zzf = j;
    }

    public static /* synthetic */ void zzo(zzayq zzayqVar, long j) {
        zzayqVar.zzc |= 16;
        zzayqVar.zzh = j;
    }

    public final long zza() {
        return this.zzg;
    }

    public final long zzb() {
        return this.zzf;
    }

    public final long zzc() {
        return this.zzh;
    }

    public final String zzj() {
        return this.zze;
    }

    public final String zzk() {
        return this.zzd;
    }

    static {
        zzayq zzayqVar = new zzayq();
        zza = zzayqVar;
        zzgyv.zzbZ(zzayq.class, zzayqVar);
    }

    public static zzayo zzd() {
        return (zzayo) zza.zzaZ();
    }

    public static zzayq zzh(zzgxn zzgxnVar) throws zzgzk {
        return (zzayq) zzgyv.zzbm(zza, zzgxnVar);
    }

    public static zzayq zzi(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzayq) zzgyv.zzbr(zza, zzgxnVar, zzgyfVar);
    }

    private zzayq() {
    }

    public static /* synthetic */ void zzl(zzayq zzayqVar, String str) {
        str.getClass();
        zzayqVar.zzc |= 2;
        zzayqVar.zze = str;
    }

    public static /* synthetic */ void zzp(zzayq zzayqVar, String str) {
        str.getClass();
        zzayqVar.zzc |= 1;
        zzayqVar.zzd = str;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzayp zzaypVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzayq.class) {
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
                    return new zzayo(zzaypVar);
                }
                return new zzayq();
            }
            return zzgyv.zzbQ(zza, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဃ\u0002\u0004ဃ\u0003\u0005ဃ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
