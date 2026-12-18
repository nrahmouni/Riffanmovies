package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgtl extends zzgyv implements zzhah {
    private static final zzgtl zza;
    private static volatile zzhao zzb;
    private int zzc;
    private int zzd;

    public static zzgtl zzf() {
        return zza;
    }

    public final int zza() {
        return this.zzd;
    }

    public final zzgtc zzb() {
        zzgtc zzgtcVar;
        int i = this.zzc;
        if (i == 0) {
            zzgtcVar = zzgtc.UNKNOWN_HASH;
        } else if (i == 1) {
            zzgtcVar = zzgtc.SHA1;
        } else if (i == 2) {
            zzgtcVar = zzgtc.SHA384;
        } else if (i == 3) {
            zzgtcVar = zzgtc.SHA256;
        } else if (i != 4) {
            zzgtcVar = i != 5 ? null : zzgtc.SHA224;
        } else {
            zzgtcVar = zzgtc.SHA512;
        }
        return zzgtcVar == null ? zzgtc.UNRECOGNIZED : zzgtcVar;
    }

    static {
        zzgtl zzgtlVar = new zzgtl();
        zza = zzgtlVar;
        zzgyv.zzbZ(zzgtl.class, zzgtlVar);
    }

    public static zzgtj zzc() {
        return (zzgtj) zza.zzaZ();
    }

    private zzgtl() {
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzgtk zzgtkVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzgtl.class) {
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
                    return new zzgtj(zzgtkVar);
                }
                return new zzgtl();
            }
            return zzgyv.zzbQ(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"zzc", "zzd"});
        }
        return (byte) 1;
    }
}
