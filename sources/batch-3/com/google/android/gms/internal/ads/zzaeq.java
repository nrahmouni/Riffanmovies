package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zzaeq {
    public final zzaet zza;
    public final zzaet zzb;

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzaeq.class == obj.getClass()) {
            zzaeq zzaeqVar = (zzaeq) obj;
            if (this.zza.equals(zzaeqVar.zza) && this.zzb.equals(zzaeqVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        zzaet zzaetVar = this.zza;
        zzaet zzaetVar2 = this.zzb;
        return "[" + zzaetVar.toString() + (zzaetVar.equals(zzaetVar2) ? "" : ", ".concat(zzaetVar2.toString())) + "]";
    }

    public zzaeq(zzaet zzaetVar, zzaet zzaetVar2) {
        this.zza = zzaetVar;
        this.zzb = zzaetVar2;
    }
}
