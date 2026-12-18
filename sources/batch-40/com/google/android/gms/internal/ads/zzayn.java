package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzayn extends zzgyv implements zzhah {
    private static final zzayn zza;
    private static volatile zzhao zzb;
    private int zzc;
    private zzayq zzd;
    private zzgxn zze;
    private zzgxn zzf;

    public final zzgxn zzd() {
        return this.zzf;
    }

    public final zzgxn zzf() {
        return this.zze;
    }

    static {
        zzayn zzaynVar = new zzayn();
        zza = zzaynVar;
        zzgyv.zzbZ(zzayn.class, zzaynVar);
    }

    public static zzayn zzb(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzayn) zzgyv.zzbr(zza, zzgxnVar, zzgyfVar);
    }

    public final zzayq zzc() {
        zzayq zzayqVar = this.zzd;
        return zzayqVar == null ? zzayq.zzg() : zzayqVar;
    }

    private zzayn() {
        zzgxn zzgxnVar = zzgxn.zzb;
        this.zze = zzgxnVar;
        this.zzf = zzgxnVar;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzaym zzaymVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzayn.class) {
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
                    return new zzayl(zzaymVar);
                }
                return new zzayn();
            }
            return zzgyv.zzbQ(zza, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zzc", "zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
