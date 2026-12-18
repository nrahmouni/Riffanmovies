package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class zzafx extends zzadf {
    public zzafx(final zzaee zzaeeVar, int i, long j, long j2) {
        long j3;
        Objects.requireNonNull(zzaeeVar);
        zzadc zzadcVar = new zzadc() { // from class: com.google.android.gms.internal.ads.zzafu
            @Override // com.google.android.gms.internal.ads.zzadc
            public final long zza(long j4) {
                return zzaeeVar.zzb(j4);
            }
        };
        zzafv zzafvVar = new zzafv(zzaeeVar, i, null);
        long jZza = zzaeeVar.zza();
        long j4 = zzaeeVar.zzj;
        int i2 = zzaeeVar.zzd;
        if (i2 > 0) {
            j3 = ((((long) i2) + ((long) zzaeeVar.zzc)) / 2) + 1;
        } else {
            int i3 = zzaeeVar.zza;
            long j5 = 4096;
            if (i3 == zzaeeVar.zzb && i3 > 0) {
                j5 = i3;
            }
            j3 = (((j5 * ((long) zzaeeVar.zzg)) * ((long) zzaeeVar.zzh)) / 8) + 64;
        }
        super(zzadcVar, zzafvVar, jZza, 0L, j4, j, j2, j3, Math.max(6, zzaeeVar.zzc));
    }
}
