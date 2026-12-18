package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzbye implements zzhfy {
    private final zzhgh zza;
    private final zzhgh zzb;

    public zzbye(zzhgh zzhghVar, zzhgh zzhghVar2) {
        this.zza = zzhghVar;
        this.zzb = zzhghVar2;
    }

    /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
    public final zzbyd zzb() {
        return new zzbyd((Clock) this.zza.zzb(), (zzbyb) this.zzb.zzb());
    }
}
