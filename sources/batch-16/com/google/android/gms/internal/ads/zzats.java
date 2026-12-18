package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzats extends zzgyv implements zzhah {
    private static final zzats zza;
    private static volatile zzhao zzb;
    private int zzc;
    private zzgxn zzd;
    private zzgxn zze;
    private zzgxn zzf;
    private zzgxn zzg;

    public static /* synthetic */ void zzi(zzats zzatsVar, zzgxn zzgxnVar) {
        zzatsVar.zzc |= 1;
        zzatsVar.zzd = zzgxnVar;
    }

    public static /* synthetic */ void zzj(zzats zzatsVar, zzgxn zzgxnVar) {
        zzatsVar.zzc |= 2;
        zzatsVar.zze = zzgxnVar;
    }

    public static /* synthetic */ void zzk(zzats zzatsVar, zzgxn zzgxnVar) {
        zzatsVar.zzc |= 8;
        zzatsVar.zzg = zzgxnVar;
    }

    public static /* synthetic */ void zzl(zzats zzatsVar, zzgxn zzgxnVar) {
        zzatsVar.zzc |= 4;
        zzatsVar.zzf = zzgxnVar;
    }

    public final zzgxn zzd() {
        return this.zzd;
    }

    public final zzgxn zzf() {
        return this.zze;
    }

    public final zzgxn zzg() {
        return this.zzg;
    }

    public final zzgxn zzh() {
        return this.zzf;
    }

    static {
        zzats zzatsVar = new zzats();
        zza = zzatsVar;
        zzgyv.zzbZ(zzats.class, zzatsVar);
    }

    public static zzatr zza() {
        return (zzatr) zza.zzaZ();
    }

    public static zzats zzc(byte[] bArr, zzgyf zzgyfVar) throws zzgzk {
        return (zzats) zzgyv.zzbx(zza, bArr, zzgyfVar);
    }

    private zzats() {
        zzgxn zzgxnVar = zzgxn.zzb;
        this.zzd = zzgxnVar;
        this.zze = zzgxnVar;
        this.zzf = zzgxnVar;
        this.zzg = zzgxnVar;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        int iOrdinal = zzgyuVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    zzaug zzaugVar = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhao zzgyqVar = zzb;
                                if (zzgyqVar == null) {
                                    synchronized (zzats.class) {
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
                    return new zzatr(zzaugVar);
                }
                return new zzats();
            }
            return zzgyv.zzbQ(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
