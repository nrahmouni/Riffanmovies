package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdxh implements zzhfy {
    private final zzhgh zza;
    private final zzhgh zzb;
    private final zzhgh zzc;

    public zzdxh(zzhgh zzhghVar, zzhgh zzhghVar2, zzhgh zzhghVar3, zzhgh zzhghVar4, zzhgh zzhghVar5) {
        this.zza = zzhghVar;
        this.zzb = zzhghVar4;
        this.zzc = zzhghVar5;
    }

    /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
    public final zzdxg zzb() {
        return new zzdxg((ScheduledExecutorService) this.zza.zzb(), zzffm.zzc(), zzffs.zzc(), ((zzdyd) this.zzb).zzb(), zzhfx.zza(this.zzc));
    }
}
