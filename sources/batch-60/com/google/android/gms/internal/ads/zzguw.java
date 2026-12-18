package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@Deprecated
public final class zzguw extends zzgyv implements zzhah {
    public static final /* synthetic */ int zza = 0;
    private static final zzguw zzb;
    private static volatile zzhao zzc;
    private String zzd = "";
    private zzgzh zze = zzgyv.zzbK();

    static {
        zzguw zzguwVar = new zzguw();
        zzb = zzguwVar;
        zzgyv.zzbZ(zzguw.class, zzguwVar);
    }

    private zzguw() {
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzguv zzguvVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzc;
                                if (zzgyqVar == null) {
                                    synchronized (zzguw.class) {
                                        zzgyqVar = zzc;
                                        if (zzgyqVar == null) {
                                            zzgyqVar = new zzgyq(zzb);
                                            zzc = zzgyqVar;
                                        }
                                    }
                                }
                                return zzgyqVar;
                            }
                            throw null;
                        }
                        return zzb;
                    }
                    return new zzguu(zzguvVar);
                }
                return new zzguw();
            }
            return zzgyv.zzbQ(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"zzd", "zze", zzgtw.class});
        }
        return (byte) 1;
    }
}
