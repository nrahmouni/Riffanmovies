package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzduq implements zzhfy {
    private final zzhgh zza;

    public zzduq(zzhgh zzhghVar, zzhgh zzhghVar2) {
        this.zza = zzhghVar;
    }

    public static zzddo zza(zzdup zzdupVar, Executor executor) {
        return new zzddo(zzdupVar, executor);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza((zzdup) this.zza.zzb(), zzffm.zzc());
    }
}
