package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@Deprecated
public final class zzbdi {
    public static final void zza(zzbdh zzbdhVar, @Nullable zzbdf zzbdfVar) {
        if (zzbdfVar.zza() != null) {
            if (!TextUtils.isEmpty(zzbdfVar.zzb())) {
                zzbdhVar.zzd(zzbdfVar.zza(), zzbdfVar.zzb(), zzbdfVar.zzc(), zzbdfVar.zzd());
                return;
            }
            throw new IllegalArgumentException("AfmaVersion can't be null or empty. Please set up afmaVersion in CsiConfiguration.");
        }
        throw new IllegalArgumentException("Context can't be null. Please set up context in CsiConfiguration.");
    }
}
