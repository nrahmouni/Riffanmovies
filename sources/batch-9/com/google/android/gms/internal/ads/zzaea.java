package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzaea {
    /* JADX WARN: Code duplicated, block: B:50:0x009b */
    /* JADX WARN: Code duplicated, block: B:52:0x00ae */
    public static boolean zzc(zzen zzenVar, zzaee zzaeeVar, int i, zzadz zzadzVar) {
        int iZza;
        int iZzc = zzenVar.zzc();
        long jZzu = zzenVar.zzu();
        long j = jZzu >>> 16;
        if (j != i) {
            return false;
        }
        boolean z = (j & 1) == 1;
        long j2 = jZzu >> 12;
        long j3 = jZzu >> 8;
        long j4 = jZzu >> 4;
        long j5 = jZzu >> 1;
        long j6 = jZzu & 1;
        int i2 = (int) (j4 & 15);
        if (i2 > 7 ? !(i2 > 10 || zzaeeVar.zzg != 2) : i2 == zzaeeVar.zzg - 1) {
            int i3 = (int) (j5 & 7);
            if ((i3 == 0 || i3 == zzaeeVar.zzi) && j6 != 1 && zzd(zzenVar, zzaeeVar, z, zzadzVar) && (iZza = zza(zzenVar, (int) (j2 & 15))) != -1 && iZza <= zzaeeVar.zzb) {
                int i4 = zzaeeVar.zze;
                int i5 = (int) (j3 & 15);
                if (i5 != 0) {
                    if (i5 <= 11) {
                        if (i5 == zzaeeVar.zzf) {
                            if (zzenVar.zzm() == zzex.zzg(zzenVar.zzN(), iZzc, zzenVar.zzc() - 1, 0)) {
                                return true;
                            }
                        }
                    } else if (i5 == 12) {
                        if (zzenVar.zzm() * 1000 == i4) {
                            if (zzenVar.zzm() == zzex.zzg(zzenVar.zzN(), iZzc, zzenVar.zzc() - 1, 0)) {
                                return true;
                            }
                        }
                    } else if (i5 <= 14) {
                        int iZzq = zzenVar.zzq();
                        if (i5 == 14) {
                            iZzq *= 10;
                        }
                        if (iZzq == i4) {
                            if (zzenVar.zzm() == zzex.zzg(zzenVar.zzN(), iZzc, zzenVar.zzc() - 1, 0)) {
                                return true;
                            }
                        }
                    }
                } else if (zzenVar.zzm() == zzex.zzg(zzenVar.zzN(), iZzc, zzenVar.zzc() - 1, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int zza(zzen zzenVar, int i) {
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return zzenVar.zzm() + 1;
            case 7:
                return zzenVar.zzq() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i - 8);
            default:
                return -1;
        }
    }

    public static long zzb(zzadu zzaduVar, zzaee zzaeeVar) throws IOException {
        boolean z;
        int i;
        zzaduVar.zzj();
        zzaduVar.zzg(1);
        byte[] bArr = new byte[1];
        zzaduVar.zzh(bArr, 0, 1);
        int i2 = bArr[0] & 1;
        if (1 != i2) {
            z = false;
        } else {
            z = true;
        }
        zzaduVar.zzg(2);
        if (1 != i2) {
            i = 6;
        } else {
            i = 7;
        }
        zzen zzenVar = new zzen(i);
        zzenVar.zzK(zzadx.zza(zzaduVar, zzenVar.zzN(), 0, i));
        zzaduVar.zzj();
        zzadz zzadzVar = new zzadz();
        if (zzd(zzenVar, zzaeeVar, z, zzadzVar)) {
            return zzadzVar.zza;
        }
        throw zzaz.zza(null, null);
    }

    private static boolean zzd(zzen zzenVar, zzaee zzaeeVar, boolean z, zzadz zzadzVar) {
        try {
            long jZzx = zzenVar.zzx();
            if (!z) {
                jZzx *= (long) zzaeeVar.zzb;
            }
            zzadzVar.zza = jZzx;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
