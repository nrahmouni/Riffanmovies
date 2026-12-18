package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzhcw extends zzgyv implements zzhah {
    private static final zzhcw zza;
    private static volatile zzhao zzb;
    private int zzc;
    private String zzd = "";

    public static /* synthetic */ void zzf(zzhcw zzhcwVar, String str) {
        zzhcwVar.zzc |= 1;
        zzhcwVar.zzd = str;
    }

    static {
        zzhcw zzhcwVar = new zzhcw();
        zza = zzhcwVar;
        zzgyv.zzbZ(zzhcw.class, zzhcwVar);
    }

    public static zzhcv zzc() {
        return (zzhcv) zza.zzaZ();
    }

    private zzhcw() {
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
                                    synchronized (zzhcw.class) {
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
                    return new zzhcv(zzhfeVar);
                }
                return new zzhcw();
            }
            return zzgyv.zzbQ(zza, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzc", "zzd"});
        }
        return (byte) 1;
    }
}
