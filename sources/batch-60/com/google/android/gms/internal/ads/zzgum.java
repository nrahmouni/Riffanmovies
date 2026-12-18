package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgum extends zzgyv implements zzhah {
    private static final zzgum zza;
    private static volatile zzhao zzb;
    private String zzc = "";

    public static zzgum zzc() {
        return zza;
    }

    public final String zzf() {
        return this.zzc;
    }

    static {
        zzgum zzgumVar = new zzgum();
        zza = zzgumVar;
        zzgyv.zzbZ(zzgum.class, zzgumVar);
    }

    public static zzguk zza() {
        return (zzguk) zza.zzaZ();
    }

    public static zzgum zzd(zzgxn zzgxnVar, zzgyf zzgyfVar) throws zzgzk {
        return (zzgum) zzgyv.zzbr(zza, zzgxnVar, zzgyfVar);
    }

    private zzgum() {
    }

    public static /* synthetic */ void zzg(zzgum zzgumVar, String str) {
        str.getClass();
        zzgumVar.zzc = str;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzgul zzgulVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzgum.class) {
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
                    return new zzguk(zzgulVar);
                }
                return new zzgum();
            }
            return zzgyv.zzbQ(zza, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zzc"});
        }
        return (byte) 1;
    }
}
