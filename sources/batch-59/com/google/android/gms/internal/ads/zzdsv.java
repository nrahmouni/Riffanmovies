package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdsv implements zzhfy {
    private final zzdsr zza;
    private final zzhgh zzb;

    public zzdsv(zzdsr zzdsrVar, zzhgh zzhghVar, zzhgh zzhghVar2) {
        this.zza = zzdsrVar;
        this.zzb = zzhghVar;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza(this.zza, (zzdtb) this.zzb.zzb(), zzffm.zzc());
    }

    public static Set zza(zzdsr zzdsrVar, zzdtb zzdtbVar, Executor executor) {
        Set setZzd = zzdsr.zzd(zzdtbVar, executor);
        zzhgg.zzb(setZzd);
        return setZzd;
    }
}
