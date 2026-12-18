package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzems {
    private final AtomicBoolean zza = new AtomicBoolean(false);

    @Nullable
    private zzemr zzb;

    @Nullable
    public final zzemr zza() {
        return this.zzb;
    }

    public final void zzb(zzemr zzemrVar) {
        this.zzb = zzemrVar;
    }

    public final void zzc(boolean z) {
        this.zza.set(true);
    }

    public final boolean zzd() {
        return this.zza.get();
    }
}
