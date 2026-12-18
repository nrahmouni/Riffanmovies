package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzcrj implements zzgcx {
    public final /* synthetic */ zzgcx zza;
    public final /* synthetic */ zzcrk zzb;

    public zzcrj(zzcrk zzcrkVar, zzgcx zzgcxVar) {
        this.zza = zzgcxVar;
        this.zzb = zzcrkVar;
    }

    public final void zza(Throwable th) {
        zzcad.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcre
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzd = false;
            }
        });
        this.zza.zza(th);
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcad.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcre
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzd = false;
            }
        });
        this.zza.zzb((zzcqv) obj);
    }
}
