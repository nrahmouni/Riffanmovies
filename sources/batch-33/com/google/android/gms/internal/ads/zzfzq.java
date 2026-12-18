package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class zzfzq implements Comparator {
    public static zzfzq zzc() {
        return zzfzo.zza;
    }

    @Override // java.util.Comparator
    public abstract int compare(Object obj, Object obj2);

    public static zzfzq zzb(Comparator comparator) {
        return new zzfxq(comparator);
    }

    public zzfzq zza() {
        return new zzfzz(this);
    }

    public final zzfzq zzd(zzfut zzfutVar) {
        return new zzfxb(zzfutVar, this);
    }
}
