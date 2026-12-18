package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzfwa {
    public static zzfvw zza(zzfvw zzfvwVar) {
        if ((zzfvwVar instanceof zzfvz) || (zzfvwVar instanceof zzfvx)) {
            return zzfvwVar;
        }
        return zzfvwVar instanceof Serializable ? new zzfvx(zzfvwVar) : new zzfvz(zzfvwVar);
    }
}
