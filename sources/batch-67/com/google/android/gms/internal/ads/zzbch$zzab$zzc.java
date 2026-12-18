package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public enum zzbch$zzab$zzc implements zzgyz {
    NETWORKTYPE_UNSPECIFIED(0),
    CELL(1),
    WIFI(2);

    public static final int zzd = 0;
    public static final int zze = 1;
    public static final int zzf = 2;
    private static final zzgza<zzbch$zzab$zzc> zzg = new zzgza<zzbch$zzab$zzc>() { // from class: com.google.android.gms.internal.ads.zzbch$zzab$zzc.1
        /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
        public zzbch$zzab$zzc zzb(int i) {
            return zzbch$zzab$zzc.zzb(i);
        }
    };
    private final int zzi;

    public static zzbch$zzab$zzc zzb(int i) {
        if (i == 0) {
            return NETWORKTYPE_UNSPECIFIED;
        }
        if (i == 1) {
            return CELL;
        }
        if (i != 2) {
            return null;
        }
        return WIFI;
    }

    public static zzgza<zzbch$zzab$zzc> zzd() {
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

    zzbch$zzab$zzc(int i) {
        this.zzi = i;
    }
}
