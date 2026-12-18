package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzfxr extends zzfxu {
    public zzfxr() {
        super(null);
    }

    public static final zzfxu zzf(int i) {
        if (i < 0) {
            return zzfxu.zzb;
        }
        return i > 0 ? zzfxu.zzc : zzfxu.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzfxu
    public final int zza() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzfxu
    public final zzfxu zzb(int i, int i2) {
        return zzf(Integer.compare(i, i2));
    }

    @Override // com.google.android.gms.internal.ads.zzfxu
    public final zzfxu zzc(Object obj, Object obj2, Comparator comparator) {
        return zzf(comparator.compare(obj, obj2));
    }

    @Override // com.google.android.gms.internal.ads.zzfxu
    public final zzfxu zzd(boolean z, boolean z2) {
        return zzf(Boolean.compare(z, z2));
    }

    @Override // com.google.android.gms.internal.ads.zzfxu
    public final zzfxu zze(boolean z, boolean z2) {
        return zzf(Boolean.compare(z2, z));
    }
}
