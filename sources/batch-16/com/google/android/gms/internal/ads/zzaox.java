package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
final class zzaox implements zzaes {
    private final zzaou zza;
    private final int zzb;
    private final long zzc;
    private final long zzd;
    private final long zze;

    public final long zza() {
        return this.zze;
    }

    public final boolean zzh() {
        return true;
    }

    private final long zzb(long j) {
        return zzex.zzu(j * ((long) this.zzb), 1000000L, this.zza.zzc, RoundingMode.DOWN);
    }

    public final zzaeq zzg(long j) {
        long j2 = this.zzb;
        zzaou zzaouVar = this.zza;
        long j3 = (((long) zzaouVar.zzc) * j) / (j2 * 1000000);
        String str = zzex.zza;
        long j4 = this.zzd - 1;
        long jMax = Math.max(0L, Math.min(j3, j4));
        long j5 = zzaouVar.zzd;
        long jZzb = zzb(jMax);
        long j6 = this.zzc;
        zzaet zzaetVar = new zzaet(jZzb, (jMax * j5) + j6);
        if (jZzb >= j || jMax == j4) {
            return new zzaeq(zzaetVar, zzaetVar);
        }
        long j7 = jMax + 1;
        return new zzaeq(zzaetVar, new zzaet(zzb(j7), j6 + (j5 * j7)));
    }

    public zzaox(zzaou zzaouVar, int i, long j, long j2) {
        this.zza = zzaouVar;
        this.zzb = i;
        this.zzc = j;
        long j3 = (j2 - j) / ((long) zzaouVar.zzd);
        this.zzd = j3;
        this.zze = zzb(j3);
    }
}
