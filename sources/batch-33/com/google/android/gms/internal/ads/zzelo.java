package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.core.content.ContextCompat;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzelo implements zzetu {
    private final Context zza;

    public zzelo(Context context) {
        this.zza = context;
    }

    public final int zza() {
        return 2;
    }

    public final o5.i zzb() {
        return zzgdb.zzh(new zzelp(ContextCompat.checkSelfPermission(this.zza, "com.google.android.gms.permission.AD_ID") == 0));
    }
}
