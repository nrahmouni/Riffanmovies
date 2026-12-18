package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzcvm {
    @Nullable
    public static final zzbxy zza(Context context, VersionInfoParcel versionInfoParcel, zzfbt zzfbtVar, zzbxu zzbxuVar) {
        zzbxv zzbxvVar = zzfbtVar.zzA;
        if (zzbxvVar == null) {
            return null;
        }
        zzfby zzfbyVar = zzfbtVar.zzs;
        return new zzbxt(context, versionInfoParcel, zzbxvVar, zzfbyVar == null ? null : zzfbyVar.zzb, zzbxuVar);
    }
}
