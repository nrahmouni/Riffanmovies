package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@VisibleForTesting
public final class zzvb extends zzbl {
    private final zzap zzb;

    public zzvb(zzap zzapVar) {
        this.zzb = zzapVar;
    }

    public final int zzb() {
        return 1;
    }

    public final int zzc() {
        return 1;
    }

    public final zzbj zzd(int i, zzbj zzbjVar, boolean z) {
        zzbjVar.zzi(z ? 0 : null, z ? zzva.zzc : null, 0, -9223372036854775807L, 0L, zzb.zza, true);
        return zzbjVar;
    }

    public final int zza(Object obj) {
        return obj == zzva.zzc ? 0 : -1;
    }

    public final zzbk zze(int i, zzbk zzbkVar, long j) {
        zzbkVar.zza(zzbk.zza, this.zzb, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
        zzbkVar.zzk = true;
        return zzbkVar;
    }

    public final Object zzf(int i) {
        return zzva.zzc;
    }
}
