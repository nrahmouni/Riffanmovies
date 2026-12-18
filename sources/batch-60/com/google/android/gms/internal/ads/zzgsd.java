package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgsd extends zzgyv implements zzhah {
    private static final zzgsd zza;
    private static volatile zzhao zzb;
    private int zzc;
    private int zzd;
    private zzgsj zze;
    private zzgxn zzf = zzgxn.zzb;

    public final int zza() {
        return this.zzd;
    }

    public final zzgxn zzg() {
        return this.zzf;
    }

    static {
        zzgsd zzgsdVar = new zzgsd();
        zza = zzgsdVar;
        zzgyv.zzbZ(zzgsd.class, zzgsdVar);
    }

    public static zzgsb zzb() {
        return (zzgsb) zza.zzaZ();
    }

    public static zzgsd zzd(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzgsd) zzgyv.zzbr(zza, zzgxnVar, zzgyfVar);
    }

    public static zzhao zzh() {
        return zza.zzbN();
    }

    public final zzgsj zzf() {
        zzgsj zzgsjVar = this.zze;
        return zzgsjVar == null ? zzgsj.zzd() : zzgsjVar;
    }

    private zzgsd() {
    }

    public static /* synthetic */ void zzj(zzgsd zzgsdVar, zzgsj zzgsjVar) {
        zzgsjVar.getClass();
        zzgsdVar.zze = zzgsjVar;
        zzgsdVar.zzc |= 1;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzgsc zzgscVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzgsd.class) {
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
                    return new zzgsb(zzgscVar);
                }
                return new zzgsd();
            }
            return zzgyv.zzbQ(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zzc", "zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
