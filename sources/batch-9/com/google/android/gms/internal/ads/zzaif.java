package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzaif implements zzaie {
    private final long[] zza;
    private final long[] zzb;
    private final long zzc;
    private final long zzd;
    private final int zze;

    private zzaif(long[] jArr, long[] jArr2, long j, long j2, long j3, int i) {
        this.zza = jArr;
        this.zzb = jArr2;
        this.zzc = j;
        this.zzd = j3;
        this.zze = i;
    }

    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzaie
    public final int zzc() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzaie
    public final long zzd() {
        return this.zzd;
    }

    public final boolean zzh() {
        return true;
    }

    @Nullable
    public static zzaif zzb(long j, long j2, zzael zzaelVar, zzen zzenVar) {
        long jMax;
        int iZzm;
        zzenVar.zzM(6);
        int iZzg = zzenVar.zzg();
        long j3 = zzaelVar.zzc;
        long j4 = iZzg;
        int iZzg2 = zzenVar.zzg();
        if (iZzg2 <= 0) {
            return null;
        }
        long jZzt = zzex.zzt((((long) iZzg2) * ((long) zzaelVar.zzg)) - 1, zzaelVar.zzd);
        int iZzq = zzenVar.zzq();
        int iZzq2 = zzenVar.zzq();
        int iZzq3 = zzenVar.zzq();
        zzenVar.zzM(2);
        long[] jArr = new long[iZzq];
        long[] jArr2 = new long[iZzq];
        long j5 = j2 + ((long) zzaelVar.zzc);
        int i = 0;
        while (i < iZzq) {
            long j6 = j4;
            jArr[i] = (((long) i) * jZzt) / ((long) iZzq);
            jArr2[i] = j5;
            if (iZzq3 == 1) {
                iZzm = zzenVar.zzm();
            } else if (iZzq3 == 2) {
                iZzm = zzenVar.zzq();
            } else if (iZzq3 == 3) {
                iZzm = zzenVar.zzo();
            } else {
                if (iZzq3 != 4) {
                    return null;
                }
                iZzm = zzenVar.zzp();
            }
            j5 += ((long) iZzm) * ((long) iZzq2);
            i++;
            j4 = j6;
        }
        long j7 = j2 + j3;
        long j8 = j7 + j4;
        if (j != -1 && j != j8) {
            zzea.zzf("VbriSeeker", "VBRI data size mismatch: " + j + ", " + j8);
        }
        if (j8 != j5) {
            zzea.zzf("VbriSeeker", "VBRI bytes and ToC mismatch (using max): " + j8 + ", " + j5 + "\nSeeking will be inaccurate.");
            jMax = Math.max(j8, j5);
        } else {
            jMax = j8;
        }
        return new zzaif(jArr, jArr2, jZzt, j7, jMax, zzaelVar.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzaie
    public final long zze(long j) {
        return this.zza[zzex.zzd(this.zzb, j, true, true)];
    }

    public final zzaeq zzg(long j) {
        long[] jArr = this.zza;
        int iZzd = zzex.zzd(jArr, j, true, true);
        long j2 = jArr[iZzd];
        long[] jArr2 = this.zzb;
        zzaet zzaetVar = new zzaet(j2, jArr2[iZzd]);
        if (zzaetVar.zzb >= j || iZzd == jArr.length - 1) {
            return new zzaeq(zzaetVar, zzaetVar);
        }
        int i = iZzd + 1;
        return new zzaeq(zzaetVar, new zzaet(jArr[i], jArr2[i]));
    }
}
