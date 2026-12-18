package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public enum zzbch$zzb$zzd implements zzgyz {
    UNSPECIFIED(0),
    IN_MEMORY(1);

    public static final int zzc = 0;
    public static final int zzd = 1;
    private static final zzgza<zzbch$zzb$zzd> zze = new zzgza<zzbch$zzb$zzd>() { // from class: com.google.android.gms.internal.ads.zzbch$zzb$zzd.1
        /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
        public zzbch$zzb$zzd zzb(int i) {
            return zzbch$zzb$zzd.zzb(i);
        }
    };
    private final int zzg;

    public static zzbch$zzb$zzd zzb(int i) {
        if (i == 0) {
            return UNSPECIFIED;
        }
        if (i != 1) {
            return null;
        }
        return IN_MEMORY;
    }

    public static zzgza<zzbch$zzb$zzd> zzd() {
        return zze;
    }

    public static zzgzb zze() {
        return zza.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzg);
    }

    public final int zza() {
        return this.zzg;
    }

    zzbch$zzb$zzd(int i) {
        this.zzg = i;
    }
}
