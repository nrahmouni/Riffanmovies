package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzgbp$zzb<V> implements Runnable {
    public final zzgbp<V> zza;
    public final o5.i<? extends V> zzb;

    public zzgbp$zzb(zzgbp zzgbpVar, o5.i iVar) {
        this.zza = zzgbpVar;
        this.zzb = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (((zzgbq) this.zza).valueField != this) {
            return;
        }
        if (zzgbq.zzv(this.zza, this, zzgbp.zzg(this.zzb))) {
            zzgbp.zzj(this.zza, false);
        }
    }
}
