package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzeao {
    private long zza = 0L;
    private int zzb = 0;
    private long zzc = 0L;
    private long zzd = 0L;
    private long zze = 0L;
    private final Object zzf = new Object();
    private final Object zzg = new Object();
    private final Object zzh = new Object();
    private final Object zzi = new Object();
    private final Object zzj = new Object();

    public final synchronized long zzb() {
        long j;
        synchronized (this.zzj) {
            j = this.zze;
        }
        return j;
    }

    public final synchronized long zzc() {
        long j;
        synchronized (this.zzi) {
            j = this.zzd;
        }
        return j;
    }

    public final synchronized long zzd() {
        long j;
        synchronized (this.zzf) {
            j = this.zza;
        }
        return j;
    }

    public final synchronized void zzf(long j) {
        synchronized (this.zzj) {
            this.zze = j;
        }
    }

    public final synchronized void zzg(long j) {
        synchronized (this.zzi) {
            this.zzd = j;
        }
    }

    public final synchronized void zzh(long j) {
        synchronized (this.zzf) {
            this.zza = j;
        }
    }

    public final int zza() {
        int i;
        synchronized (this.zzg) {
            i = this.zzb;
        }
        return i;
    }

    public final long zze() {
        long j;
        synchronized (this.zzh) {
            j = this.zzc;
        }
        return j;
    }

    public final void zzi(int i) {
        synchronized (this.zzg) {
            this.zzb = i;
        }
    }

    public final void zzj(long j) {
        synchronized (this.zzh) {
            this.zzc = j;
        }
    }
}
