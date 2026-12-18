package com.google.android.gms.ads.internal.client;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
final class zzfl implements Runnable {
    public final /* synthetic */ zzfm zza;

    public zzfl(zzfm zzfmVar) {
        this.zza = zzfmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfm zzfmVar = this.zza;
        if (zzfmVar.zza != null) {
            try {
                zzfmVar.zza.zze(1);
            } catch (RemoteException e) {
                com.google.android.gms.ads.internal.util.client.zzo.zzk("Could not notify onAdFailedToLoad event.", e);
            }
        }
    }
}
