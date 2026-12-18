package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzcyl implements Runnable {
    private final WeakReference zza;

    @Override // java.lang.Runnable
    public final void run() {
        zzcyo zzcyoVar = (zzcyo) this.zza.get();
        if (zzcyoVar != null) {
            zzcyoVar.zzq(new zzdbl() { // from class: com.google.android.gms.internal.ads.zzcyj
                public final void zza(Object obj) {
                    ((zzcyi) obj).zza();
                }
            });
        }
    }

    public /* synthetic */ zzcyl(zzcyo zzcyoVar, zzcyn zzcynVar) {
        this.zza = new WeakReference(zzcyoVar);
    }
}
