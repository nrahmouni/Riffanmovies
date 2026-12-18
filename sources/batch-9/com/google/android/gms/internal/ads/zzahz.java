package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzahz extends zzadi implements zzaie {
    private final long zza;
    private final int zzb;
    private final int zzc;
    private final long zzd;

    public zzahz(long j, long j2, int i, int i2, boolean z) {
        super(j, j2, i, i2, false);
        this.zza = j2;
        this.zzb = i;
        this.zzc = i2;
        this.zzd = j == -1 ? -1L : j;
    }

    @Override // com.google.android.gms.internal.ads.zzaie
    public final int zzc() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzaie
    public final long zzd() {
        return this.zzd;
    }

    public final zzahz zzf(long j) {
        return new zzahz(j, this.zza, this.zzb, this.zzc, false);
    }

    @Override // com.google.android.gms.internal.ads.zzaie
    public final long zze(long j) {
        return zzb(j);
    }
}
