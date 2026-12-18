package com.google.android.gms.internal.ads;

import androidx.annotation.IntRange;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class zzaf {

    @IntRange(from = 0)
    public final long zza;
    public final long zzb;
    public final boolean zzc;
    public final boolean zzd;
    public final boolean zze;
    public final boolean zzf;

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzaf)) {
            return false;
        }
        long j = ((zzaf) obj).zza;
        return true;
    }

    public final int hashCode() {
        return ((int) (-9223372034707292160L)) * 923521;
    }

    static {
        new zzaf(new zzae());
        String str = zzex.zza;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
    }

    private zzaf(zzae zzaeVar) {
        String str = zzex.zza;
        this.zza = 0L;
        this.zzb = Long.MIN_VALUE;
        this.zzc = false;
        this.zzd = false;
        this.zze = false;
        this.zzf = false;
    }
}
