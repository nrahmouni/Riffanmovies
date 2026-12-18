package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgug extends zzgyv implements zzhah {
    private static final zzgug zza;
    private static volatile zzhao zzb;
    private int zzc;
    private zzgzh zzd = zzgyv.zzbK();

    static {
        zzgug zzgugVar = new zzgug();
        zza = zzgugVar;
        zzgyv.zzbZ(zzgug.class, zzgugVar);
    }

    public static zzguc zza() {
        return (zzguc) zza.zzaZ();
    }

    private zzgug() {
    }

    public static /* synthetic */ void zzc(zzgug zzgugVar, zzgue zzgueVar) {
        zzgueVar.getClass();
        zzgzh zzgzhVar = zzgugVar.zzd;
        if (!zzgzhVar.zzc()) {
            zzgugVar.zzd = zzgyv.zzbL(zzgzhVar);
        }
        zzgugVar.zzd.add(zzgueVar);
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzguf zzgufVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzgug.class) {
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
                    return new zzguc(zzgufVar);
                }
                return new zzgug();
            }
            return zzgyv.zzbQ(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zzc", "zzd", zzgue.class});
        }
        return (byte) 1;
    }
}
