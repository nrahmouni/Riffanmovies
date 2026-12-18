package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class zzdij {

    @Nullable
    private zzbgk zza;

    public zzdij(zzdhu zzdhuVar) {
        this.zza = zzdhuVar;
    }

    @Nullable
    public final synchronized zzbgk zza() {
        return this.zza;
    }

    public final synchronized void zzb(@Nullable zzbgk zzbgkVar) {
        this.zza = zzbgkVar;
    }
}
