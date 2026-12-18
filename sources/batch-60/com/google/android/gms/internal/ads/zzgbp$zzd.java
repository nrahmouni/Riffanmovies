package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzgbp$zzd {
    public static final zzgbp$zzd zza = new zzgbp$zzd();
    public zzgbp$zzd next;
    public final Runnable zzb;
    public final Executor zzc;

    public zzgbp$zzd() {
        this.zzb = null;
        this.zzc = null;
    }

    public zzgbp$zzd(Runnable runnable, Executor executor) {
        this.zzb = runnable;
        this.zzc = executor;
    }
}
