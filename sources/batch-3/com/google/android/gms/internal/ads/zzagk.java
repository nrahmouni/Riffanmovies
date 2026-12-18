package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class zzagk extends zzaef {
    private final long zza;

    @Override // com.google.android.gms.internal.ads.zzadu
    public final long zzd() {
        return super.zzd() - this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final long zze() {
        return super.zze() - this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final long zzf() {
        return super.zzf() - this.zza;
    }

    public zzagk(zzadu zzaduVar, long j) {
        boolean z;
        super(zzaduVar);
        if (zzaduVar.zzf() >= j) {
            z = true;
        } else {
            z = false;
        }
        zzdd.zzd(z);
        this.zza = j;
    }
}
