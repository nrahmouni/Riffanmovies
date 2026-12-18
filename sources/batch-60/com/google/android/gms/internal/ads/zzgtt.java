package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgtt extends zzgyv implements zzhah {
    private static final zzgtt zza;
    private static volatile zzhao zzb;
    private String zzc = "";
    private zzgxn zzd = zzgxn.zzb;
    private int zze;

    public static zzgtt zzd() {
        return zza;
    }

    public final zzgut zzg() {
        zzgut zzgutVarZzb = zzgut.zzb(this.zze);
        return zzgutVarZzb == null ? zzgut.UNRECOGNIZED : zzgutVarZzb;
    }

    public final zzgxn zzh() {
        return this.zzd;
    }

    public final String zzi() {
        return this.zzc;
    }

    static {
        zzgtt zzgttVar = new zzgtt();
        zza = zzgttVar;
        zzgyv.zzbZ(zzgtt.class, zzgttVar);
    }

    public static zzgtr zza() {
        return (zzgtr) zza.zzaZ();
    }

    public static zzgtr zzb(zzgtt zzgttVar) {
        return (zzgtr) zza.zzba(zzgttVar);
    }

    public static zzgtt zzf(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzgtt) zzgyv.zzbx(zza, bArr, zzgyfVar);
    }

    private zzgtt() {
    }

    public static /* synthetic */ void zzk(zzgtt zzgttVar, String str) {
        str.getClass();
        zzgttVar.zzc = str;
    }

    public static /* synthetic */ void zzl(zzgtt zzgttVar, zzgxn zzgxnVar) {
        zzgxnVar.getClass();
        zzgttVar.zzd = zzgxnVar;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzgts zzgtsVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzgtt.class) {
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
                    return new zzgtr(zzgtsVar);
                }
                return new zzgtt();
            }
            return zzgyv.zzbQ(zza, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zzc", "zzd", "zze"});
        }
        return (byte) 1;
    }
}
