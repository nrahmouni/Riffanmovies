package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzfxb extends zzfzq implements Serializable {
    public final zzfut zza;
    public final zzfzq zzb;

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfxb) {
            zzfxb zzfxbVar = (zzfxb) obj;
            if (this.zza.equals(zzfxbVar.zza) && this.zzb.equals(zzfxbVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb});
    }

    @Override // com.google.android.gms.internal.ads.zzfzq, java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        zzfut zzfutVar = this.zza;
        return this.zzb.compare(zzfutVar.apply(obj), zzfutVar.apply(obj2));
    }

    public final String toString() {
        zzfut zzfutVar = this.zza;
        return this.zzb.toString() + ".onResultOf(" + zzfutVar.toString() + ")";
    }

    public zzfxb(zzfut zzfutVar, zzfzq zzfzqVar) {
        this.zza = zzfutVar;
        this.zzb = zzfzqVar;
    }
}
