package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgus extends zzgyv implements zzhah {
    private static final zzgus zza;
    private static volatile zzhao zzb;
    private int zzc;
    private String zzd = "";
    private zzgtt zze;

    public static zzgus zzd() {
        return zza;
    }

    public final String zzg() {
        return this.zzd;
    }

    static {
        zzgus zzgusVar = new zzgus();
        zza = zzgusVar;
        zzgyv.zzbZ(zzgus.class, zzgusVar);
    }

    public static zzguq zzb() {
        return (zzguq) zza.zzaZ();
    }

    public static zzgus zzf(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzgus) zzgyv.zzbr(zza, zzgxnVar, zzgyfVar);
    }

    public final zzgtt zza() {
        zzgtt zzgttVar = this.zze;
        return zzgttVar == null ? zzgtt.zzd() : zzgttVar;
    }

    private zzgus() {
    }

    public static /* synthetic */ void zzh(zzgus zzgusVar, zzgtt zzgttVar) {
        zzgttVar.getClass();
        zzgusVar.zze = zzgttVar;
        zzgusVar.zzc |= 1;
    }

    public static /* synthetic */ void zzi(zzgus zzgusVar, String str) {
        str.getClass();
        zzgusVar.zzd = str;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzgur zzgurVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzgus.class) {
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
                    return new zzguq(zzgurVar);
                }
                return new zzgus();
            }
            return zzgyv.zzbQ(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"zzc", "zzd", "zze"});
        }
        return (byte) 1;
    }
}
