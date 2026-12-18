package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class zzfxu {
    private static final zzfxu zza = new zzfxr();
    private static final zzfxu zzb = new zzfxs(-1);
    private static final zzfxu zzc = new zzfxs(1);

    public /* synthetic */ zzfxu(zzfxt zzfxtVar) {
    }

    public static zzfxu zzj() {
        return zza;
    }

    public abstract int zza();

    public abstract zzfxu zzb(int i, int i2);

    public abstract zzfxu zzc(Object obj, Object obj2, Comparator comparator);

    public abstract zzfxu zzd(boolean z, boolean z2);

    public abstract zzfxu zze(boolean z, boolean z2);
}
