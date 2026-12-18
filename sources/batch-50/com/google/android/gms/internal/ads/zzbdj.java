package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@Deprecated
public final class zzbdj {
    public static boolean zza(@Nullable zzbdr zzbdrVar, @Nullable zzbdo zzbdoVar, String... strArr) {
        if (zzbdoVar == null) {
            return false;
        }
        zzbdrVar.zze(zzbdoVar, com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime(), strArr);
        return true;
    }
}
