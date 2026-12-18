package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgro extends zzgyv implements zzhah {
    private static final zzgro zza;
    private static volatile zzhao zzb;
    private int zzc;
    private int zzd;
    private zzgru zze;
    private zzgtf zzf;

    public final int zza() {
        return this.zzd;
    }

    static {
        zzgro zzgroVar = new zzgro();
        zza = zzgroVar;
        zzgyv.zzbZ(zzgro.class, zzgroVar);
    }

    public static zzgrm zzb() {
        return (zzgrm) zza.zzaZ();
    }

    public static zzgro zzd(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzgro) zzgyv.zzbr(zza, zzgxnVar, zzgyfVar);
    }

    public static zzhao zzh() {
        return zza.zzbN();
    }

    public final zzgru zzf() {
        zzgru zzgruVar = this.zze;
        return zzgruVar == null ? zzgru.zzd() : zzgruVar;
    }

    public final zzgtf zzg() {
        zzgtf zzgtfVar = this.zzf;
        return zzgtfVar == null ? zzgtf.zzd() : zzgtfVar;
    }

    private zzgro() {
    }

    public static /* synthetic */ void zzi(zzgro zzgroVar, zzgru zzgruVar) {
        zzgruVar.getClass();
        zzgroVar.zze = zzgruVar;
        zzgroVar.zzc |= 1;
    }

    public static /* synthetic */ void zzj(zzgro zzgroVar, zzgtf zzgtfVar) {
        zzgtfVar.getClass();
        zzgroVar.zzf = zzgtfVar;
        zzgroVar.zzc |= 2;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzgrn zzgrnVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzgro.class) {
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
                    return new zzgrm(zzgrnVar);
                }
                return new zzgro();
            }
            return zzgyv.zzbQ(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zzc", "zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
