package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzze {
    public final int zza;
    public final zzme[] zzb;
    public final zzyw[] zzc;
    public final zzbt zzd;

    @Nullable
    public final Object zze;

    public final boolean zza(@Nullable zzze zzzeVar, int i) {
        return zzzeVar != null && Objects.equals(this.zzb[i], zzzeVar.zzb[i]) && Objects.equals(this.zzc[i], zzzeVar.zzc[i]);
    }

    public final boolean zzb(int i) {
        return this.zzb[i] != null;
    }

    public zzze(zzme[] zzmeVarArr, zzyw[] zzywVarArr, zzbt zzbtVar, @Nullable Object obj) {
        boolean z;
        int length = zzmeVarArr.length;
        if (length == zzywVarArr.length) {
            z = true;
        } else {
            z = false;
        }
        zzdd.zzd(z);
        this.zzb = zzmeVarArr;
        this.zzc = (zzyw[]) zzywVarArr.clone();
        this.zzd = zzbtVar;
        this.zze = obj;
        this.zza = length;
    }
}
