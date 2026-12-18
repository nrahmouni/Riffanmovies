package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzfou extends zzgyv implements zzhah {
    private static final zzfou zza;
    private static volatile zzhao zzb;
    private int zzc;
    private zzgzd zzd = zzgyv.zzbG();
    private String zze = "";
    private String zzf = "";
    private String zzg = "";

    static {
        zzfou zzfouVar = new zzfou();
        zza = zzfouVar;
        zzgyv.zzbZ(zzfou.class, zzfouVar);
    }

    public static zzfos zza() {
        return (zzfos) zza.zzaZ();
    }

    public static /* synthetic */ void zzd(zzfou zzfouVar, int i) {
        zzgzd zzgzdVar = zzfouVar.zzd;
        if (!zzgzdVar.zzc()) {
            zzfouVar.zzd = zzgyv.zzbH(zzgzdVar);
        }
        zzfouVar.zzd.zzi(2);
    }

    private zzfou() {
    }

    public static /* synthetic */ void zzc(zzfou zzfouVar, String str) {
        str.getClass();
        zzfouVar.zzc |= 1;
        zzfouVar.zze = str;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzfot zzfotVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzfou.class) {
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
                    return new zzfos(zzfotVar);
                }
                return new zzfou();
            }
            return zzgyv.zzbQ(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ࠞ\u0002ဈ\u0000\u0003ဈ\u0001\u0004ဈ\u0002", new Object[]{"zzc", "zzd", zzfor.zza, "zze", "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
