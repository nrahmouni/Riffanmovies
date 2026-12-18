package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public enum zzbch$zzo$zzb implements zzgyz {
    PLATFORM_UNSPECIFIED(0),
    IOS(1),
    ANDROID(2);

    public static final int zzd = 0;
    public static final int zze = 1;
    public static final int zzf = 2;
    private static final zzgza<zzbch$zzo$zzb> zzg = new zzgza<zzbch$zzo$zzb>() { // from class: com.google.android.gms.internal.ads.zzbch$zzo$zzb.1
        /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
        public zzbch$zzo$zzb zzb(int i) {
            return zzbch$zzo$zzb.zzb(i);
        }
    };
    private final int zzi;

    public static zzbch$zzo$zzb zzb(int i) {
        if (i == 0) {
            return PLATFORM_UNSPECIFIED;
        }
        if (i == 1) {
            return IOS;
        }
        if (i != 2) {
            return null;
        }
        return ANDROID;
    }

    public static zzgza<zzbch$zzo$zzb> zzd() {
        return zzg;
    }

    public static zzgzb zze() {
        return zza.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzi);
    }

    public final int zza() {
        return this.zzi;
    }

    zzbch$zzo$zzb(int i) {
        this.zzi = i;
    }
}
