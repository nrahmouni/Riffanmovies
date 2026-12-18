package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdsc {
    private final zzdsh zza;
    private final Executor zzb;
    private final Map zzc;

    public final zzdsb zza() {
        zzdsb zzdsbVar = new zzdsb(this);
        zzdsb.zza(zzdsbVar);
        return zzdsbVar;
    }

    public final void zze() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzlQ)).booleanValue()) {
            zzdsb zzdsbVarZza = zza();
            zzdsbVarZza.zzb("action", "pecr");
            zzdsbVarZza.zzj();
        }
    }

    public zzdsc(zzdsh zzdshVar, Executor executor) {
        this.zza = zzdshVar;
        this.zzc = zzdshVar.zza();
        this.zzb = executor;
    }
}
