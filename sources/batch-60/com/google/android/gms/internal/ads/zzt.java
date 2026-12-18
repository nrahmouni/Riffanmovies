package com.google.android.gms.internal.ads;

import android.util.SparseBooleanArray;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzt {
    private final SparseBooleanArray zza = new SparseBooleanArray();
    private boolean zzb;

    public final zzt zza(int i) {
        zzdd.zzf(!this.zzb);
        this.zza.append(i, true);
        return this;
    }

    public final zzv zzb() {
        zzdd.zzf(!this.zzb);
        this.zzb = true;
        return new zzv(this.zza, null);
    }
}
