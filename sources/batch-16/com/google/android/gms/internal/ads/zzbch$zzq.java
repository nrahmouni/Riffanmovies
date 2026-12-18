package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public enum zzbch$zzq implements zzgyz {
    ENUM_FALSE(0),
    ENUM_TRUE(1),
    ENUM_UNKNOWN(zzf);

    public static final int zzd = 0;
    public static final int zze = 1;
    public static final int zzf = 1000;
    private static final zzgza<zzbch$zzq> zzg = new zzgza<zzbch$zzq>() { // from class: com.google.android.gms.internal.ads.zzbch$zzq.1
        /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
        public zzbch$zzq zzb(int i) {
            return zzbch$zzq.zzb(i);
        }
    };
    private final int zzi;

    public static zzbch$zzq zzb(int i) {
        if (i == 0) {
            return ENUM_FALSE;
        }
        if (i == 1) {
            return ENUM_TRUE;
        }
        if (i != 1000) {
            return null;
        }
        return ENUM_UNKNOWN;
    }

    public static zzgza<zzbch$zzq> zzd() {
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

    zzbch$zzq(int i) {
        this.zzi = i;
    }
}
