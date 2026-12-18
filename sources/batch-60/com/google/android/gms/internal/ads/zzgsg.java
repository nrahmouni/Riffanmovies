package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgsg extends zzgyv implements zzhah {
    private static final zzgsg zza;
    private static volatile zzhao zzb;
    private int zzc;
    private zzgsj zzd;
    private int zze;

    public final int zza() {
        return this.zze;
    }

    static {
        zzgsg zzgsgVar = new zzgsg();
        zza = zzgsgVar;
        zzgyv.zzbZ(zzgsg.class, zzgsgVar);
    }

    public static zzgse zzb() {
        return (zzgse) zza.zzaZ();
    }

    public static zzgsg zzd(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzgsg) zzgyv.zzbr(zza, zzgxnVar, zzgyfVar);
    }

    public final zzgsj zzf() {
        zzgsj zzgsjVar = this.zzd;
        return zzgsjVar == null ? zzgsj.zzd() : zzgsjVar;
    }

    private zzgsg() {
    }

    public static /* synthetic */ void zzh(zzgsg zzgsgVar, zzgsj zzgsjVar) {
        zzgsjVar.getClass();
        zzgsgVar.zzd = zzgsjVar;
        zzgsgVar.zzc |= 1;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzgsf zzgsfVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzgsg.class) {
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
                    return new zzgse(zzgsfVar);
                }
                return new zzgsg();
            }
            return zzgyv.zzbQ(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b", new Object[]{"zzc", "zzd", "zze"});
        }
        return (byte) 1;
    }
}
