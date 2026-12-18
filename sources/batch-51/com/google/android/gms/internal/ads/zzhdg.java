package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzhdg extends zzgyv implements zzhah {
    private static final zzhdg zza;
    private static volatile zzhao zzb;
    private int zzc;
    private zzgxn zzd;
    private zzgxn zze;
    private byte zzf = (byte) 2;

    public static /* synthetic */ void zzf(zzhdg zzhdgVar, zzgxn zzgxnVar) {
        zzhdgVar.zzc |= 1;
        zzhdgVar.zzd = zzgxnVar;
    }

    public static /* synthetic */ void zzg(zzhdg zzhdgVar, zzgxn zzgxnVar) {
        zzhdgVar.zzc |= 2;
        zzhdgVar.zze = zzgxnVar;
    }

    static {
        zzhdg zzhdgVar = new zzhdg();
        zza = zzhdgVar;
        zzgyv.zzbZ(zzhdg.class, zzhdgVar);
    }

    public static zzhdf zzc() {
        return (zzhdf) zza.zzaZ();
    }

    private zzhdg() {
        zzgxn zzgxnVar = zzgxn.zzb;
        this.zzd = zzgxnVar;
        this.zze = zzgxnVar;
    }

    public final Object zzdd(zzgyu zzgyuVar, Object obj, Object obj2) {
        byte b = 1;
        zzhfe zzhfeVar = null;
        switch (zzgyuVar) {
            case GET_MEMOIZED_IS_INITIALIZED:
                return Byte.valueOf(this.zzf);
            case SET_MEMOIZED_IS_INITIALIZED:
                if (obj == null) {
                    b = 0;
                }
                this.zzf = b;
                return null;
            case BUILD_MESSAGE_INFO:
                return zzgyv.zzbQ(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᔊ\u0000\u0002ည\u0001", new Object[]{"zzc", "zzd", "zze"});
            case NEW_MUTABLE_INSTANCE:
                return new zzhdg();
            case NEW_BUILDER:
                return new zzhdf(zzhfeVar);
            case GET_DEFAULT_INSTANCE:
                return zza;
            case GET_PARSER:
                zzhao zzgyqVar = zzb;
                if (zzgyqVar == null) {
                    synchronized (zzhdg.class) {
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
