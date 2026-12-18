package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzaah implements zzaai {
    public final /* synthetic */ Executor zza;
    public final /* synthetic */ zzdn zzb;

    public zzaah(Executor executor, zzdn zzdnVar) {
        this.zza = executor;
        this.zzb = zzdnVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.zza.execute(runnable);
    }

    @Override // com.google.android.gms.internal.ads.zzaai
    public final void zza() {
        this.zzb.zza(this.zza);
    }
}
