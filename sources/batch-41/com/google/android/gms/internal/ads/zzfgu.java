package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzfgu implements zzhfy {
    private final zzhgh zza;
    private final zzhgh zzb;

    public zzfgu(zzhgh zzhghVar, zzhgh zzhghVar2, zzhgh zzhghVar3) {
        this.zza = zzhghVar2;
        this.zzb = zzhghVar3;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzfgs(zzffm.zzc(), (ScheduledExecutorService) this.zza.zzb(), ((zzfgv) this.zzb).zzb());
    }
}
