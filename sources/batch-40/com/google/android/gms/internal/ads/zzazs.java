package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzazs implements Runnable {
    public final /* synthetic */ zzazt zza;

    public zzazs(zzazt zzaztVar) {
        this.zza = zzaztVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzazt zzaztVar = this.zza;
        synchronized (zzaztVar.zzc) {
            if (zzaztVar.zzd && zzaztVar.zze) {
                zzaztVar.zzd = false;
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zze("App went background");
                Iterator it = zzaztVar.zzf.iterator();
                while (it.hasNext()) {
                    try {
                        ((zzazu) it.next()).zza(false);
                    } catch (Exception e) {
                        com.google.android.gms.ads.internal.util.client.zzo.zzh("", e);
                    }
                }
            } else {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zze("App is still foreground");
            }
        }
    }
}
