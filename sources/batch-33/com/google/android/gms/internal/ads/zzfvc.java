package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class zzfvc implements Serializable {
    public static zzfvc zzc() {
        return zzfui.zza;
    }

    public abstract zzfvc zza(zzfut zzfutVar);

    public abstract Object zzb(Object obj);

    public static zzfvc zzd(Object obj) {
        return obj == null ? zzfui.zza : new zzfvj(obj);
    }
}
