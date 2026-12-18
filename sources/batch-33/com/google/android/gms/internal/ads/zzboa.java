package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzboa extends zzcap {
    private final Object zza = new Object();
    private final zzbof zzb;
    private boolean zzc;

    public final void zzb() {
        com.google.android.gms.ads.internal.util.zze.zza("release: Trying to acquire lock");
        synchronized (this.zza) {
            com.google.android.gms.ads.internal.util.zze.zza("release: Lock acquired");
            if (this.zzc) {
                com.google.android.gms.ads.internal.util.zze.zza("release: Lock already released");
                return;
            }
            this.zzc = true;
            zzj(new zzbnx(this), new zzcal());
            zzj(new zzbny(this), new zzbnz(this));
            com.google.android.gms.ads.internal.util.zze.zza("release: Lock released");
        }
    }

    public zzboa(zzbof zzbofVar) {
        this.zzb = zzbofVar;
    }
}
