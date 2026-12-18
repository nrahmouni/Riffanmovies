package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class zzegf implements zzhfy {
    private final zzhgh zza;
    private final zzhgh zzb;
    private final zzhgh zzc;
    private final zzhgh zzd;

    public zzegf(zzhgh zzhghVar, zzhgh zzhghVar2, zzhgh zzhghVar3, zzhgh zzhghVar4, zzhgh zzhghVar5) {
        this.zza = zzhghVar2;
        this.zzb = zzhghVar3;
        this.zzc = zzhghVar4;
        this.zzd = zzhghVar5;
    }

    /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
    public final zzegd zzb() {
        return new zzegd(zzffm.zzc(), (ScheduledExecutorService) this.zza.zzb(), (zzcqy) this.zzb.zzb(), (zzegt) this.zzc.zzb(), (zzfjm) this.zzd.zzb());
    }
}
