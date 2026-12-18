package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzhel extends zzgyv implements zzhah {
    private static final zzhel zza;
    private static volatile zzhao zzb;
    private int zzc;
    private long zze;
    private boolean zzf;
    private int zzg;
    private boolean zzj;
    private boolean zzk;
    private String zzd = "";
    private String zzh = "";
    private String zzi = "";

    public static /* synthetic */ void zzf(zzhel zzhelVar, String str) {
        zzhelVar.zzc |= 1;
        zzhelVar.zzd = str;
    }

    public static /* synthetic */ void zzg(zzhel zzhelVar, long j) {
        zzhelVar.zzc |= 2;
        zzhelVar.zze = j;
    }

    public static /* synthetic */ void zzh(zzhel zzhelVar, boolean z) {
        zzhelVar.zzc |= 4;
        zzhelVar.zzf = z;
    }

    static {
        zzhel zzhelVar = new zzhel();
        zza = zzhelVar;
        zzgyv.zzbZ(zzhel.class, zzhelVar);
    }

    public static zzhek zzc() {
        return (zzhek) zza.zzaZ();
    }

    private zzhel() {
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzhfe zzhfeVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzhel.class) {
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
                    return new zzhek(zzhfeVar);
                }
                return new zzhel();
            }
            return zzgyv.zzbQ(zza, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဇ\u0002\u0004᠌\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဇ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", zzhem.zza, "zzh", "zzi", "zzj", "zzk"});
        }
        return (byte) 1;
    }
}
