package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdRequest;
import com.inmobi.commons.core.configs.AdConfig;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zzads {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    private static final int[] zzc = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    private static final int[] zzd = {64, 112, 128, 192, 224, 256, 384, 448, AdRequest.MAX_CONTENT_URL_LENGTH, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    private static final int[] zze = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};
    private static final int[] zzf = {5, 8, 10, 12};
    private static final int[] zzg = {6, 9, 12, 15};
    private static final int[] zzh = {2, 4, 6, 8};
    private static final int[] zzi = {9, 11, 13, 16};
    private static final int[] zzj = {5, 8, 10, 12};

    private static int zzf(zzem zzemVar, int[] iArr, boolean z) {
        int i = 0;
        for (int i2 = 0; i2 < 3 && zzemVar.zzp(); i2++) {
            i++;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            i3 += 1 << iArr[i4];
        }
        return i3 + zzemVar.zzd(iArr[i]);
    }

    private static zzem zzg(byte[] bArr) {
        byte b = bArr[0];
        if (b == 127 || b == 100 || b == 64 || b == 113) {
            return new zzem(bArr, bArr.length);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        byte b2 = bArrCopyOf[0];
        if (b2 == -2 || b2 == -1 || b2 == 37 || b2 == -14 || b2 == -24) {
            for (int i = 0; i < bArrCopyOf.length - 1; i += 2) {
                byte b3 = bArrCopyOf[i];
                int i2 = i + 1;
                bArrCopyOf[i] = bArrCopyOf[i2];
                bArrCopyOf[i2] = b3;
            }
        }
        int length = bArrCopyOf.length;
        zzem zzemVar = new zzem(bArrCopyOf, length);
        if (bArrCopyOf[0] == 31) {
            zzem zzemVar2 = new zzem(bArrCopyOf, length);
            while (zzemVar2.zza() >= 16) {
                zzemVar2.zzn(2);
                zzemVar.zzg(zzemVar2.zzd(14), 14);
            }
        }
        zzemVar.zzk(bArrCopyOf, bArrCopyOf.length);
        return zzemVar;
    }

    public static zzadq zze(byte[] bArr, AtomicInteger atomicInteger) throws zzaz {
        long jZzu;
        int iZzd;
        int i;
        int i2;
        zzem zzemVarZzg = zzg(bArr);
        int iZzd2 = zzemVarZzg.zzd(32);
        int iZzf = zzf(zzemVarZzg, zzf, true) + 1;
        boolean z = iZzd2 == 1078008818;
        if (!z) {
            jZzu = -9223372036854775807L;
            iZzd = -2147483647;
        } else {
            if (!zzemVarZzg.zzp()) {
                throw zzaz.zzc("Only supports full channel mask-based audio presentation");
            }
            int i3 = iZzf - 2;
            if ((((char) (bArr[i3] << 8)) | (bArr[iZzf - 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) != zzex.zze(bArr, 0, i3, 65535)) {
                throw zzaz.zza("CRC check failed", null);
            }
            int iZzd3 = zzemVarZzg.zzd(2);
            if (iZzd3 == 0) {
                i = AdRequest.MAX_CONTENT_URL_LENGTH;
            } else if (iZzd3 == 1) {
                i = 480;
            } else {
                if (iZzd3 != 2) {
                    throw zzaz.zza("Unsupported base duration index in DTS UHD header: " + iZzd3, null);
                }
                i = 384;
            }
            int iZzd4 = zzemVarZzg.zzd(3) + 1;
            int iZzd5 = zzemVarZzg.zzd(2);
            if (iZzd5 == 0) {
                i2 = 32000;
            } else if (iZzd5 == 1) {
                i2 = 44100;
            } else {
                if (iZzd5 != 2) {
                    throw zzaz.zza("Unsupported clock rate index in DTS UHD header: " + iZzd5, null);
                }
                i2 = 48000;
            }
            if (zzemVarZzg.zzp()) {
                zzemVarZzg.zzn(36);
            }
            iZzd = (1 << zzemVarZzg.zzd(2)) * i2;
            jZzu = zzex.zzu(i * iZzd4, 1000000L, i2, RoundingMode.DOWN);
        }
        int i4 = iZzd;
        long j = jZzu;
        int iZzf2 = 0;
        for (boolean z2 = false; (z2 ? 1 : 0) < (z ? 1 : 0); z2 = true) {
            iZzf2 += zzf(zzemVarZzg, zzg, true);
        }
        for (int i5 = 0; i5 <= 0; i5++) {
            if (z) {
                atomicInteger.set(zzf(zzemVarZzg, zzh, true));
            }
            iZzf2 += atomicInteger.get() != 0 ? zzf(zzemVarZzg, zzi, true) : 0;
        }
        return new zzadq("audio/vnd.dts.uhd;profile=p2", 2, i4, iZzf + iZzf2, j, 0, null);
    }

    public static int zza(byte[] bArr) {
        int i;
        zzem zzemVarZzg = zzg(bArr);
        zzemVarZzg.zzn(42);
        if (true != zzemVarZzg.zzp()) {
            i = 8;
        } else {
            i = 12;
        }
        return zzemVarZzg.zzd(i) + 1;
    }

    public static int zzb(byte[] bArr) {
        zzem zzemVarZzg = zzg(bArr);
        zzemVarZzg.zzn(32);
        return zzf(zzemVarZzg, zzj, true) + 1;
    }

    public static zzz zzc(byte[] bArr, @Nullable String str, @Nullable String str2, int i, String str3, @Nullable zzs zzsVar) {
        int i2;
        int i3;
        zzem zzemVarZzg = zzg(bArr);
        zzemVarZzg.zzn(60);
        int i4 = zzb[zzemVarZzg.zzd(6)];
        int i5 = zzc[zzemVarZzg.zzd(4)];
        int iZzd = zzemVarZzg.zzd(5);
        if (iZzd >= 29) {
            i2 = -1;
        } else {
            i2 = (zzd[iZzd] * 1000) / 2;
        }
        zzemVarZzg.zzn(10);
        if (zzemVarZzg.zzd(2) > 0) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        int i6 = i4 + i3;
        zzx zzxVar = new zzx();
        zzxVar.zzS(str);
        zzxVar.zzG("video/mp2t");
        zzxVar.zzah("audio/vnd.dts");
        zzxVar.zzC(i2);
        zzxVar.zzD(i6);
        zzxVar.zzai(i5);
        zzxVar.zzL(null);
        zzxVar.zzW(str2);
        zzxVar.zzaf(i);
        return zzxVar.zzan();
    }

    public static zzadq zzd(byte[] bArr) throws zzaz {
        int i;
        int i2;
        int iZzd;
        int i3;
        int iZzd2;
        long jZzu;
        int i4;
        zzem zzemVarZzg = zzg(bArr);
        zzemVarZzg.zzn(40);
        int iZzd3 = zzemVarZzg.zzd(2);
        boolean zZzp = zzemVarZzg.zzp();
        if (true != zZzp) {
            i = 16;
        } else {
            i = 20;
        }
        if (true != zZzp) {
            i2 = 8;
        } else {
            i2 = 12;
        }
        zzemVarZzg.zzn(i2);
        int iZzd4 = zzemVarZzg.zzd(i) + 1;
        boolean zZzp2 = zzemVarZzg.zzp();
        int i5 = 0;
        if (zZzp2) {
            iZzd = zzemVarZzg.zzd(2);
            int iZzd5 = zzemVarZzg.zzd(3) + 1;
            if (zzemVarZzg.zzp()) {
                zzemVarZzg.zzn(36);
            }
            int iZzd6 = zzemVarZzg.zzd(3) + 1;
            int iZzd7 = zzemVarZzg.zzd(3) + 1;
            if (iZzd6 == 1 && iZzd7 == 1) {
                int i6 = iZzd3 + 1;
                int iZzd8 = zzemVarZzg.zzd(i6);
                for (int i7 = 0; i7 < i6; i7++) {
                    if (((iZzd8 >> i7) & 1) == 1) {
                        zzemVarZzg.zzn(8);
                    }
                }
                int i8 = iZzd5 * AdRequest.MAX_CONTENT_URL_LENGTH;
                if (zzemVarZzg.zzp()) {
                    zzemVarZzg.zzn(2);
                    int iZzd9 = (zzemVarZzg.zzd(2) + 1) << 2;
                    int iZzd10 = zzemVarZzg.zzd(2) + 1;
                    while (i5 < iZzd10) {
                        zzemVarZzg.zzn(iZzd9);
                        i5++;
                    }
                }
                i5 = i8;
            } else {
                throw zzaz.zzc("Multiple audio presentations or assets not supported");
            }
        } else {
            iZzd = -1;
        }
        zzemVarZzg.zzn(i);
        zzemVarZzg.zzn(12);
        if (zZzp2) {
            if (zzemVarZzg.zzp()) {
                zzemVarZzg.zzn(4);
            }
            if (zzemVarZzg.zzp()) {
                zzemVarZzg.zzn(24);
            }
            if (zzemVarZzg.zzp()) {
                zzemVarZzg.zzo(zzemVarZzg.zzd(10) + 1);
            }
            zzemVarZzg.zzn(5);
            int i9 = zze[zzemVarZzg.zzd(4)];
            iZzd2 = zzemVarZzg.zzd(8) + 1;
            i3 = i9;
        } else {
            i3 = -2147483647;
            iZzd2 = -1;
        }
        if (zZzp2) {
            if (iZzd != 0) {
                if (iZzd != 1) {
                    if (iZzd == 2) {
                        i4 = 48000;
                    } else {
                        throw zzaz.zza("Unsupported reference clock code in DTS HD header: " + iZzd, null);
                    }
                } else {
                    i4 = 44100;
                }
            } else {
                i4 = 32000;
            }
            jZzu = zzex.zzu(i5, 1000000L, i4, RoundingMode.DOWN);
        } else {
            jZzu = -9223372036854775807L;
        }
        return new zzadq("audio/vnd.dts.hd;profile=lbr", iZzd2, i3, iZzd4, jZzu, 0, null);
    }
}
