package com.google.android.gms.internal.ads;

import android.content.Intent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zzerl implements zzhfy {
    private final zzhgh zza;
    private final zzhgh zzb;

    public zzerl(zzhgh zzhghVar, zzhgh zzhghVar2) {
        this.zza = zzhghVar;
        this.zzb = zzhghVar2;
    }

    /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
    public final zzerj zzb() {
        return new zzerj(((zzchg) this.zza).zza(), (Intent) this.zzb.zzb());
    }
}
