package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzfhy extends zzgyv implements zzhah {
    private static final zzfhy zza;
    private static volatile zzhao zzb;
    private zzgzh zzc = zzgyv.zzbK();

    static {
        zzfhy zzfhyVar = new zzfhy();
        zza = zzfhyVar;
        zzgyv.zzbZ(zzfhy.class, zzfhyVar);
    }

    public static zzfhu zzb() {
        return (zzfhu) zza.zzaZ();
    }

    public final int zza() {
        return this.zzc.size();
    }

    private zzfhy() {
    }

    public static /* synthetic */ void zzd(zzfhy zzfhyVar, zzfhw zzfhwVar) {
        zzfhwVar.getClass();
        zzgzh zzgzhVar = zzfhyVar.zzc;
        if (!zzgzhVar.zzc()) {
            zzfhyVar.zzc = zzgyv.zzbL(zzgzhVar);
        }
        zzfhyVar.zzc.add(zzfhwVar);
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
                                    synchronized (zzfhy.class) {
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
                    return new zzfhu(zzfhxVar);
                }
                return new zzfhy();
            }
            return zzgyv.zzbQ(zza, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", zzfhw.class});
        }
        return (byte) 1;
    }
}
