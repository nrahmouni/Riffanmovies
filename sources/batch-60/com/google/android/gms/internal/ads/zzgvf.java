package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgvf extends zzgyv implements zzhah {
    private static final zzgvf zza;
    private static volatile zzhao zzb;
    private int zzc;

    public static zzgvf zzd() {
        return zza;
    }

    public final int zza() {
        return this.zzc;
    }

    static {
        zzgvf zzgvfVar = new zzgvf();
        zza = zzgvfVar;
        zzgyv.zzbZ(zzgvf.class, zzgvfVar);
    }

    public static zzgvd zzb() {
        return (zzgvd) zza.zzaZ();
    }

    private zzgvf() {
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzgve zzgveVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzgvf.class) {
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
                    return new zzgvd(zzgveVar);
                }
                return new zzgvf();
            }
            return zzgyv.zzbQ(zza, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zzc"});
        }
        return (byte) 1;
    }
}
