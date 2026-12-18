package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzelv implements zzetu {
    private final Clock zza;
    private final zzfco zzb;

    public zzelv(Clock clock, zzfco zzfcoVar) {
        this.zza = clock;
        this.zzb = zzfcoVar;
    }

    public final int zza() {
        return 4;
    }

    public final o5.i zzb() {
        return zzgdb.zzh(new zzelw(this.zzb, this.zza.currentTimeMillis()));
    }
}
