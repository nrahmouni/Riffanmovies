package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzaqh {

    @Nullable
    public final Object zza;

    @Nullable
    public final zzapk zzb;

    @Nullable
    public final zzaqk zzc;
    public boolean zzd;

    private zzaqh(zzaqk zzaqkVar) {
        this.zzd = false;
        this.zza = null;
        this.zzb = null;
        this.zzc = zzaqkVar;
    }

    private zzaqh(@Nullable Object obj, @Nullable zzapk zzapkVar) {
        this.zzd = false;
        this.zza = obj;
        this.zzb = zzapkVar;
        this.zzc = null;
    }

    public static zzaqh zza(zzaqk zzaqkVar) {
        return new zzaqh(zzaqkVar);
    }

    public static zzaqh zzb(@Nullable Object obj, @Nullable zzapk zzapkVar) {
        return new zzaqh(obj, zzapkVar);
    }

    public final boolean zzc() {
        return this.zzc == null;
    }
}
