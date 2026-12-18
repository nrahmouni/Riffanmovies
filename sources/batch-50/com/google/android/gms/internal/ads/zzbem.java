package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class zzbem {
    private final String zza;
    private final Object zzb;
    private final int zzc;

    public zzbem(String str, Object obj, int i) {
        this.zza = str;
        this.zzb = obj;
        this.zzc = i;
    }

    public static zzbem zzc(String str, String str2) {
        return new zzbem("gad:dynamite_module:experiment_id", "", 4);
    }

    public static zzbem zza(String str, double d) {
        return new zzbem(str, Double.valueOf(d), 3);
    }

    public static zzbem zzb(String str, long j) {
        return new zzbem(str, Long.valueOf(j), 2);
    }

    public static zzbem zzd(String str, boolean z) {
        return new zzbem(str, Boolean.valueOf(z), 1);
    }

    public final Object zze() {
        zzbfr zzbfrVarZza = zzbft.zza();
        if (zzbfrVarZza == null) {
            if (zzbft.zzb() != null) {
                zzbft.zzb().zza();
            }
            return this.zzb;
        }
        int i = this.zzc - 1;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return zzbfrVarZza.zzd(this.zza, (String) this.zzb);
                }
                return zzbfrVarZza.zzb(this.zza, ((Double) this.zzb).doubleValue());
            }
            return zzbfrVarZza.zzc(this.zza, ((Long) this.zzb).longValue());
        }
        return zzbfrVarZza.zza(this.zza, ((Boolean) this.zzb).booleanValue());
    }
}
