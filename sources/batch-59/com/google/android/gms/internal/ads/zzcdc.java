package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzcdc implements Runnable {
    public final /* synthetic */ zzcdd zza;

    public zzcdc(zzcdd zzcddVar) {
        this.zza = zzcddVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.ads.internal.zzv.zzA().zzc(this.zza);
    }
}
