package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzemy implements zzett {

    @Nullable
    private final String zza;
    private final boolean zzb;

    public zzemy(@Nullable String str, boolean z) {
        this.zza = str;
        this.zzb = z;
    }

    public final /* synthetic */ void zza(Object obj) {
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        String str = this.zza;
        zzcut zzcutVar = (zzcut) obj;
        if (str != null) {
            Bundle bundleZza = zzfdc.zza(zzcutVar.zza, "pii");
            bundleZza.putString("afai", str);
            bundleZza.putBoolean("is_afai_lat", this.zzb);
        }
    }
}
