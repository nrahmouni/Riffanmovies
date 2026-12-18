package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzcri implements zzgcx {
    public final /* synthetic */ zzgcx zza;
    public final /* synthetic */ zzcrk zzb;

    public zzcri(zzcrk zzcrkVar, zzgcx zzgcxVar) {
        this.zza = zzgcxVar;
        this.zzb = zzcrkVar;
    }

    public final void zza(Throwable th) {
        this.zza.zza(th);
        zzcad.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcre
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzd = false;
            }
        });
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcrk.zzc(this.zzb, ((zzcrd) obj).zza, this.zza);
    }
}
