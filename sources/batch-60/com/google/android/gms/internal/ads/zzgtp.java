package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgtp extends zzgyv implements zzhah {
    private static final zzgtp zza;
    private static volatile zzhao zzb;
    private String zzc = "";
    private zzgxn zzd = zzgxn.zzb;
    private int zze;

    public static zzgtp zzd() {
        return zza;
    }

    public final zzgtn zzb() {
        zzgtn zzgtnVar;
        int i = this.zze;
        if (i == 0) {
            zzgtnVar = zzgtn.UNKNOWN_KEYMATERIAL;
        } else if (i == 1) {
            zzgtnVar = zzgtn.SYMMETRIC;
        } else if (i == 2) {
            zzgtnVar = zzgtn.ASYMMETRIC_PRIVATE;
        } else if (i != 3) {
            zzgtnVar = i != 4 ? null : zzgtn.REMOTE;
        } else {
            zzgtnVar = zzgtn.ASYMMETRIC_PUBLIC;
        }
        return zzgtnVar == null ? zzgtn.UNRECOGNIZED : zzgtnVar;
    }

    public final zzgxn zzf() {
        return this.zzd;
    }

    public final String zzg() {
        return this.zzc;
    }

    static {
        zzgtp zzgtpVar = new zzgtp();
        zza = zzgtpVar;
        zzgyv.zzbZ(zzgtp.class, zzgtpVar);
    }

    public static zzgtm zza() {
        return (zzgtm) zza.zzaZ();
    }

    private zzgtp() {
    }

    public static /* synthetic */ void zzi(zzgtp zzgtpVar, String str) {
        str.getClass();
        zzgtpVar.zzc = str;
    }

    public static /* synthetic */ void zzj(zzgtp zzgtpVar, zzgxn zzgxnVar) {
        zzgxnVar.getClass();
        zzgtpVar.zzd = zzgxnVar;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzgto zzgtoVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzgtp.class) {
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
                    return new zzgtm(zzgtoVar);
                }
                return new zzgtp();
            }
            return zzgyv.zzbQ(zza, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zzc", "zzd", "zze"});
        }
        return (byte) 1;
    }
}
