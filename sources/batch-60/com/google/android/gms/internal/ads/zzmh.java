package com.google.android.gms.internal.ads;

import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzmh {
    public static final zzmh zza = new zzmh(new zzmg());
    public final zzfyk zzb;

    @Nullable
    @FloatRange(from = 0.0d, to = 1.0d)
    public final Double zzc = null;

    @Nullable
    @FloatRange(from = 0.0d, to = 1.0d)
    public final Double zzd = null;
    public final boolean zze = true;
    public final boolean zzf = false;

    private zzmh(zzmg zzmgVar) {
        this.zzb = zzmgVar.zza;
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof zzmh) && this.zzb.equals(((zzmh) obj).zzb);
    }

    public final int hashCode() {
        return Objects.hash(this.zzb, null, null, Boolean.TRUE, Boolean.FALSE);
    }
}
