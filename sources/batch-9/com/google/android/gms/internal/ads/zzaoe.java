package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzaoe {
    private boolean zzc;
    private boolean zzd;
    private boolean zze;
    private final zzeu zza = new zzeu(0L);
    private long zzf = -9223372036854775807L;
    private long zzg = -9223372036854775807L;
    private long zzh = -9223372036854775807L;
    private final zzen zzb = new zzen();

    public final int zza(zzadu zzaduVar, zzaep zzaepVar, int i) throws IOException {
        if (i <= 0) {
            zze(zzaduVar);
            return 0;
        }
        long j = -9223372036854775807L;
        if (!this.zze) {
            long jZzd = zzaduVar.zzd();
            int iMin = (int) Math.min(112800L, jZzd);
            long j2 = jZzd - ((long) iMin);
            if (zzaduVar.zzf() == j2) {
                zzen zzenVar = this.zzb;
                zzenVar.zzI(iMin);
                zzaduVar.zzj();
                zzaduVar.zzh(zzenVar.zzN(), 0, iMin);
                int iZzc = zzenVar.zzc();
                int iZzd = zzenVar.zzd();
                for (int i2 = iZzd - 188; i2 >= iZzc; i2--) {
                    byte[] bArrZzN = zzenVar.zzN();
                    int i3 = 0;
                    for (int i4 = -4; i4 <= 4; i4++) {
                        int i5 = (i4 * 188) + i2;
                        if (i5 >= iZzc && i5 < iZzd && bArrZzN[i5] == 71) {
                            i3++;
                            if (i3 == 5) {
                                long jZzb = zzaon.zzb(zzenVar, i2, i);
                                if (jZzb == -9223372036854775807L) {
                                    break;
                                }
                                j = jZzb;
                                break;
                            }
                        } else {
                            i3 = 0;
                        }
                    }
                }
                this.zzg = j;
                this.zze = true;
                return 0;
            }
            zzaepVar.zza = j2;
        } else {
            if (this.zzg == -9223372036854775807L) {
                zze(zzaduVar);
                return 0;
            }
            if (this.zzd) {
                long j3 = this.zzf;
                if (j3 == -9223372036854775807L) {
                    zze(zzaduVar);
                    return 0;
                }
                zzeu zzeuVar = this.zza;
                this.zzh = zzeuVar.zzc(this.zzg) - zzeuVar.zzb(j3);
                zze(zzaduVar);
                return 0;
            }
            int iMin2 = (int) Math.min(112800L, zzaduVar.zzd());
            if (zzaduVar.zzf() == 0) {
                zzen zzenVar2 = this.zzb;
                zzenVar2.zzI(iMin2);
                zzaduVar.zzj();
                zzaduVar.zzh(zzenVar2.zzN(), 0, iMin2);
                int iZzd2 = zzenVar2.zzd();
                for (int iZzc2 = zzenVar2.zzc(); iZzc2 < iZzd2; iZzc2++) {
                    if (zzenVar2.zzN()[iZzc2] == 71) {
                        long jZzb2 = zzaon.zzb(zzenVar2, iZzc2, i);
                        if (jZzb2 != -9223372036854775807L) {
                            j = jZzb2;
                            break;
                        }
                    }
                }
                this.zzf = j;
                this.zzd = true;
                return 0;
            }
            zzaepVar.zza = 0L;
        }
        return 1;
    }

    public final long zzb() {
        return this.zzh;
    }

    public final zzeu zzc() {
        return this.zza;
    }

    public final boolean zzd() {
        return this.zzc;
    }

    private final int zze(zzadu zzaduVar) {
        byte[] bArr = zzex.zzb;
        int length = bArr.length;
        this.zzb.zzJ(bArr, 0);
        this.zzc = true;
        zzaduVar.zzj();
        return 0;
    }

    public zzaoe(int i) {
    }
}
