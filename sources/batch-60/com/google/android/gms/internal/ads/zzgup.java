package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgup extends zzgyv implements zzhah {
    private static final zzgup zza;
    private static volatile zzhao zzb;
    private int zzc;
    private int zzd;
    private zzgus zze;

    public final int zza() {
        return this.zzd;
    }

    static {
        zzgup zzgupVar = new zzgup();
        zza = zzgupVar;
        zzgyv.zzbZ(zzgup.class, zzgupVar);
    }

    public static zzgun zzb() {
        return (zzgun) zza.zzaZ();
    }

    public static zzgup zzd(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzgup) zzgyv.zzbr(zza, zzgxnVar, zzgyfVar);
    }

    public static zzhao zzg() {
        return zza.zzbN();
    }

    public final zzgus zzf() {
        zzgus zzgusVar = this.zze;
        return zzgusVar == null ? zzgus.zzd() : zzgusVar;
    }

    private zzgup() {
    }

    public static /* synthetic */ void zzh(zzgup zzgupVar, zzgus zzgusVar) {
        zzgusVar.getClass();
        zzgupVar.zze = zzgusVar;
        zzgupVar.zzc |= 1;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzguo zzguoVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzgup.class) {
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
                    return new zzgun(zzguoVar);
                }
                return new zzgup();
            }
            return zzgyv.zzbQ(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zzc", "zzd", "zze"});
        }
        return (byte) 1;
    }
}
