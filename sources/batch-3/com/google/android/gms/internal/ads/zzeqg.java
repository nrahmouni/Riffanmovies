package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zzeqg implements zzhfy {
    private final zzhgh zza;
    private final zzhgh zzb;

    public zzeqg(zzhgh zzhghVar, zzhgh zzhghVar2) {
        this.zza = zzhghVar;
        this.zzb = zzhghVar2;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzesg(((zzese) this.zza).zzb(), ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzmt)).intValue(), (ScheduledExecutorService) this.zzb.zzb());
    }
}
