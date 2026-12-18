package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzeol {
    public final o5.i zza;
    private final long zzb;
    private final Clock zzc;

    public final boolean zza() {
        return this.zzb < this.zzc.elapsedRealtime();
    }

    public zzeol(o5.i iVar, long j, Clock clock) {
        this.zza = iVar;
        this.zzc = clock;
        this.zzb = clock.elapsedRealtime() + j;
    }
}
