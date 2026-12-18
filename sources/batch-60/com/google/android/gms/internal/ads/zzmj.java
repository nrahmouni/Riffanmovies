package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@Deprecated
public final class zzmj {
    private final zziw zza;

    @Deprecated
    public final zzmj zza(zzkx zzkxVar) {
        zziw zziwVar = this.zza;
        zzdd.zzf(!zziwVar.zzs);
        zzkxVar.getClass();
        zziwVar.zzf = new zzio(zzkxVar);
        return this;
    }

    @Deprecated
    public final zzmj zzb(zzzd zzzdVar) {
        zziw zziwVar = this.zza;
        zzdd.zzf(!zziwVar.zzs);
        zzzdVar.getClass();
        zziwVar.zze = new zziv(zzzdVar);
        return this;
    }

    @Deprecated
    public final zzmk zzc() {
        zziw zziwVar = this.zza;
        zzdd.zzf(!zziwVar.zzs);
        zziwVar.zzs = true;
        return new zzmk(zziwVar);
    }

    @Deprecated
    public zzmj(Context context, zzcek zzcekVar) {
        this.zza = new zziw(context, zzcekVar);
    }
}
