package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzaig {
    public final zzael zza;
    public final long zzb;
    public final long zzc;
    public final int zzd;
    public final int zze;

    @Nullable
    public final long[] zzf;

    private zzaig(zzael zzaelVar, long j, long j2, @Nullable long[] jArr, int i, int i2) {
        this.zza = new zzael(zzaelVar);
        this.zzb = j;
        this.zzc = j2;
        this.zzf = jArr;
        this.zzd = i;
        this.zze = i2;
    }

    public final long zza() {
        long j = this.zzb;
        if (j == -1 || j == 0) {
            return -9223372036854775807L;
        }
        zzael zzaelVar = this.zza;
        return zzex.zzt((j * ((long) zzaelVar.zzg)) - 1, zzaelVar.zzd);
    }

    public static zzaig zzb(zzael zzaelVar, zzen zzenVar) {
        int iZzp;
        long jZzu;
        long[] jArr;
        int i;
        int i2;
        int iZzg = zzenVar.zzg();
        if ((iZzg & 1) != 0) {
            iZzp = zzenVar.zzp();
        } else {
            iZzp = -1;
        }
        if ((iZzg & 2) != 0) {
            jZzu = zzenVar.zzu();
        } else {
            jZzu = -1;
        }
        long j = jZzu;
        if ((iZzg & 4) == 4) {
            long[] jArr2 = new long[100];
            for (int i3 = 0; i3 < 100; i3++) {
                jArr2[i3] = zzenVar.zzm();
            }
            jArr = jArr2;
        } else {
            jArr = null;
        }
        if ((iZzg & 8) != 0) {
            zzenVar.zzM(4);
        }
        if (zzenVar.zza() >= 24) {
            zzenVar.zzM(21);
            int iZzo = zzenVar.zzo();
            i2 = iZzo & 4095;
            i = iZzo >> 12;
        } else {
            i = -1;
            i2 = -1;
        }
        return new zzaig(zzaelVar, iZzp, j, jArr, i, i2);
    }
}
