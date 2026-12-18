package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgtb extends zzgyv implements zzhah {
    private static final zzgtb zza;
    private static volatile zzhao zzb;

    public static zzgtb zzb() {
        return zza;
    }

    static {
        zzgtb zzgtbVar = new zzgtb();
        zza = zzgtbVar;
        zzgyv.zzbZ(zzgtb.class, zzgtbVar);
    }

    public static zzgtb zzc(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzgtb) zzgyv.zzbr(zza, zzgxnVar, zzgyfVar);
    }

    private zzgtb() {
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            zzgta zzgtaVar = null;
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzgtb.class) {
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
                    return new zzgsz(zzgtaVar);
                }
                return new zzgtb();
            }
            return zzgyv.zzbQ(zza, "\u0000\u0000", null);
        }
        return (byte) 1;
    }
}
