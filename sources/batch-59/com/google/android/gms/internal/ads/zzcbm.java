package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzcbm implements Runnable {
    public final /* synthetic */ boolean zza;
    public final /* synthetic */ zzcbn zzb;

    public zzcbm(zzcbn zzcbnVar, boolean z) {
        this.zza = z;
        this.zzb = zzcbnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzK("windowVisibilityChanged", "isVisible", String.valueOf(this.zza));
    }
}
