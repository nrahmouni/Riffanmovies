package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzbt {
    public static final zzbt zza = new zzbt(zzfyf.zzn());
    private final zzfyf zzb;

    public final zzfyf zza() {
        return this.zzb;
    }

    public final boolean zzb(int i) {
        int i2 = 0;
        while (true) {
            zzfyf zzfyfVar = this.zzb;
            if (i2 >= zzfyfVar.size()) {
                return false;
            }
            zzbs zzbsVar = (zzbs) zzfyfVar.get(i2);
            if (zzbsVar.zzc() && zzbsVar.zza() == i) {
                return true;
            }
            i2++;
        }
    }

    static {
        String str = zzex.zza;
        Integer.toString(0, 36);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzbt.class != obj.getClass()) {
            return false;
        }
        return this.zzb.equals(((zzbt) obj).zzb);
    }

    public final int hashCode() {
        return this.zzb.hashCode();
    }

    public zzbt(List list) {
        this.zzb = zzfyf.zzl(list);
    }
}
