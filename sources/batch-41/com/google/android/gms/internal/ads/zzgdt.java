package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzgdt {
    public static Executor zzc() {
        return zzgcp.INSTANCE;
    }

    public static zzgdm zza(ExecutorService executorService) {
        if (executorService instanceof zzgdm) {
            return (zzgdm) executorService;
        }
        return executorService instanceof ScheduledExecutorService ? new zzgds((ScheduledExecutorService) executorService) : new zzgdp(executorService);
    }

    public static zzgdn zzb(ScheduledExecutorService scheduledExecutorService) {
        return new zzgds(scheduledExecutorService);
    }

    public static Executor zzd(final Executor executor, final zzgbp zzgbpVar) {
        executor.getClass();
        if (executor == zzgcp.INSTANCE) {
            return executor;
        }
        return new Executor() { // from class: com.google.android.gms.internal.ads.zzgdo
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                zzgdt.zze(executor, zzgbpVar, runnable);
            }
        };
    }

    public static /* synthetic */ void zze(Executor executor, zzgbp zzgbpVar, Runnable runnable) {
        try {
            executor.execute(runnable);
        } catch (RejectedExecutionException e) {
            zzgbpVar.zzd(e);
        }
    }
}
