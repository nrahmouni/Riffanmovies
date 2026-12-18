package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzguz extends zzgyv implements zzhah {
    private static final zzguz zza;
    private static volatile zzhao zzb;
    private int zzc;
    private int zzd;
    private zzgvf zze;
    private zzgxn zzf = zzgxn.zzb;

    public final int zza() {
        return this.zzd;
    }

    public final zzgxn zzg() {
        return this.zzf;
    }

    static {
        zzguz zzguzVar = new zzguz();
        zza = zzguzVar;
        zzgyv.zzbZ(zzguz.class, zzguzVar);
    }

    public static zzgux zzb() {
        return (zzgux) zza.zzaZ();
    }

    public static zzguz zzd(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzguz) zzgyv.zzbr(zza, zzgxnVar, zzgyfVar);
    }

    public final zzgvf zzf() {
        zzgvf zzgvfVar = this.zze;
        return zzgvfVar == null ? zzgvf.zzd() : zzgvfVar;
    }

    private zzguz() {
    }

    public static /* synthetic */ void zzi(zzguz zzguzVar, zzgvf zzgvfVar) {
        zzgvfVar.getClass();
        zzguzVar.zze = zzgvfVar;
        zzguzVar.zzc |= 1;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzguy zzguyVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzguz.class) {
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
                    return new zzgux(zzguyVar);
                }
                return new zzguz();
            }
            return zzgyv.zzbQ(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zzc", "zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
