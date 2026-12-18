package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzgdw implements Runnable {
    public zzgdz zza;

    public zzgdw(zzgdz zzgdzVar) {
        this.zza = zzgdzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o5.i iVar;
        zzgdz zzgdzVar = this.zza;
        if (zzgdzVar == null || (iVar = zzgdzVar.zza) == null) {
            return;
        }
        this.zza = null;
        if (iVar.isDone()) {
            zzgdzVar.zzn(iVar);
            return;
        }
        try {
            ScheduledFuture scheduledFuture = zzgdzVar.zzb;
            zzgdzVar.zzb = null;
            String str = "Timed out";
            try {
                if (scheduledFuture != null) {
                    long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        str = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                    }
                }
                zzgdzVar.zzd(new zzgdx(str + ": " + iVar.toString(), null));
                iVar.cancel(true);
            } catch (Throwable th) {
                zzgdzVar.zzd(new zzgdx(str, null));
                throw th;
            }
        } catch (Throwable th2) {
            iVar.cancel(true);
            throw th2;
        }
    }
}
