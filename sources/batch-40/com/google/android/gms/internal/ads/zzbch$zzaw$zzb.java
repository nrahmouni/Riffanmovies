package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public enum zzbch$zzaw$zzb implements zzgyz {
    VIDEO_ERROR_CODE_UNSPECIFIED(0),
    OPENGL_RENDERING_FAILED(1),
    CACHE_LOAD_FAILED(2),
    ANDROID_TARGET_API_TOO_LOW(3);

    public static final int zze = 0;
    public static final int zzf = 1;
    public static final int zzg = 2;
    public static final int zzh = 3;
    private static final zzgza<zzbch$zzaw$zzb> zzi = new zzgza<zzbch$zzaw$zzb>() { // from class: com.google.android.gms.internal.ads.zzbch$zzaw$zzb.1
        /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
        public zzbch$zzaw$zzb zzb(int i) {
            return zzbch$zzaw$zzb.zzb(i);
        }
    };
    private final int zzk;

    public static zzbch$zzaw$zzb zzb(int i) {
        if (i == 0) {
            return VIDEO_ERROR_CODE_UNSPECIFIED;
        }
        if (i == 1) {
            return OPENGL_RENDERING_FAILED;
        }
        if (i == 2) {
            return CACHE_LOAD_FAILED;
        }
        if (i != 3) {
            return null;
        }
        return ANDROID_TARGET_API_TOO_LOW;
    }

    public static zzgza<zzbch$zzaw$zzb> zzd() {
        return zzi;
    }

    public static zzgzb zze() {
        return zza.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzk);
    }

    public final int zza() {
        return this.zzk;
    }

    zzbch$zzaw$zzb(int i) {
        this.zzk = i;
    }
}
