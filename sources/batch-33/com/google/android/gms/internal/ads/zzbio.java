package com.google.android.gms.internal.ads;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzbio {
    private final com.google.android.gms.ads.formats.zzg zza;

    @Nullable
    private final com.google.android.gms.ads.formats.zzf zzb;

    @Nullable
    @GuardedBy("this")
    private zzbhi zzc;

    public zzbio(com.google.android.gms.ads.formats.zzg zzgVar, @Nullable com.google.android.gms.ads.formats.zzf zzfVar) {
        this.zza = zzgVar;
        this.zzb = zzfVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized zzbhi zzf(zzbhh zzbhhVar) {
        zzbhi zzbhiVar = this.zzc;
        if (zzbhiVar != null) {
            return zzbhiVar;
        }
        zzbhi zzbhiVar2 = new zzbhi(zzbhhVar);
        this.zzc = zzbhiVar2;
        return zzbhiVar2;
    }

    @Nullable
    public final zzbhr zzc() {
        zzbin zzbinVar = null;
        if (this.zzb == null) {
            return null;
        }
        return new zzbil(this, zzbinVar);
    }

    public final zzbhu zzd() {
        return new zzbim(this, null);
    }
}
