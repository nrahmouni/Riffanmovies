package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzgcy implements Runnable {
    public final Future zza;
    public final zzgcx zzb;

    public zzgcy(Future future, zzgcx zzgcxVar) {
        this.zza = future;
        this.zzb = zzgcxVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable thZza;
        Future future = this.zza;
        if ((future instanceof zzgef) && (thZza = zzgeg.zza((zzgef) future)) != null) {
            this.zzb.zza(thZza);
            return;
        }
        try {
            this.zzb.zzb(zzgdb.zzp(future));
        } catch (ExecutionException e) {
            this.zzb.zza(e.getCause());
        } catch (Throwable th) {
            this.zzb.zza(th);
        }
    }

    public final String toString() {
        zzfuy zzfuyVarZza = zzfva.zza(this);
        zzfuyVarZza.zza(this.zzb);
        return zzfuyVarZza.toString();
    }
}
