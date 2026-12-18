package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
final class zzapm implements Runnable {
    public final /* synthetic */ zzaqb zza;
    public final /* synthetic */ zzapn zzb;

    public zzapm(zzapn zzapnVar, zzaqb zzaqbVar) {
        this.zza = zzaqbVar;
        this.zzb = zzapnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zzb.zzc.put(this.zza);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
