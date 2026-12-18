package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzrq implements zzra {
    public zzrq(zzrp zzrpVar) {
    }

    public static int zza(int i, int i2, int i3) {
        return zzgbi.zzb(((((long) i) * ((long) i2)) * ((long) i3)) / 1000000);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x0034 */
    /* JADX WARN: Code duplicated, block: B:20:0x003c */
    private static int zzc(int i) {
        int i2;
        if (i == 20) {
            i2 = 63750;
        } else if (i != 30) {
            switch (i) {
                case 5:
                    i2 = 80000;
                    break;
                case 6:
                    i2 = 768000;
                    break;
                case 7:
                    i2 = 192000;
                    break;
                case 8:
                    i2 = 2250000;
                    break;
                case 9:
                    i2 = 40000;
                    break;
                case com.google.protobuf.a.DEFAULT_CAPACITY /* 10 */:
                    i2 = 100000;
                    break;
                case 11:
                    i2 = 16000;
                    break;
                case 12:
                    i2 = 7000;
                    break;
                default:
                    switch (i) {
                        case 14:
                            i2 = 3062500;
                            break;
                        case 15:
                            i2 = 8000;
                            break;
                        case 16:
                            i2 = 256000;
                            break;
                        case 17:
                            i2 = 336000;
                            break;
                        case 18:
                            i2 = 768000;
                            break;
                        default:
                            i2 = -2147483647;
                            break;
                    }
                    break;
            }
        } else {
            i2 = 2250000;
        }
        zzdd.zzf(i2 != -2147483647);
        return i2;
    }

    public static final int zzb(int i, int i2, int i3, int i4, int i5, int i6) {
        int iZzc;
        int i7 = 250000;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i2 == 5) {
                    i7 = 500000;
                } else if (i2 == 8) {
                    i7 = 1000000;
                    i2 = 8;
                }
                if (i6 != -1) {
                    iZzc = zzgbb.zzb(i6, 8, RoundingMode.CEILING);
                } else {
                    iZzc = zzc(i2);
                }
                return zzgbi.zzb((((long) i7) * ((long) iZzc)) / 1000000);
            }
            return zzgbi.zzb((((long) zzc(i2)) * 50000000) / 1000000);
        }
        int iZza = zza(250000, i5, i4);
        int iZza2 = zza(750000, i5, i4);
        String str = zzex.zza;
        return Math.max(iZza, Math.min(i * 4, iZza2));
    }
}
