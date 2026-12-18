package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzcqn {
    private final zzcyo zza;

    @Nullable
    private final zzdau zzb;

    public zzcqn(zzcyo zzcyoVar, @Nullable zzdau zzdauVar) {
        this.zza = zzcyoVar;
        this.zzb = zzdauVar;
    }

    public final zzcyo zza() {
        return this.zza;
    }

    @Nullable
    public final zzdau zzb() {
        return this.zzb;
    }

    public final zzddo zzc() {
        zzdau zzdauVar = this.zzb;
        return zzdauVar != null ? new zzddo(zzdauVar, zzcad.zzg) : new zzddo(new zzcqm(this), zzcad.zzg);
    }
}
