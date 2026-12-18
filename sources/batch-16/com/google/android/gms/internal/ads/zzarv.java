package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzarv extends zzgyv implements zzhah {
    private static final zzarv zza;
    private static volatile zzhao zzb;
    private int zzc;
    private int zzd;
    private boolean zzg;
    private zzasn zzi;
    private zzasq zzj;
    private boolean zzk;
    private boolean zze = true;
    private String zzf = "unknown_host";
    private boolean zzh = true;

    public static /* synthetic */ void zzg(zzarv zzarvVar, boolean z) {
        zzarvVar.zzc |= 8;
        zzarvVar.zzg = z;
    }

    public final String zzf() {
        return this.zzf;
    }

    @Deprecated
    public final boolean zzi() {
        return this.zzg;
    }

    static {
        zzarv zzarvVar = new zzarv();
        zza = zzarvVar;
        zzgyv.zzbZ(zzarv.class, zzarvVar);
    }

    public static zzart zza() {
        return (zzart) zza.zzaZ();
    }

    public final zzasn zzc() {
        zzasn zzasnVar = this.zzi;
        return zzasnVar == null ? zzasn.zzc() : zzasnVar;
    }

    public final zzasq zzd() {
        zzasq zzasqVar = this.zzj;
        return zzasqVar == null ? zzasq.zzb() : zzasqVar;
    }

    private zzarv() {
    }

    public static /* synthetic */ void zzh(zzarv zzarvVar, String str) {
        str.getClass();
        zzarvVar.zzc |= 4;
        zzarvVar.zzf = str;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzaru zzaruVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzarv.class) {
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
                    return new zzart(zzaruVar);
                }
                return new zzarv();
            }
            return zzgyv.zzbQ(zza, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", zzarw.zza, "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        return (byte) 1;
    }
}
