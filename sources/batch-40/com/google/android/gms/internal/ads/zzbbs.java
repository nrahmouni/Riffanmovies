package com.google.android.gms.internal.ads;

import java.util.concurrent.Future;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class zzbbs implements Runnable {
    public final /* synthetic */ zzcai zza;
    public final /* synthetic */ Future zzb;

    public /* synthetic */ zzbbs(zzcai zzcaiVar, Future future) {
        this.zza = zzcaiVar;
        this.zzb = future;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zza.isCancelled()) {
            this.zzb.cancel(true);
        }
    }
}
