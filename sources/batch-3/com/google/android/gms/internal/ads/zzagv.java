package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zzagv extends zzahd {
    public final byte[] zza;

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzagv.class == obj.getClass()) {
            zzagv zzagvVar = (zzagv) obj;
            if (((zzahd) this).zzf.equals(((zzahd) zzagvVar).zzf) && Arrays.equals(this.zza, zzagvVar.zza)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((zzahd) this).zzf.hashCode() + 527) * 31) + Arrays.hashCode(this.zza);
    }

    public zzagv(String str, byte[] bArr) {
        super(str);
        this.zza = bArr;
    }
}
