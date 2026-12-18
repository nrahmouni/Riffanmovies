package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzfmc {
    private final zzfnq zza;
    private final String zzb;
    private final zzflk zzc;
    private final String zzd = "Ad overlay";

    public final zzflk zza() {
        return this.zzc;
    }

    public final zzfnq zzb() {
        return this.zza;
    }

    public final String zzc() {
        return this.zzd;
    }

    public final String zzd() {
        return this.zzb;
    }

    public zzfmc(View view, zzflk zzflkVar, @Nullable String str) {
        this.zza = new zzfnq(view);
        this.zzb = view.getClass().getCanonicalName();
        this.zzc = zzflkVar;
    }
}
