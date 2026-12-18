package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzaih implements zzaie {
    private final long zza;
    private final int zzb;
    private final long zzc;
    private final int zzd;
    private final long zze;
    private final long zzf;

    @Nullable
    private final long[] zzg;

    private zzaih(long j, int i, long j2, int i2, long j3, @Nullable long[] jArr) {
        this.zza = j;
        this.zzb = i;
        this.zzc = j2;
        this.zzd = i2;
        this.zze = j3;
        this.zzg = jArr;
        this.zzf = j3 != -1 ? j + j3 : -1L;
    }

    private final long zzf(int i) {
        return (this.zzc * ((long) i)) / 100;
    }

    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzaie
    public final int zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzaie
    public final long zzd() {
        return this.zzf;
    }

    public final boolean zzh() {
        return this.zzg != null;
    }

    @Nullable
    public static zzaih zzb(zzaig zzaigVar, long j) {
        long jZza = zzaigVar.zza();
        if (jZza == -9223372036854775807L) {
            return null;
        }
        zzael zzaelVar = zzaigVar.zza;
        return new zzaih(j, zzaelVar.zzc, jZza, zzaelVar.zzf, zzaigVar.zzc, zzaigVar.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzaie
    public final long zze(long j) {
        long j2;
        double d;
        if (zzh()) {
            long j3 = j - this.zza;
            if (j3 > this.zzb) {
                long[] jArr = this.zzg;
                zzdd.zzb(jArr);
                double d2 = (j3 * 256.0d) / this.zze;
                int iZzd = zzex.zzd(jArr, (long) d2, true, true);
                long jZzf = zzf(iZzd);
                long j4 = jArr[iZzd];
                int i = iZzd + 1;
                long jZzf2 = zzf(i);
                if (iZzd == 99) {
                    j2 = 256;
                } else {
                    j2 = jArr[i];
                }
                if (j4 == j2) {
                    d = 0.0d;
                } else {
                    d = (d2 - j4) / (j2 - j4);
                }
                return jZzf + Math.round(d * (jZzf2 - jZzf));
            }
            return 0L;
        }
        return 0L;
    }

    public final zzaeq zzg(long j) {
        double d;
        if (!zzh()) {
            zzaet zzaetVar = new zzaet(0L, this.zza + ((long) this.zzb));
            return new zzaeq(zzaetVar, zzaetVar);
        }
        long j2 = this.zzc;
        String str = zzex.zza;
        long jMax = Math.max(0L, Math.min(j, j2));
        double d2 = (jMax * 100.0d) / j2;
        double d3 = 0.0d;
        if (d2 > 0.0d) {
            if (d2 >= 100.0d) {
                d3 = 256.0d;
            } else {
                int i = (int) d2;
                long[] jArr = this.zzg;
                zzdd.zzb(jArr);
                double d4 = jArr[i];
                if (i == 99) {
                    d = 256.0d;
                } else {
                    d = jArr[i + 1];
                }
                d3 = d4 + ((d2 - ((double) i)) * (d - d4));
            }
        }
        long j3 = this.zze;
        zzaet zzaetVar2 = new zzaet(jMax, this.zza + Math.max(this.zzb, Math.min(Math.round((d3 / 256.0d) * j3), j3 - 1)));
        return new zzaeq(zzaetVar2, zzaetVar2);
    }
}
