package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzajv implements zzaka {
    private final zzaee zza;
    private final zzaed zzb;
    private long zzc = -1L;
    private long zzd = -1L;

    public zzajv(zzaee zzaeeVar, zzaed zzaedVar) {
        this.zza = zzaeeVar;
        this.zzb = zzaedVar;
    }

    public final void zza(long j) {
        this.zzc = j;
    }

    @Override // com.google.android.gms.internal.ads.zzaka
    public final long zzd(zzadu zzaduVar) {
        long j = this.zzd;
        if (j < 0) {
            return -1L;
        }
        this.zzd = -1L;
        return -(j + 2);
    }

    @Override // com.google.android.gms.internal.ads.zzaka
    public final zzaes zze() {
        zzdd.zzf(this.zzc != -1);
        return new zzaec(this.zza, this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzaka
    public final void zzg(long j) {
        long[] jArr = this.zzb.zza;
        this.zzd = jArr[zzex.zzd(jArr, j, true, true)];
    }
}
