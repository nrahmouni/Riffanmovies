package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zzepv implements zzhfy {
    private final zzhgh zza;
    private final zzhgh zzb;

    public zzepv(zzhgh zzhghVar, zzhgh zzhghVar2) {
        this.zza = zzhghVar;
        this.zzb = zzhghVar2;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzesg(((zzeoi) this.zza).zza(), ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzmy)).intValue(), (ScheduledExecutorService) this.zzb.zzb());
    }
}
