package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class zzdkz implements zzhfy {
    private final zzhgh zza;
    private final zzhgh zzb;

    public zzdkz(zzdkr zzdkrVar, zzhgh zzhghVar, zzhgh zzhghVar2) {
        this.zza = zzhghVar;
        this.zzb = zzhghVar2;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzddo(((zzdoc) this.zza).zza(), (Executor) this.zzb.zzb());
    }
}
