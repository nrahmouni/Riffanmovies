package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zzadd {
    public static final zzadd zza = new zzadd(-3, -9223372036854775807L, -1L);
    private final int zzb;
    private final long zzc;
    private final long zzd;

    private zzadd(int i, long j, long j2) {
        this.zzb = i;
        this.zzc = j;
        this.zzd = j2;
    }

    public static zzadd zzd(long j, long j2) {
        return new zzadd(-1, j, j2);
    }

    public static zzadd zze(long j) {
        return new zzadd(0, -9223372036854775807L, j);
    }

    public static zzadd zzf(long j, long j2) {
        return new zzadd(-2, j, j2);
    }
}
