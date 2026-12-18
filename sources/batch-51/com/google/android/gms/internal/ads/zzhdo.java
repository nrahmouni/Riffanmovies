package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzhdo extends zzgyv implements zzhah {
    private static final zzhdo zza;
    private static volatile zzhao zzb;
    private int zzc;
    private zzhdn zzd;
    private zzgxn zzf;
    private zzgxn zzg;
    private int zzh;
    private zzgxn zzi;
    private byte zzj = (byte) 2;
    private zzgzh zze = zzgyv.zzbK();

    static {
        zzhdo zzhdoVar = new zzhdo();
        zza = zzhdoVar;
        zzgyv.zzbZ(zzhdo.class, zzhdoVar);
    }

    private zzhdo() {
        zzgxn zzgxnVar = zzgxn.zzb;
        this.zzf = zzgxnVar;
        this.zzg = zzgxnVar;
        this.zzi = zzgxnVar;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        byte b = 1;
        zzhfe zzhfeVar = null;
        switch (zzgyuVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.zzj);
            case 1:
                if (obj == null) {
                    b = 0;
                }
                this.zzj = b;
                return null;
            case 2:
                return zzgyv.zzbQ(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003\u0006ည\u0004", new Object[]{"zzc", "zzd", "zze", zzhdg.class, "zzf", "zzg", "zzh", "zzi"});
            case 3:
                return new zzhdo();
            case 4:
                return new zzhdl(zzhfeVar);
            case 5:
                return zza;
            case 6:
                zzhao zzgyqVar = zzb;
                if (zzgyqVar == null) {
                    synchronized (zzhdo.class) {
                        zzgyqVar = zzb;
                        if (zzgyqVar == null) {
                            zzgyqVar = new zzgyq(zza);
                            zzb = zzgyqVar;
                        }
                        break;
                    }
                }
                return zzgyqVar;
            default:
                throw null;
        }
    }
}
