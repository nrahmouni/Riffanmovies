package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class zzbsk implements Runnable {
    public final /* synthetic */ zzbsm zza;
    public final /* synthetic */ boolean zzb;

    public /* synthetic */ zzbsk(zzbsm zzbsmVar, boolean z) {
        this.zza = zzbsmVar;
        this.zzb = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbsm.zza(this.zza, this.zzb);
    }
}
