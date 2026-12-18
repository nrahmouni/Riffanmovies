package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzgcz {
    private final boolean zza;
    private final zzfyf zzb;

    public /* synthetic */ zzgcz(boolean z, zzfyf zzfyfVar, zzgda zzgdaVar) {
        this.zza = z;
        this.zzb = zzfyfVar;
    }

    public final o5.i zza(Callable callable, Executor executor) {
        return new zzgco(this.zzb, this.zza, executor, callable);
    }
}
