package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzfhw extends zzgyv implements zzhah {
    private static final zzfhw zza;
    private static volatile zzhao zzb;
    private int zzc;
    private zzfht zzd;

    static {
        zzfhw zzfhwVar = new zzfhw();
        zza = zzfhwVar;
        zzgyv.zzbZ(zzfhw.class, zzfhwVar);
    }

    public static zzfhv zza() {
        return (zzfhv) zza.zzaZ();
    }

    private zzfhw() {
    }

    public static /* synthetic */ void zzc(zzfhw zzfhwVar, zzfht zzfhtVar) {
        zzfhtVar.getClass();
        zzfhwVar.zzd = zzfhtVar;
        zzfhwVar.zzc |= 1;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzfhx zzfhxVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzfhw.class) {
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
                    return new zzfhv(zzfhxVar);
                }
                return new zzfhw();
            }
            return zzgyv.zzbQ(zza, "\u0004\u0001\u0000\u0001\u0006\u0006\u0001\u0000\u0000\u0000\u0006ဉ\u0000", new Object[]{"zzc", "zzd"});
        }
        return (byte) 1;
    }
}
