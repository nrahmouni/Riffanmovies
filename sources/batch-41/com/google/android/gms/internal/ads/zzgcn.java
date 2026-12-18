package com.google.android.gms.internal.ads;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
abstract class zzgcn extends zzgdj {
    private final Executor zza;
    public final /* synthetic */ zzgco zzb;

    public abstract void zzc(Object obj);

    public zzgcn(zzgco zzgcoVar, Executor executor) {
        this.zzb = zzgcoVar;
        executor.getClass();
        this.zza = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzgdj
    public final void zzd(Throwable th) {
        zzgco zzgcoVar = this.zzb;
        zzgcoVar.zza = null;
        if (th instanceof ExecutionException) {
            zzgcoVar.zzd(((ExecutionException) th).getCause());
        } else if (th instanceof CancellationException) {
            zzgcoVar.cancel(false);
        } else {
            zzgcoVar.zzd(th);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgdj
    public final void zze(Object obj) {
        this.zzb.zza = null;
        zzc(obj);
    }

    public final void zzf() {
        try {
            this.zza.execute(this);
        } catch (RejectedExecutionException e) {
            this.zzb.zzd(e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgdj
    public final boolean zzg() {
        return this.zzb.isDone();
    }
}
