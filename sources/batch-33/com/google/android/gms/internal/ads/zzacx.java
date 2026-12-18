package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzacx {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    public static void zzc(int i, zzen zzenVar) {
        zzenVar.zzI(7);
        byte[] bArrZzN = zzenVar.zzN();
        bArrZzN[0] = -84;
        bArrZzN[1] = 64;
        bArrZzN[2] = -1;
        bArrZzN[3] = -1;
        bArrZzN[4] = (byte) ((i >> 16) & 255);
        bArrZzN[5] = (byte) ((i >> 8) & 255);
        bArrZzN[6] = (byte) (i & 255);
    }

    private static void zzd(zzem zzemVar, zzacu zzacuVar) throws zzaz {
        int iZzd = zzemVar.zzd(5);
        zzemVar.zzn(2);
        if (zzemVar.zzp()) {
            zzemVar.zzn(5);
        }
        if (iZzd >= 7 && iZzd <= 10) {
            zzemVar.zzm();
        }
        if (zzemVar.zzp()) {
            int iZzd2 = zzemVar.zzd(3);
            if (zzacuVar.zzb == -1 && iZzd >= 0 && iZzd <= 15 && (iZzd2 == 0 || iZzd2 == 1)) {
                zzacuVar.zzb = iZzd;
            }
            if (zzemVar.zzp()) {
                zzf(zzemVar);
            }
        }
    }

    private static void zze(zzem zzemVar, zzacu zzacuVar) throws zzaz {
        zzemVar.zzn(2);
        boolean zZzp = zzemVar.zzp();
        int iZzd = zzemVar.zzd(8);
        for (int i = 0; i < iZzd; i++) {
            zzemVar.zzn(2);
            if (zzemVar.zzp()) {
                zzemVar.zzn(5);
            }
            if (zZzp) {
                zzemVar.zzn(24);
            } else {
                if (zzemVar.zzp()) {
                    if (!zzemVar.zzp()) {
                        zzemVar.zzn(4);
                    }
                    zzacuVar.zzc = zzemVar.zzd(6) + 1;
                }
                zzemVar.zzn(4);
            }
        }
        if (zzemVar.zzp()) {
            zzemVar.zzn(3);
            if (zzemVar.zzp()) {
                zzf(zzemVar);
            }
        }
    }

    private static void zzf(zzem zzemVar) throws zzaz {
        int iZzd = zzemVar.zzd(6);
        if (iZzd < 2 || iZzd > 42) {
            throw zzaz.zzc(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(iZzd)));
        }
        zzemVar.zzn(iZzd * 8);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:140:0x01f3 */
    /* JADX WARN: Code duplicated, block: B:155:0x0238 */
    /* JADX WARN: Code duplicated, block: B:44:0x00c8 */
    public static zzz zza(zzen zzenVar, String str, @Nullable String str2, @Nullable zzs zzsVar) throws zzaz {
        int i;
        int i2;
        int i3;
        int i4;
        boolean zZzp;
        int iZzd;
        int iZzd2;
        int iZza;
        int iZzd3;
        boolean z;
        int i5;
        int i6;
        int i7;
        int iZzd4;
        int i8;
        zzem zzemVar = new zzem();
        zzemVar.zzj(zzenVar);
        int iZza2 = zzemVar.zza();
        int iZzd5 = zzemVar.zzd(3);
        if (iZzd5 > 1) {
            throw zzaz.zzc("Unsupported AC-4 DSI version: " + iZzd5);
        }
        int iZzd6 = zzemVar.zzd(7);
        int i9 = true != zzemVar.zzp() ? 44100 : 48000;
        zzemVar.zzn(4);
        int iZzd7 = zzemVar.zzd(9);
        if (iZzd6 > 1) {
            if (iZzd5 == 0) {
                throw zzaz.zzc("Invalid AC-4 DSI version: 0");
            }
            if (zzemVar.zzp()) {
                zzemVar.zzn(16);
                if (zzemVar.zzp()) {
                    zzemVar.zzn(128);
                }
            }
        }
        if (iZzd5 == 1) {
            if (!zzg(zzemVar)) {
                throw zzaz.zzc("Invalid AC-4 DSI bitrate.");
            }
            zzemVar.zzf();
        }
        zzacu zzacuVar = new zzacu(null);
        int i10 = 0;
        while (true) {
            int i11 = 5;
            if (i10 < iZzd7) {
                if (iZzd5 == 0) {
                    zZzp = zzemVar.zzp();
                    iZzd = zzemVar.zzd(5);
                    iZzd2 = zzemVar.zzd(5);
                    iZza = 0;
                    iZzd3 = 0;
                    z = false;
                } else {
                    int iZzd8 = zzemVar.zzd(8);
                    iZzd3 = zzemVar.zzd(8);
                    if (iZzd3 == 255) {
                        iZzd3 = zzemVar.zzd(16) + 255;
                    }
                    if (iZzd8 > 2) {
                        zzemVar.zzn(iZzd3 * 8);
                        i10++;
                    } else {
                        iZza = (iZza2 - zzemVar.zza()) / 8;
                        int iZzd9 = zzemVar.zzd(5);
                        z = iZzd9 == 31;
                        iZzd2 = iZzd8;
                        iZzd = iZzd9;
                        zZzp = false;
                    }
                }
                zzacuVar.zzf = iZzd2;
                if (zZzp || z || iZzd != 6) {
                    zzacuVar.zzg = zzemVar.zzd(3);
                    if (zzemVar.zzp()) {
                        zzemVar.zzn(5);
                    }
                    zzemVar.zzn(2);
                    if (iZzd5 == 1) {
                        if (iZzd2 == 1) {
                            zzemVar.zzn(2);
                        } else if (iZzd2 == 2) {
                            iZzd2 = 2;
                            zzemVar.zzn(2);
                        }
                    }
                    zzemVar.zzn(5);
                    zzemVar.zzn(10);
                    if (iZzd5 == 1) {
                        if (iZzd2 > 0) {
                            zzacuVar.zza = zzemVar.zzp();
                        }
                        if (zzacuVar.zza) {
                            if (iZzd2 != 1) {
                                if (iZzd2 == 2) {
                                    i7 = 2;
                                } else {
                                    i5 = 2;
                                    i7 = iZzd2;
                                }
                                zzemVar.zzn(24);
                                i6 = 1;
                            } else {
                                i7 = 1;
                            }
                            int iZzd10 = zzemVar.zzd(5);
                            if (iZzd10 >= 0 && iZzd10 <= 15) {
                                zzacuVar.zzb = iZzd10;
                            }
                            if (iZzd10 < 11 || iZzd10 > 14) {
                                i5 = 2;
                            } else {
                                zzacuVar.zzd = zzemVar.zzp();
                                i5 = 2;
                                zzacuVar.zze = zzemVar.zzd(2);
                            }
                            zzemVar.zzn(24);
                            i6 = 1;
                        } else {
                            i5 = 2;
                            i6 = 1;
                            i7 = iZzd2;
                        }
                        if (iZzd2 == i6 || iZzd2 == i5) {
                            if (zzemVar.zzp() && zzemVar.zzp()) {
                                zzemVar.zzn(i5);
                            }
                            if (zzemVar.zzp()) {
                                zzemVar.zzm();
                                int i12 = 8;
                                int iZzd11 = zzemVar.zzd(8);
                                int i13 = 0;
                                while (i13 < iZzd11) {
                                    zzemVar.zzn(i12);
                                    i13++;
                                    i12 = 8;
                                }
                            }
                        }
                        iZzd2 = i7;
                    }
                    if (!zZzp && !z) {
                        zzemVar.zzm();
                        if (iZzd == 0 || iZzd == 1 || iZzd == 2) {
                            if (iZzd2 == 0) {
                                for (int i14 = 0; i14 < 2; i14++) {
                                    zzd(zzemVar, zzacuVar);
                                }
                                iZzd2 = 0;
                            } else {
                                int i15 = 0;
                                for (int i16 = 2; i15 < i16; i16 = 2) {
                                    zze(zzemVar, zzacuVar);
                                    i15++;
                                }
                            }
                        } else if (iZzd == 3 || iZzd == 4) {
                            if (iZzd2 == 0) {
                                for (int i17 = 0; i17 < 3; i17++) {
                                    zzd(zzemVar, zzacuVar);
                                }
                                iZzd2 = 0;
                            } else {
                                int i18 = 0;
                                for (int i19 = 3; i18 < i19; i19 = 3) {
                                    zze(zzemVar, zzacuVar);
                                    i18++;
                                }
                            }
                        } else if (iZzd != 5) {
                            int iZzd12 = zzemVar.zzd(7);
                            for (int i20 = 0; i20 < iZzd12; i20++) {
                                zzemVar.zzn(8);
                            }
                        } else if (iZzd2 == 0) {
                            zzd(zzemVar, zzacuVar);
                            iZzd2 = 0;
                        } else {
                            int iZzd13 = zzemVar.zzd(3);
                            for (int i21 = 0; i21 < iZzd13 + 2; i21++) {
                                zze(zzemVar, zzacuVar);
                            }
                        }
                    } else if (iZzd2 == 0) {
                        zzd(zzemVar, zzacuVar);
                        iZzd2 = 0;
                    } else {
                        zze(zzemVar, zzacuVar);
                    }
                    zzemVar.zzm();
                    if (zzemVar.zzp()) {
                        i3 = 7;
                        iZzd4 = zzemVar.zzd(7);
                        for (i8 = 0; i8 < iZzd4; i8++) {
                            zzemVar.zzn(15);
                        }
                    } else {
                        i3 = 7;
                    }
                } else {
                    i3 = 7;
                    iZzd4 = zzemVar.zzd(7);
                    while (i8 < iZzd4) {
                        zzemVar.zzn(15);
                    }
                }
                if (iZzd2 <= 0) {
                    i11 = 5;
                } else {
                    if (zzemVar.zzp() && !zzg(zzemVar)) {
                        throw zzaz.zzc("Can't parse bitrate DSI.");
                    }
                    if (zzemVar.zzp()) {
                        zzemVar.zzf();
                        zzemVar.zzo(zzemVar.zzd(16));
                        i11 = 5;
                        int iZzd14 = zzemVar.zzd(5);
                        for (int i22 = 0; i22 < iZzd14; i22++) {
                            zzemVar.zzn(3);
                            zzemVar.zzn(8);
                        }
                    } else {
                        i11 = 5;
                    }
                }
                i = 8;
                zzemVar.zzf();
                if (iZzd5 == 1) {
                    int iZza3 = ((iZza2 - zzemVar.zza()) / 8) - iZza;
                    if (iZzd3 < iZza3) {
                        throw zzaz.zzc("pres_bytes is smaller than presentation bytes read.");
                    }
                    zzemVar.zzo(iZzd3 - iZza3);
                }
                if (zzacuVar.zza) {
                    i2 = -1;
                    if (zzacuVar.zzb == -1) {
                        throw zzaz.zzc("Can't determine channel mode of presentation " + i10);
                    }
                } else {
                    i2 = -1;
                }
            } else {
                i = 8;
                i2 = -1;
                i3 = 7;
            }
            if (zzacuVar.zza) {
                int i23 = zzacuVar.zzb;
                boolean z2 = zzacuVar.zzd;
                int i24 = zzacuVar.zze;
                switch (i23) {
                    case zzg:
                        i4 = 11;
                        i3 = 1;
                        break;
                    case 1:
                        i4 = 11;
                        i3 = 2;
                        break;
                    case 2:
                        i4 = 11;
                        i3 = 3;
                        break;
                    case 3:
                        i3 = i11;
                        i4 = 11;
                        break;
                    case 4:
                        i4 = 11;
                        i3 = 6;
                        break;
                    case 5:
                    case zzbch$zzaf$zza.zzg /* 7 */:
                    case zzbch$zzaf$zza.zzi /* 9 */:
                        i4 = 11;
                        break;
                    case zzbch$zzaf$zza.zzf /* 6 */:
                    case zzbch$zzaf$zza.zzh /* 8 */:
                    case zzbch$zzaf$zza.zzj /* 10 */:
                        i3 = i;
                        i4 = 11;
                        break;
                    case zzbch$zzaf$zza.zzk /* 11 */:
                        i4 = 11;
                        i3 = 11;
                        break;
                    case zzbch$zzaf$zza.zzl /* 12 */:
                        i3 = 12;
                        i4 = 11;
                        break;
                    case zzbch$zzaf$zza.zzm /* 13 */:
                        i3 = 13;
                        i4 = 11;
                        break;
                    case 14:
                        i4 = 11;
                        i3 = 14;
                        break;
                    case 15:
                        i4 = 11;
                        i3 = 24;
                        break;
                    default:
                        i3 = i2;
                        i4 = 11;
                        break;
                }
                if (i23 == i4 || i23 == 12 || i23 == 13 || i23 == 14) {
                    if (!z2) {
                        i3 -= 2;
                    }
                    if (i24 == 0) {
                        i3 -= 4;
                    } else if (i24 == 1) {
                        i3 -= 2;
                    }
                }
            } else {
                i3 = zzacuVar.zzc + 1;
                if (zzacuVar.zzg == 4 && i3 == 17) {
                    i3 = 21;
                }
            }
            if (i3 <= 0) {
                throw zzaz.zzc("Can't determine channel count of presentation.");
            }
            Object[] objArr = {Integer.valueOf(iZzd6), Integer.valueOf(zzacuVar.zzf), Integer.valueOf(zzacuVar.zzg)};
            String str3 = zzex.zza;
            String str4 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", objArr);
            zzx zzxVar = new zzx();
            zzxVar.zzS(str);
            zzxVar.zzah("audio/ac4");
            zzxVar.zzD(i3);
            zzxVar.zzai(i9);
            zzxVar.zzL(zzsVar);
            zzxVar.zzW(str2);
            zzxVar.zzE(str4);
            return zzxVar.zzan();
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0097 */
    /* JADX WARN: Code duplicated, block: B:49:0x009b */
    public static zzacv zzb(zzem zzemVar) {
        int i;
        int i2;
        int iZzd;
        int iZzd2 = zzemVar.zzd(16);
        int iZzd3 = zzemVar.zzd(16);
        if (iZzd3 == 65535) {
            iZzd3 = zzemVar.zzd(24);
            i = 7;
        } else {
            i = 4;
        }
        int i3 = iZzd3 + i;
        if (iZzd2 == 44097) {
            i3 += 2;
        }
        int i4 = i3;
        int iZzd4 = zzemVar.zzd(2);
        int i5 = 0;
        if (iZzd4 == 3) {
            int i6 = 0;
            while (true) {
                iZzd = i6 + zzemVar.zzd(2);
                if (!zzemVar.zzp()) {
                    break;
                }
                i6 = (iZzd + 1) << 2;
            }
            iZzd4 = iZzd + 3;
        }
        int iZzd5 = zzemVar.zzd(10);
        if (zzemVar.zzp() && zzemVar.zzd(3) > 0) {
            zzemVar.zzn(2);
        }
        int i7 = true != zzemVar.zzp() ? 44100 : 48000;
        int iZzd6 = zzemVar.zzd(4);
        if (i7 == 44100 && iZzd6 == 13) {
            i2 = zzb[13];
        } else {
            if (i7 == 48000 && iZzd6 < 14) {
                i5 = zzb[iZzd6];
                int i8 = iZzd5 % 5;
                if (i8 == 1) {
                    if (iZzd6 != 3 || iZzd6 == 8) {
                        i5++;
                    }
                } else if (i8 != 2) {
                    if (i8 != 3) {
                        if (i8 == 4 && (iZzd6 == 3 || iZzd6 == 8 || iZzd6 == 11)) {
                            i5++;
                        }
                    } else if (iZzd6 != 3) {
                        i5++;
                    } else {
                        i5++;
                    }
                } else if (iZzd6 == 8 || iZzd6 == 11) {
                    i5++;
                }
            }
            i2 = i5;
        }
        return new zzacv(iZzd4, 2, i7, i4, i2, null);
    }

    private static boolean zzg(zzem zzemVar) {
        if (zzemVar.zza() < 66) {
            return false;
        }
        zzemVar.zzn(66);
        return true;
    }
}
