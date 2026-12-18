package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgru extends zzgyv implements zzhah {
    private static final zzgru zza;
    private static volatile zzhao zzb;
    private int zzc;
    private int zzd;
    private zzgsa zze;
    private zzgxn zzf = zzgxn.zzb;

    public static zzgru zzd() {
        return zza;
    }

    public final int zza() {
        return this.zzd;
    }

    public final zzgxn zzg() {
        return this.zzf;
    }

    static {
        zzgru zzgruVar = new zzgru();
        zza = zzgruVar;
        zzgyv.zzbZ(zzgru.class, zzgruVar);
    }

    public static zzgrs zzb() {
        return (zzgrs) zza.zzaZ();
    }

    public final zzgsa zzf() {
        zzgsa zzgsaVar = this.zze;
        return zzgsaVar == null ? zzgsa.zzd() : zzgsaVar;
    }

    private zzgru() {
    }

    public static /* synthetic */ void zzi(zzgru zzgruVar, zzgsa zzgsaVar) {
        zzgsaVar.getClass();
        zzgruVar.zze = zzgsaVar;
        zzgruVar.zzc |= 1;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzgrt zzgrtVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzgru.class) {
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
                    return new zzgrs(zzgrtVar);
                }
                return new zzgru();
            }
            return zzgyv.zzbQ(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zzc", "zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
