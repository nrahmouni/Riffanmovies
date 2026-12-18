package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzhee extends zzgyv implements zzhah {
    private static final zzhee zza;
    private static volatile zzhao zzb;
    private int zzc;
    private int zzd;
    private String zze = "";
    private zzgxn zzf;
    private zzgxn zzg;

    public static /* synthetic */ void zzg(zzhee zzheeVar, String str) {
        zzheeVar.zzc |= 2;
        zzheeVar.zze = "image/png";
    }

    public static /* synthetic */ void zzh(zzhee zzheeVar, int i) {
        zzheeVar.zzd = 1;
        zzheeVar.zzc = 1 | zzheeVar.zzc;
    }

    static {
        zzhee zzheeVar = new zzhee();
        zza = zzheeVar;
        zzgyv.zzbZ(zzhee.class, zzheeVar);
    }

    public static zzhec zzc() {
        return (zzhec) zza.zzaZ();
    }

    private zzhee() {
        zzgxn zzgxnVar = zzgxn.zzb;
        this.zzf = zzgxnVar;
        this.zzg = zzgxnVar;
    }

    public static /* synthetic */ void zzf(zzhee zzheeVar, zzgxn zzgxnVar) {
        zzgxnVar.getClass();
        zzheeVar.zzc |= 4;
        zzheeVar.zzf = zzgxnVar;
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
                                    synchronized (zzhee.class) {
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
                    return new zzhec(zzhfeVar);
                }
                return new zzhee();
            }
            return zzgyv.zzbQ(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"zzc", "zzd", zzhed.zza, "zze", "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
