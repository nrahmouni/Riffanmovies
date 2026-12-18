package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzguj extends zzgyv implements zzhah {
    private static final zzguj zza;
    private static volatile zzhao zzb;
    private int zzc;
    private int zzd;
    private zzgum zze;

    public final int zza() {
        return this.zzd;
    }

    static {
        zzguj zzgujVar = new zzguj();
        zza = zzgujVar;
        zzgyv.zzbZ(zzguj.class, zzgujVar);
    }

    public static zzguh zzb() {
        return (zzguh) zza.zzaZ();
    }

    public static zzguj zzd(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzguj) zzgyv.zzbr(zza, zzgxnVar, zzgyfVar);
    }

    public static zzhao zzg() {
        return zza.zzbN();
    }

    public final zzgum zzf() {
        zzgum zzgumVar = this.zze;
        return zzgumVar == null ? zzgum.zzc() : zzgumVar;
    }

    private zzguj() {
    }

    public static /* synthetic */ void zzh(zzguj zzgujVar, zzgum zzgumVar) {
        zzgumVar.getClass();
        zzgujVar.zze = zzgumVar;
        zzgujVar.zzc |= 1;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzgui zzguiVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzguj.class) {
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
                    return new zzguh(zzguiVar);
                }
                return new zzguj();
            }
            return zzgyv.zzbQ(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zzc", "zzd", "zze"});
        }
        return (byte) 1;
    }
}
