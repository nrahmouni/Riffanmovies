package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzfng implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        if (zzfnj.zzc != null) {
            zzfnj.zzc.post(zzfnj.zzd);
            zzfnj.zzc.postDelayed(zzfnj.zze, 200L);
        }
    }
}
