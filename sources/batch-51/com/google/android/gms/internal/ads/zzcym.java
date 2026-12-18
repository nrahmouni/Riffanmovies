package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzcym implements Runnable {
    private final WeakReference zza;

    @Override // java.lang.Runnable
    public final void run() {
        zzcyo zzcyoVar = (zzcyo) this.zza.get();
        if (zzcyoVar != null) {
            zzcyoVar.zzq(new zzdbl() { // from class: com.google.android.gms.internal.ads.zzcyk
                public final void zza(Object obj) throws ExecutionException, InterruptedException {
                    ((zzcyi) obj).zzb();
                }
            });
        }
    }

    public /* synthetic */ zzcym(zzcyo zzcyoVar, zzcyn zzcynVar) {
        this.zza = new WeakReference(zzcyoVar);
    }
}
