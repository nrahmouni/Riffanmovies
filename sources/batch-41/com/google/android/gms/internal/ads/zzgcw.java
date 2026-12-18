package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class zzgcw extends zzgcu implements o5.i {
    @Override // com.google.android.gms.internal.ads.zzgcu
    public /* bridge */ /* synthetic */ Future zzb() {
        throw null;
    }

    public abstract o5.i zzc();

    public final void addListener(Runnable runnable, Executor executor) {
        zzc().addListener(runnable, executor);
    }
}
