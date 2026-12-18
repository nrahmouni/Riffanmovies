package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzzx implements Runnable {
    private final zzzw zza;

    public zzzx(zzzw zzzwVar) {
        this.zza = zzzwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzM();
    }
}
