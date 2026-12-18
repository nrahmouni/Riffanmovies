package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class zzehd implements zzhfy {
    private final zzehc zza;
    private final zzhgh zzb;
    private final zzhgh zzc;
    private final zzhgh zzd;
    private final zzhgh zze;

    public zzehd(zzehc zzehcVar, zzhgh zzhghVar, zzhgh zzhghVar2, zzhgh zzhghVar3, zzhgh zzhghVar4) {
        this.zza = zzehcVar;
        this.zzb = zzhghVar;
        this.zzc = zzhghVar2;
        this.zzd = zzhghVar3;
        this.zze = zzhghVar4;
    }

    public final /* synthetic */ Object zzb() {
        return this.zza.zza((Clock) this.zzb.zzb(), ((zzegw) this.zzc).zzb(), (zzedj) this.zzd.zzb(), (zzfjq) this.zze.zzb());
    }
}
