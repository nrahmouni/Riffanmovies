package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzgec extends zzgcr implements RunnableFuture {
    private volatile zzgdj zza;

    public zzgec(zzgch zzgchVar) {
        this.zza = new zzgea(this, zzgchVar);
    }

    public zzgec(Callable callable) {
        this.zza = new zzgeb(this, callable);
    }

    public static zzgec zze(Runnable runnable, Object obj) {
        return new zzgec(Executors.callable(runnable, obj));
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        zzgdj zzgdjVar = this.zza;
        if (zzgdjVar != null) {
            zzgdjVar.run();
        }
        this.zza = null;
    }

    @Override // com.google.android.gms.internal.ads.zzgbp
    public final String zza() {
        zzgdj zzgdjVar = this.zza;
        if (zzgdjVar == null) {
            return super.zza();
        }
        return "task=[" + zzgdjVar.toString() + "]";
    }

    @Override // com.google.android.gms.internal.ads.zzgbp
    public final void zzb() {
        zzgdj zzgdjVar;
        if (zzo() && (zzgdjVar = this.zza) != null) {
            zzgdjVar.zzh();
        }
        this.zza = null;
    }
}
