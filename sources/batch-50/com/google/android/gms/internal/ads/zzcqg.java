package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzcqg implements zzhfy {
    private final zzhgh zza;
    private final zzhgh zzb;

    public zzcqg(zzhgh zzhghVar, zzhgh zzhghVar2) {
        this.zza = zzhghVar;
        this.zzb = zzhghVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzhgn, com.google.android.gms.internal.ads.zzhgm
    /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
    public final zzcqf zzb() {
        return new zzcqf(((zzcpl) this.zza).zza(), (Executor) this.zzb.zzb());
    }
}
