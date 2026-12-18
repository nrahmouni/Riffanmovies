package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzgbp$zza {
    public static final zzgbp$zza zza;
    public static final zzgbp$zza zzb;
    public final boolean zzc;
    public final Throwable zzd;

    public zzgbp$zza(boolean z, Throwable th) {
        this.zzc = z;
        this.zzd = th;
    }

    static {
        if (zzgbq.zzg) {
            zzb = null;
            zza = null;
        } else {
            zzb = new zzgbp$zza(false, null);
            zza = new zzgbp$zza(true, null);
        }
    }
}
