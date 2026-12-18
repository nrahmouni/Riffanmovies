package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzchf implements zzhfy {
    private final zzhgh zza;

    public zzchf(zzhgh zzhghVar) {
        this.zza = zzhghVar;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        ApplicationInfo applicationInfo = ((zzchg) this.zza).zza().getApplicationInfo();
        zzhgg.zzb(applicationInfo);
        return applicationInfo;
    }
}
