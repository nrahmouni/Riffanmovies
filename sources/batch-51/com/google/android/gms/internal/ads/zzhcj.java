package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzhcj extends zzgyv implements zzhah {
    private static final zzhcj zza;
    private static volatile zzhao zzb;
    private zzgzh zzc = zzgyv.zzbK();

    static {
        zzhcj zzhcjVar = new zzhcj();
        zza = zzhcjVar;
        zzgyv.zzbZ(zzhcj.class, zzhcjVar);
    }

    public static zzhci zzc() {
        return (zzhci) zza.zzaZ();
    }

    private zzhcj() {
    }

    public static /* synthetic */ void zzf(zzhcj zzhcjVar, zzhch zzhchVar) {
        zzhchVar.getClass();
        zzgzh zzgzhVar = zzhcjVar.zzc;
        if (!zzgzhVar.zzc()) {
            zzhcjVar.zzc = zzgyv.zzbL(zzgzhVar);
        }
        zzhcjVar.zzc.add(zzhchVar);
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzhck zzhckVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzhcj.class) {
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
                    return new zzhci(zzhckVar);
                }
                return new zzhcj();
            }
            return zzgyv.zzbQ(zza, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", zzhch.class});
        }
        return (byte) 1;
    }
}
