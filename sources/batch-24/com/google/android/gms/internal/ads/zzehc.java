package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.common.util.Clock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class zzehc {

    @Nullable
    private zzegt zza;

    public zzehc() {
    }

    private zzehc(zzegt zzegtVar) {
        this.zza = zzegtVar;
    }

    public static zzehc zzb(zzegt zzegtVar) {
        return new zzehc(zzegtVar);
    }

    public final zzegt zza(Clock clock, zzegv zzegvVar, zzedj zzedjVar, zzfjq zzfjqVar) {
        zzegt zzegtVar = this.zza;
        return zzegtVar != null ? zzegtVar : new zzegt(clock, zzegvVar, zzedjVar, zzfjqVar);
    }
}
