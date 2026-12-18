package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdxm implements zzhfy {
    private final zzhgh zza;
    private final zzhgh zzb;
    private final zzhgh zzc;
    private final zzhgh zzd;
    private final zzhgh zze;
    private final zzhgh zzf;

    public zzdxm(zzhgh zzhghVar, zzhgh zzhghVar2, zzhgh zzhghVar3, zzhgh zzhghVar4, zzhgh zzhghVar5, zzhgh zzhghVar6, zzhgh zzhghVar7) {
        this.zza = zzhghVar;
        this.zzb = zzhghVar2;
        this.zzc = zzhghVar3;
        this.zzd = zzhghVar5;
        this.zze = zzhghVar6;
        this.zzf = zzhghVar7;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdxl(((zzchg) this.zza).zza(), ((zzcvi) this.zzb).zza(), ((zzdwn) this.zzc).zzb(), zzffm.zzc(), (ScheduledExecutorService) this.zzd.zzb(), (zzeao) this.zze.zzb(), (zzfhm) this.zzf.zzb());
    }
}
