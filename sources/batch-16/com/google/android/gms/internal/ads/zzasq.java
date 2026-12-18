package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzasq extends zzgyv implements zzhah {
    public static final /* synthetic */ int zza = 0;
    private static final zzasq zzb;
    private static volatile zzhao zzc;
    private int zzd;
    private boolean zzf;
    private boolean zzg;
    private long zze = 100L;
    private long zzh = 300L;
    private long zzi = 1000L;

    public static zzasq zzb() {
        return zzb;
    }

    static {
        zzasq zzasqVar = new zzasq();
        zzb = zzasqVar;
        zzgyv.zzbZ(zzasq.class, zzasqVar);
    }

    private zzasq() {
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzasp zzaspVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzc;
                                if (zzgyqVar == null) {
                                    synchronized (zzasq.class) {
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
                    return new zzaso(zzaspVar);
                }
                return new zzasq();
            }
            return zzgyv.zzbQ(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဂ\u0003\u0005ဂ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
