package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzhex extends zzgyv implements zzhah {
    private static final zzhex zza;
    private static volatile zzhao zzb;
    private int zzc;
    private int zzd;
    private int zzg;
    private String zze = "";
    private zzgzd zzf = zzgyv.zzbG();
    private zzgzh zzh = zzgyv.zzbK();
    private zzgxn zzi = zzgxn.zzb;

    static {
        zzhex zzhexVar = new zzhex();
        zza = zzhexVar;
        zzgyv.zzbZ(zzhex.class, zzhexVar);
    }

    private zzhex() {
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzhfe zzhfeVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzhex.class) {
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
                    return new zzhew(zzhfeVar);
                }
                return new zzhex();
            }
            return zzgyv.zzbQ(zza, "\u0001\u0006\u0000\u0001\u0001\u0007\u0006\u0000\u0002\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u0016\u0005င\u0002\u0006\u001b\u0007ည\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", zzhev.class, "zzi"});
        }
        return (byte) 1;
    }
}
