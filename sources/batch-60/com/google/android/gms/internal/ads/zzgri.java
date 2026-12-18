package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgri extends zzgyv implements zzhah {
    private static final zzgri zza;
    private static volatile zzhao zzb;
    private int zzc;
    private int zzd;
    private zzgrl zze;

    public final int zza() {
        return this.zzd;
    }

    static {
        zzgri zzgriVar = new zzgri();
        zza = zzgriVar;
        zzgyv.zzbZ(zzgri.class, zzgriVar);
    }

    public static zzgrg zzb() {
        return (zzgrg) zza.zzaZ();
    }

    public static zzgri zzd(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzgri) zzgyv.zzbr(zza, zzgxnVar, zzgyfVar);
    }

    public final zzgrl zzf() {
        zzgrl zzgrlVar = this.zze;
        return zzgrlVar == null ? zzgrl.zzd() : zzgrlVar;
    }

    private zzgri() {
    }

    public static /* synthetic */ void zzh(zzgri zzgriVar, zzgrl zzgrlVar) {
        zzgrlVar.getClass();
        zzgriVar.zze = zzgrlVar;
        zzgriVar.zzc |= 1;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzgrh zzgrhVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzgri.class) {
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
                    return new zzgrg(zzgrhVar);
                }
                return new zzgri();
            }
            return zzgyv.zzbQ(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zzc", "zzd", "zze"});
        }
        return (byte) 1;
    }
}
