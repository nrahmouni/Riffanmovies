package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgmv {
    public static final zzgmv zza = new zzgmt().zza();
    private final Map zzb;

    public /* synthetic */ zzgmv(Map map, zzgmu zzgmuVar) {
        this.zzb = map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzgmv) {
            return this.zzb.equals(((zzgmv) obj).zzb);
        }
        return false;
    }

    public final int hashCode() {
        return this.zzb.hashCode();
    }

    public final String toString() {
        return this.zzb.toString();
    }

    public final boolean zza() {
        return this.zzb.isEmpty();
    }
}
