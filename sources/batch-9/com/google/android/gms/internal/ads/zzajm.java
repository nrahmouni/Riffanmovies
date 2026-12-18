package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzajm {
    private static final int[] zza = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    @Nullable
    public static zzaew zza(zzadu zzaduVar) throws IOException {
        return zzc(zzaduVar, true, false);
    }

    @Nullable
    public static zzaew zzb(zzadu zzaduVar, boolean z) throws IOException {
        return zzc(zzaduVar, false, z);
    }

    @Nullable
    private static zzaew zzc(zzadu zzaduVar, boolean z, boolean z2) throws IOException {
        zzen zzenVar;
        int i;
        boolean z3;
        int[] iArr;
        long jZzd = zzaduVar.zzd();
        long j = -1;
        long j2 = 4096;
        if (jZzd != -1 && jZzd <= 4096) {
            j2 = jZzd;
        }
        zzen zzenVar2 = new zzen(64);
        int i2 = (int) j2;
        int i3 = 0;
        int i4 = 0;
        boolean z4 = false;
        while (i4 < i2) {
            zzenVar2.zzI(8);
            if (!zzaduVar.zzm(zzenVar2.zzN(), i3, 8, true)) {
                break;
            }
            long jZzu = zzenVar2.zzu();
            int iZzg = zzenVar2.zzg();
            int i5 = 16;
            if (jZzu == 1) {
                zzaduVar.zzh(zzenVar2.zzN(), 8, 8);
                zzenVar2.zzK(16);
                jZzu = zzenVar2.zzt();
            } else {
                if (jZzu == 0) {
                    long jZzd2 = zzaduVar.zzd();
                    if (jZzd2 != j) {
                        jZzu = (jZzd2 - zzaduVar.zze()) + 8;
                    }
                }
                i5 = 8;
            }
            long j3 = jZzu;
            long j4 = i5;
            if (j3 >= j4) {
                i4 += i5;
                if (iZzg != 1836019574) {
                    if (iZzg == 1836019558) {
                        i3 = 1;
                        break;
                    }
                    if (iZzg == 1836475768) {
                        i3 = 1;
                        break;
                    }
                    z4 |= !(iZzg != 1835295092);
                    zzen zzenVar3 = zzenVar2;
                    if ((((long) i4) + j3) - j4 >= i2) {
                        i3 = 0;
                        break;
                    }
                    int i6 = (int) (j3 - j4);
                    i4 += i6;
                    if (iZzg != 1718909296) {
                        zzenVar = zzenVar3;
                        i = 0;
                        if (i6 != 0) {
                            zzaduVar.zzg(i6);
                        }
                    } else {
                        if (i6 < 8) {
                            return new zzaii(1718909296, i6, 8);
                        }
                        zzenVar = zzenVar3;
                        zzenVar.zzI(i6);
                        i = 0;
                        zzaduVar.zzh(zzenVar.zzN(), 0, i6);
                        int iZzg2 = zzenVar.zzg();
                        boolean zZzd = zzd(iZzg2, z2) | z4;
                        zzenVar.zzM(4);
                        int iZza = zzenVar.zza() / 4;
                        if (!zZzd && iZza > 0) {
                            int[] iArr2 = new int[iZza];
                            int i7 = 0;
                            while (true) {
                                if (i7 >= iZza) {
                                    z3 = zZzd;
                                    iArr = iArr2;
                                    break;
                                }
                                int iZzg3 = zzenVar.zzg();
                                iArr2[i7] = iZzg3;
                                if (zzd(iZzg3, z2)) {
                                    iArr = iArr2;
                                    z3 = true;
                                    break;
                                }
                                i7++;
                            }
                        } else {
                            z3 = zZzd;
                            iArr = null;
                        }
                        if (!z3) {
                            return new zzajr(iZzg2, iArr);
                        }
                        z4 = z3;
                    }
                    i3 = i;
                    zzenVar2 = zzenVar;
                    j = -1;
                } else {
                    i2 += (int) j3;
                    if (jZzd != -1 && i2 > jZzd) {
                        i2 = (int) jZzd;
                    }
                    j = -1;
                    i3 = 0;
                }
            } else {
                return new zzaii(iZzg, j3, i5);
            }
        }
        if (!z4) {
            return zzaji.zza;
        }
        if ((z ? 1 : 0) != i3) {
            return i3 != 0 ? zzajc.zza : zzajc.zzb;
        }
        return null;
    }

    private static boolean zzd(int i, boolean z) {
        if ((i >>> 8) == 3368816) {
            return true;
        }
        if (i == 1751476579) {
            if (z) {
                return true;
            }
            i = 1751476579;
        }
        int[] iArr = zza;
        for (int i2 = 0; i2 < 29; i2++) {
            if (iArr[i2] == i) {
                return true;
            }
        }
        return false;
    }
}
