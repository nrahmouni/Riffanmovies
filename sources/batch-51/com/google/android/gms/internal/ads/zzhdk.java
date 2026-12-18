package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzhdk extends zzgyv implements zzhah {
    private static final zzhdk zza;
    private static volatile zzhao zzb;
    private int zzc;
    private zzhdj zzd;
    private zzgxn zzf;
    private zzgxn zzg;
    private int zzh;
    private byte zzi = (byte) 2;
    private zzgzh zze = zzgyv.zzbK();

    static {
        zzhdk zzhdkVar = new zzhdk();
        zza = zzhdkVar;
        zzgyv.zzbZ(zzhdk.class, zzhdkVar);
    }

    public static zzhdh zzc() {
        return (zzhdh) zza.zzaZ();
    }

    private zzhdk() {
        zzgxn zzgxnVar = zzgxn.zzb;
        this.zzf = zzgxnVar;
        this.zzg = zzgxnVar;
    }

    public static /* synthetic */ void zzf(zzhdk zzhdkVar, zzhdg zzhdgVar) {
        zzhdgVar.getClass();
        zzgzh zzgzhVar = zzhdkVar.zze;
        if (!zzgzhVar.zzc()) {
            zzhdkVar.zze = zzgyv.zzbL(zzgzhVar);
        }
        zzhdkVar.zze.add(zzhdgVar);
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        byte b = 1;
        zzhfe zzhfeVar = null;
        switch (zzgyuVar) {
            case GET_MEMOIZED_IS_INITIALIZED:
                return Byte.valueOf(this.zzi);
            case SET_MEMOIZED_IS_INITIALIZED:
                if (obj == null) {
                    b = 0;
                }
                this.zzi = b;
                return null;
            case BUILD_MESSAGE_INFO:
                return zzgyv.zzbQ(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003", new Object[]{"zzc", "zzd", "zze", zzhdg.class, "zzf", "zzg", "zzh"});
            case NEW_MUTABLE_INSTANCE:
                return new zzhdk();
            case NEW_BUILDER:
                return new zzhdh(zzhfeVar);
            case GET_DEFAULT_INSTANCE:
                return zza;
            case GET_PARSER:
                zzhao zzgyqVar = zzb;
                if (zzgyqVar == null) {
                    synchronized (zzhdk.class) {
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
