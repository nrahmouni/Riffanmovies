package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzemg implements zzhfy {
    private final zzhgh zza;
    private final zzhgh zzb;

    public zzemg(zzhgh zzhghVar, zzhgh zzhghVar2, zzhgh zzhghVar3) {
        this.zza = zzhghVar;
        this.zzb = zzhghVar3;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzeme((o5.i) this.zza.zzb(), zzffm.zzc(), (ScheduledExecutorService) this.zzb.zzb());
    }
}
