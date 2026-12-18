package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzfoy extends zzgyv implements zzhah {
    private static final zzfoy zza;
    private static volatile zzhao zzb;
    private int zzc;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private zzfou zzg;

    public static /* synthetic */ void zzf(zzfoy zzfoyVar, int i) {
        zzfoyVar.zzd = 1;
        zzfoyVar.zzc = 1 | zzfoyVar.zzc;
    }

    static {
        zzfoy zzfoyVar = new zzfoy();
        zza = zzfoyVar;
        zzgyv.zzbZ(zzfoy.class, zzfoyVar);
    }

    public static zzfov zza() {
        return (zzfov) zza.zzaZ();
    }

    private zzfoy() {
    }

    public static /* synthetic */ void zzc(zzfoy zzfoyVar, String str) {
        str.getClass();
        zzfoyVar.zzc |= 2;
        zzfoyVar.zze = str;
    }

    public static /* synthetic */ void zzd(zzfoy zzfoyVar, zzfou zzfouVar) {
        zzfouVar.getClass();
        zzfoyVar.zzg = zzfouVar;
        zzfoyVar.zzc |= 8;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzfox zzfoxVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzfoy.class) {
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
                    return new zzfov(zzfoxVar);
                }
                return new zzfoy();
            }
            return zzgyv.zzbQ(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဉ\u0003", new Object[]{"zzc", "zzd", zzfow.zza, "zze", "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
