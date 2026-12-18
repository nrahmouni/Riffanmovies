package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzfv {
    public static final byte[] zza = {0, 0, 0, 1};
    public static final float[] zzb = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    private static final Object zzc = new Object();
    private static int[] zzd = new int[10];

    @Nullable
    public static String zzh(List list) {
        for (int i = 0; i < list.size(); i++) {
            byte[] bArr = (byte[]) list.get(i);
            int length = bArr.length;
            if (length > 3) {
                boolean[] zArr = new boolean[3];
                int i2 = zzfyf.zzd;
                zzfyc zzfycVar = new zzfyc();
                int i3 = 0;
                while (true) {
                    int length2 = bArr.length;
                    if (i3 >= length2) {
                        break;
                    }
                    int iZza = zza(bArr, i3, length2, zArr);
                    if (iZza != length2) {
                        zzfycVar.zzf(Integer.valueOf(iZza));
                    }
                    i3 = iZza + 3;
                }
                zzfyf zzfyfVarZzi = zzfycVar.zzi();
                for (int i4 = 0; i4 < zzfyfVarZzi.size(); i4++) {
                    if (((Integer) zzfyfVarZzi.get(i4)).intValue() + 3 < length) {
                        zzfw zzfwVar = new zzfw(bArr, ((Integer) zzfyfVarZzi.get(i4)).intValue() + 3, length);
                        zzfj zzfjVarZzm = zzm(zzfwVar);
                        if (zzfjVarZzm.zza == 33 && zzfjVarZzm.zzb == 0) {
                            zzfwVar.zzf(4);
                            int iZza2 = zzfwVar.zza(3);
                            zzfwVar.zze();
                            zzfk zzfkVarZzn = zzn(zzfwVar, true, iZza2, null);
                            return zzdk.zzd(zzfkVarZzn.zza, zzfkVarZzn.zzb, zzfkVarZzn.zzc, zzfkVarZzn.zzd, zzfkVarZzn.zze, zzfkVarZzn.zzf);
                        }
                    }
                }
            }
        }
        return null;
    }

    public static void zzi(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    private static int zzk(int i, int i2, int i3, int i4) {
        return i - ((i2 == 1 ? 2 : 1) * (i3 + i4));
    }

    private static int zzl(int i, int i2, int i3, int i4) {
        return i - (((i2 == 1 || i2 == 2) ? 2 : 1) * (i3 + i4));
    }

    public static int zza(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        zzdd.zzf(i3 >= 0);
        if (i3 == 0) {
            return i2;
        }
        if (zArr[0]) {
            zzi(zArr);
            return i - 3;
        }
        if (i3 > 1 && zArr[1] && bArr[i] == 1) {
            zzi(zArr);
            return i - 2;
        }
        if (i3 > 2 && zArr[2] && bArr[i] == 0 && bArr[i + 1] == 1) {
            zzi(zArr);
            return i - 1;
        }
        int i4 = i2 - 1;
        int i5 = i + 2;
        while (i5 < i4) {
            byte b = bArr[i5];
            if ((b & 254) == 0) {
                int i6 = i5 - 2;
                if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && b == 1) {
                    zzi(zArr);
                    return i6;
                }
                i5 = i6;
            }
            i5 += 3;
        }
        zArr[0] = i3 <= 2 ? !(i3 != 2 ? !(zArr[1] && bArr[i4] == 1) : !(zArr[2] && bArr[i2 + (-2)] == 0 && bArr[i4] == 1)) : bArr[i2 + (-3)] == 0 && bArr[i2 + (-2)] == 0 && bArr[i4] == 1;
        zArr[1] = i3 <= 1 ? zArr[2] && bArr[i4] == 0 : bArr[i2 + (-2)] == 0 && bArr[i4] == 0;
        zArr[2] = bArr[i4] == 0;
        return i2;
    }

    public static int zzb(zzz zzzVar) {
        String str = zzzVar.zzo;
        if (Objects.equals(str, "video/avc")) {
            return 1;
        }
        return (Objects.equals(str, "video/hevc") || zzay.zzg(zzzVar.zzk, "video/hevc")) ? 2 : 0;
    }

    public static int zzc(byte[] bArr, int i) {
        int i2;
        synchronized (zzc) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                try {
                    while (true) {
                        if (i3 >= i - 2) {
                            i3 = i;
                            break;
                        }
                        int i5 = i3 + 1;
                        if (bArr[i3] == 0 && bArr[i5] == 0 && bArr[i3 + 2] == 3) {
                            break;
                        }
                        i3 = i5;
                    }
                    if (i3 < i) {
                        int[] iArr = zzd;
                        int length = iArr.length;
                        if (length <= i4) {
                            zzd = Arrays.copyOf(iArr, length + length);
                        }
                        zzd[i4] = i3;
                        i3 += 3;
                        i4++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i2 = i - i4;
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < i4; i8++) {
                int i9 = zzd[i8] - i6;
                System.arraycopy(bArr, i6, bArr, i7, i9);
                int i10 = i7 + i9;
                int i11 = i10 + 1;
                bArr[i10] = 0;
                i7 = i11 + 1;
                bArr[i11] = 0;
                i6 += i9 + 3;
            }
            System.arraycopy(bArr, i6, bArr, i7, i2 - i7);
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x004a */
    /* JADX WARN: Code duplicated, block: B:35:0x00ac */
    public static zzfp zzd(byte[] bArr, int i, int i2, @Nullable zzfs zzfsVar) {
        boolean z;
        int i3;
        int i4;
        int iZzl;
        int iZzk;
        int i5;
        int i6;
        int i7;
        int i8;
        int iZzc;
        int i9;
        int i10;
        int i11;
        int iMax;
        float f;
        int i12;
        int i13;
        int i14;
        int iZzb;
        int i15;
        zzfr zzfrVar;
        int iZza;
        int i16;
        int i17;
        zzfn zzfnVar;
        zzfj zzfjVarZzm = zzm(new zzfw(bArr, i, i2));
        zzfw zzfwVar = new zzfw(bArr, i + 2, i2);
        zzfwVar.zzf(4);
        int iZza2 = zzfwVar.zza(3);
        int i18 = zzfjVarZzm.zzb;
        if (i18 == 0 || iZza2 != 7) {
            z = false;
        } else {
            iZza2 = 7;
            z = true;
        }
        if (zzfsVar != null) {
            zzfyf zzfyfVar = zzfsVar.zza;
            if (zzfyfVar.isEmpty()) {
                i3 = 0;
            } else {
                i3 = ((zzfi) zzfyfVar.get(Math.min(i18, zzfyfVar.size() - 1))).zza;
            }
        } else {
            i3 = 0;
        }
        zzfk zzfkVarZzn = null;
        if (!z) {
            zzfwVar.zze();
            zzfkVarZzn = zzn(zzfwVar, true, iZza2, null);
        } else if (zzfsVar != null) {
            zzfl zzflVar = zzfsVar.zzb;
            int i19 = zzflVar.zzb[i3];
            zzfyf zzfyfVar2 = zzflVar.zza;
            if (zzfyfVar2.size() > i19) {
                zzfkVarZzn = (zzfk) zzfyfVar2.get(i19);
            }
        }
        int iZzc2 = zzfwVar.zzc();
        if (z) {
            int iZza3 = zzfwVar.zzh() ? zzfwVar.zza(8) : -1;
            if (zzfsVar == null || (zzfnVar = zzfsVar.zzc) == null) {
                i8 = 0;
                i6 = 0;
                i10 = 0;
                i9 = 0;
                iZzc = 0;
                i7 = 0;
                i5 = 0;
            } else {
                if (iZza3 == -1) {
                    iZza3 = zzfnVar.zzb[i3];
                }
                if (iZza3 != -1) {
                    zzfyf zzfyfVar3 = zzfnVar.zza;
                    if (zzfyfVar3.size() > iZza3) {
                        zzfm zzfmVar = (zzfm) zzfyfVar3.get(iZza3);
                        int i20 = zzfmVar.zza;
                        i5 = zzfmVar.zzd;
                        i7 = zzfmVar.zze;
                        int i21 = zzfmVar.zzb;
                        i10 = i20;
                        i6 = i7;
                        i8 = i5;
                        iZzc = zzfmVar.zzc;
                        i9 = i21;
                    } else {
                        i8 = 0;
                        i6 = 0;
                        i10 = 0;
                        i9 = 0;
                        iZzc = 0;
                        i7 = 0;
                        i5 = 0;
                    }
                } else {
                    i8 = 0;
                    i6 = 0;
                    i10 = 0;
                    i9 = 0;
                    iZzc = 0;
                    i7 = 0;
                    i5 = 0;
                }
            }
        } else {
            int iZzc3 = zzfwVar.zzc();
            if (iZzc3 == 3) {
                zzfwVar.zze();
                i4 = 3;
            } else {
                i4 = iZzc3;
            }
            int iZzc4 = zzfwVar.zzc();
            int iZzc5 = zzfwVar.zzc();
            if (zzfwVar.zzh()) {
                int iZzc6 = zzfwVar.zzc();
                int iZzc7 = zzfwVar.zzc();
                int iZzc8 = zzfwVar.zzc();
                int iZzc9 = zzfwVar.zzc();
                iZzl = zzl(iZzc4, i4, iZzc6, iZzc7);
                iZzk = zzk(iZzc5, i4, iZzc8, iZzc9);
            } else {
                iZzl = iZzc4;
                iZzk = iZzc5;
            }
            int iZzc10 = zzfwVar.zzc();
            i5 = iZzl;
            i6 = iZzc5;
            i7 = iZzk;
            i8 = iZzc4;
            iZzc = zzfwVar.zzc();
            i9 = iZzc10;
            i10 = iZzc3;
        }
        int iZzc11 = zzfwVar.zzc();
        if (z) {
            i11 = i5;
            iMax = -1;
        } else {
            int i22 = true != zzfwVar.zzh() ? iZza2 : 0;
            iMax = -1;
            while (i22 <= iZza2) {
                zzfwVar.zzc();
                iMax = Math.max(zzfwVar.zzc(), iMax);
                zzfwVar.zzc();
                i22++;
                i5 = i5;
            }
            i11 = i5;
        }
        zzfwVar.zzc();
        zzfwVar.zzc();
        zzfwVar.zzc();
        zzfwVar.zzc();
        zzfwVar.zzc();
        zzfwVar.zzc();
        if (zzfwVar.zzh()) {
            int i23 = 6;
            if (z && zzfwVar.zzh()) {
                zzfwVar.zzf(6);
            } else if (zzfwVar.zzh()) {
                int i24 = 0;
                int i25 = 4;
                while (i24 < i25) {
                    int i26 = 0;
                    while (i26 < i23) {
                        if (zzfwVar.zzh()) {
                            int iMin = Math.min(64, 1 << ((i24 + i24) + 4));
                            if (i24 > 1) {
                                zzfwVar.zzb();
                            }
                            for (int i27 = 0; i27 < iMin; i27++) {
                                zzfwVar.zzb();
                            }
                            i17 = 3;
                        } else {
                            zzfwVar.zzc();
                            i17 = 3;
                        }
                        i26 += i24 == i17 ? 3 : 1;
                        iMax = iMax;
                        iZzc2 = iZzc2;
                        i23 = 6;
                    }
                    i24++;
                    i25 = 4;
                    i23 = 6;
                }
            }
        }
        int i28 = iMax;
        int i29 = iZzc2;
        zzfwVar.zzf(2);
        if (zzfwVar.zzh()) {
            zzfwVar.zzf(8);
            zzfwVar.zzc();
            zzfwVar.zzc();
            zzfwVar.zze();
        }
        int iZzc12 = zzfwVar.zzc();
        int[] iArr = new int[0];
        int[] iArrCopyOf = new int[0];
        int i30 = 0;
        int i31 = iZzc;
        int i32 = -1;
        int i33 = -1;
        while (i30 < iZzc12) {
            if (i30 == 0 || !zzfwVar.zzh()) {
                int iZzc13 = zzfwVar.zzc();
                int iZzc14 = zzfwVar.zzc();
                int[] iArr2 = new int[iZzc13];
                int i34 = 0;
                while (i34 < iZzc13) {
                    iArr2[i34] = (i34 > 0 ? iArr2[i34 - 1] : 0) - (zzfwVar.zzc() + 1);
                    zzfwVar.zze();
                    i34++;
                }
                int[] iArr3 = new int[iZzc14];
                int i35 = 0;
                while (i35 < iZzc14) {
                    iArr3[i35] = (i35 > 0 ? iArr3[i35 - 1] : 0) + zzfwVar.zzc() + 1;
                    zzfwVar.zze();
                    i35++;
                }
                i33 = iZzc14;
                iArr = iArr2;
                iArrCopyOf = iArr3;
                i32 = iZzc13;
            } else {
                int i36 = i32 + i33;
                boolean zZzh = zzfwVar.zzh();
                boolean z2 = true;
                int iZzc15 = zzfwVar.zzc() + 1;
                int i37 = 1 - ((zZzh ? 1 : 0) + (zZzh ? 1 : 0));
                int i38 = i36 + 1;
                boolean[] zArr = new boolean[i38];
                int i39 = 0;
                while (i39 <= i36) {
                    if (zzfwVar.zzh()) {
                        zArr[i39] = z2;
                    } else {
                        zArr[i39] = zzfwVar.zzh();
                    }
                    i39++;
                    z2 = true;
                }
                int i40 = i33 - 1;
                int[] iArr4 = new int[i38];
                int[] iArr5 = new int[i38];
                int i41 = 0;
                while (true) {
                    i16 = i37 * iZzc15;
                    if (i40 < 0) {
                        break;
                    }
                    int i42 = iArrCopyOf[i40] + i16;
                    if (i42 < 0 && zArr[i32 + i40]) {
                        iArr4[i41] = i42;
                        i41++;
                    }
                    i40--;
                }
                if (i16 < 0 && zArr[i36]) {
                    iArr4[i41] = i16;
                    i41++;
                }
                int i43 = i41;
                for (int i44 = 0; i44 < i32; i44++) {
                    int i45 = iArr[i44] + i16;
                    if (i45 < 0 && zArr[i44]) {
                        iArr4[i43] = i45;
                        i43++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i43);
                int i46 = 0;
                for (int i47 = i32 - 1; i47 >= 0; i47--) {
                    int i48 = iArr[i47] + i16;
                    if (i48 > 0 && zArr[i47]) {
                        iArr5[i46] = i48;
                        i46++;
                    }
                }
                if (i16 > 0 && zArr[i36]) {
                    iArr5[i46] = i16;
                    i46++;
                }
                int i49 = i46;
                for (int i50 = 0; i50 < i33; i50++) {
                    int i51 = iArrCopyOf[i50] + i16;
                    if (i51 > 0 && zArr[i32 + i50]) {
                        iArr5[i49] = i51;
                        i49++;
                    }
                }
                i33 = i49;
                iArrCopyOf = Arrays.copyOf(iArr5, i49);
                i32 = i43;
                iArr = iArrCopyOf2;
            }
            i30++;
            iZzc12 = iZzc12;
            iZza2 = iZza2;
            zzfjVarZzm = zzfjVarZzm;
            i9 = i9;
            i10 = i10;
            zzfkVarZzn = zzfkVarZzn;
        }
        int i52 = iZza2;
        zzfj zzfjVar = zzfjVarZzm;
        int i53 = i10;
        int i54 = i9;
        zzfk zzfkVar = zzfkVarZzn;
        if (zzfwVar.zzh()) {
            int iZzc16 = zzfwVar.zzc();
            for (int i55 = 0; i55 < iZzc16; i55++) {
                zzfwVar.zzf(iZzc11 + 5);
            }
        }
        zzfwVar.zzf(2);
        float f2 = 1.0f;
        if (zzfwVar.zzh()) {
            if (zzfwVar.zzh()) {
                int iZza4 = zzfwVar.zza(8);
                if (iZza4 == 255) {
                    int iZza5 = zzfwVar.zza(16);
                    int iZza6 = zzfwVar.zza(16);
                    if (iZza5 != 0 && iZza6 != 0) {
                        f2 = iZza5 / iZza6;
                    }
                } else if (iZza4 < 17) {
                    f2 = zzb[iZza4];
                } else {
                    zzea.zzf("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iZza4);
                }
            }
            if (zzfwVar.zzh()) {
                zzfwVar.zze();
            }
            if (zzfwVar.zzh()) {
                zzfwVar.zzf(3);
                i15 = true != zzfwVar.zzh() ? 2 : 1;
                if (zzfwVar.zzh()) {
                    int iZza7 = zzfwVar.zza(8);
                    int iZza8 = zzfwVar.zza(8);
                    zzfwVar.zzf(8);
                    iZza = zzk.zza(iZza7);
                    iZzb = zzk.zzb(iZza8);
                } else {
                    iZzb = -1;
                    iZza = -1;
                }
            } else {
                if (zzfsVar != null && (zzfrVar = zzfsVar.zzd) != null) {
                    int i56 = zzfrVar.zzb[i3];
                    zzfyf zzfyfVar4 = zzfrVar.zza;
                    if (zzfyfVar4.size() > i56) {
                        zzfq zzfqVar = (zzfq) zzfyfVar4.get(i56);
                        iZza = zzfqVar.zza;
                        int i57 = zzfqVar.zzb;
                        iZzb = zzfqVar.zzc;
                        i15 = i57;
                    }
                }
                iZzb = -1;
                i15 = -1;
                iZza = -1;
            }
            if (zzfwVar.zzh()) {
                zzfwVar.zzc();
                zzfwVar.zzc();
            }
            zzfwVar.zze();
            if (zzfwVar.zzh()) {
                i7 += i7;
            }
            i13 = iZzb;
            f = f2;
            i12 = i15;
            i14 = iZza;
        } else {
            f = 1.0f;
            i12 = -1;
            i13 = -1;
            i14 = -1;
        }
        return new zzfp(zzfjVar, i52, zzfkVar, i53, i54, i31, i29, i11, i7, i8, i6, f, i28, i14, i12, i13);
    }

    /* JADX WARN: Code duplicated, block: B:445:0x014b */
    /* JADX WARN: Code duplicated, block: B:60:0x010f */
    /* JADX WARN: Code duplicated, block: B:68:0x0126 */
    /* JADX WARN: Code duplicated, block: B:72:0x0138 */
    /* JADX WARN: Code duplicated, block: B:74:0x013d */
    /* JADX WARN: Code duplicated, block: B:76:0x0145 */
    /* JADX WARN: Multi-variable type inference failed */
    public static zzfs zze(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        zzfr zzfrVar;
        boolean z;
        int iZza;
        int iZza2;
        int iZza3;
        int iZza4;
        int i5;
        int i6;
        boolean[][] zArr;
        int i7;
        int i8;
        zzfl zzflVar;
        int[] iArr;
        int i9;
        int i10;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean zZzh;
        int i11;
        int i12;
        int i13;
        int iZzc;
        int i14;
        int i15;
        int i16;
        zzfw zzfwVar = new zzfw(bArr, i, i2);
        zzfj zzfjVarZzm = zzm(zzfwVar);
        zzfwVar.zzf(4);
        boolean zZzh2 = zzfwVar.zzh();
        boolean zZzh3 = zzfwVar.zzh();
        int iZza5 = zzfwVar.zza(6) + 1;
        int iZza6 = zzfwVar.zza(3);
        zzfwVar.zzf(17);
        zzfk zzfkVarZzn = zzn(zzfwVar, true, iZza6, null);
        int i17 = 0;
        for (int i18 = true != zzfwVar.zzh() ? iZza6 : 0; i18 <= iZza6; i18++) {
            zzfwVar.zzc();
            zzfwVar.zzc();
            zzfwVar.zzc();
        }
        int iZza7 = zzfwVar.zza(6);
        int iZzc2 = zzfwVar.zzc() + 1;
        zzfl zzflVar2 = new zzfl(zzfyf.zzo(zzfkVarZzn), new int[1]);
        boolean z5 = iZza5 >= 2 && iZzc2 >= 2;
        boolean z6 = zZzh2 && zZzh3;
        int i19 = iZza7 + 1;
        if (!z5 || !z6 || i19 < iZza5) {
            return new zzfs(zzfjVarZzm, null, zzflVar2, null, null);
        }
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iZzc2, i19);
        int[] iArr3 = new int[iZzc2];
        int[] iArr4 = new int[iZzc2];
        iArr2[0][0] = 0;
        iArr3[0] = 1;
        iArr4[0] = 0;
        for (int i20 = 1; i20 < iZzc2; i20++) {
            int i21 = 0;
            for (int i22 = 0; i22 <= iZza7; i22++) {
                if (zzfwVar.zzh()) {
                    iArr2[i20][i21] = i22;
                    iArr4[i20] = i22;
                    i21++;
                }
                iArr3[i20] = i21;
            }
        }
        int i23 = 8;
        if (zzfwVar.zzh()) {
            zzfwVar.zzf(64);
            if (zzfwVar.zzh()) {
                zzfwVar.zzc();
            }
            int iZzc3 = zzfwVar.zzc();
            while (i17 < iZzc3) {
                zzfwVar.zzc();
                if (i17 == 0 || zzfwVar.zzh()) {
                    boolean zZzh4 = zzfwVar.zzh();
                    boolean zZzh5 = zzfwVar.zzh();
                    z3 = zZzh4;
                    z4 = zZzh5;
                    if (zZzh4 || zZzh5) {
                        zZzh = zzfwVar.zzh();
                        if (zZzh) {
                            zzfwVar.zzf(19);
                        }
                        zzfwVar.zzf(i23);
                        if (zZzh) {
                            zzfwVar.zzf(4);
                        }
                        zzfwVar.zzf(15);
                        i12 = zZzh4;
                        i11 = zZzh5;
                    }
                    i13 = 0;
                    while (i13 <= iZza6) {
                        if (!zzfwVar.zzh() || zzfwVar.zzh()) {
                            zzfwVar.zzc();
                        } else {
                            if (zzfwVar.zzh()) {
                                iZzc = 0;
                            }
                            i14 = i12 + i11;
                            int[] iArr5 = iArr4;
                            i15 = 0;
                            while (i15 < i14) {
                                int i24 = i14;
                                for (i16 = 0; i16 <= iZzc; i16++) {
                                    zzfwVar.zzc();
                                    zzfwVar.zzc();
                                    if (zZzh) {
                                        zzfwVar.zzc();
                                        zzfwVar.zzc();
                                    }
                                    zzfwVar.zze();
                                }
                                i15++;
                                i14 = i24;
                            }
                            i13++;
                            iZzc3 = iZzc3;
                            iArr4 = iArr5;
                        }
                        iZzc = zzfwVar.zzc();
                        i14 = i12 + i11;
                        int[] iArr6 = iArr4;
                        i15 = 0;
                        while (i15 < i14) {
                            int i25 = i14;
                            while (i16 <= iZzc) {
                                zzfwVar.zzc();
                                zzfwVar.zzc();
                                if (zZzh) {
                                    zzfwVar.zzc();
                                    zzfwVar.zzc();
                                }
                                zzfwVar.zze();
                            }
                            i15++;
                            i14 = i25;
                        }
                        i13++;
                        iZzc3 = iZzc3;
                        iArr4 = iArr6;
                    }
                    i17++;
                    i23 = 8;
                } else {
                    z3 = false;
                    z4 = false;
                }
                zZzh = false;
                i12 = z3;
                i11 = z4;
                i13 = 0;
                while (i13 <= iZza6) {
                    if (zzfwVar.zzh()) {
                        zzfwVar.zzc();
                        iZzc = zzfwVar.zzc();
                    } else {
                        zzfwVar.zzc();
                        iZzc = zzfwVar.zzc();
                    }
                    i14 = i12 + i11;
                    int[] iArr7 = iArr4;
                    i15 = 0;
                    while (i15 < i14) {
                        int i26 = i14;
                        while (i16 <= iZzc) {
                            zzfwVar.zzc();
                            zzfwVar.zzc();
                            if (zZzh) {
                                zzfwVar.zzc();
                                zzfwVar.zzc();
                            }
                            zzfwVar.zze();
                        }
                        i15++;
                        i14 = i26;
                    }
                    i13++;
                    iZzc3 = iZzc3;
                    iArr4 = iArr7;
                }
                i17++;
                i23 = 8;
            }
        }
        int[] iArr8 = iArr4;
        if (!zzfwVar.zzh()) {
            return new zzfs(zzfjVarZzm, null, zzflVar2, null, null);
        }
        zzfwVar.zzd();
        zzfk zzfkVarZzn2 = zzn(zzfwVar, false, iZza6, zzfkVarZzn);
        boolean zZzh6 = zzfwVar.zzh();
        boolean[] zArr2 = new boolean[16];
        int i27 = 0;
        for (int i28 = 0; i28 < 16; i28++) {
            boolean zZzh7 = zzfwVar.zzh();
            zArr2[i28] = zZzh7;
            if (zZzh7) {
                i27++;
            }
        }
        if (i27 == 0 || !zArr2[1]) {
            return new zzfs(zzfjVarZzm, null, zzflVar2, null, null);
        }
        int i29 = i27 + 1;
        int[] iArr9 = new int[i27];
        for (int i30 = 0; i30 < i27 - (zZzh6 ? 1 : 0); i30++) {
            iArr9[i30] = zzfwVar.zza(3);
        }
        int[] iArr10 = new int[i29];
        if (zZzh6) {
            for (int i31 = 1; i31 < i27; i31++) {
                for (int i32 = 0; i32 < i31; i32++) {
                    iArr10[i31] = iArr10[i31] + iArr9[i32] + 1;
                }
            }
            iArr10[i27] = 6;
        }
        int[][] iArr11 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iZza5, i27);
        int[] iArr12 = new int[iZza5];
        iArr12[0] = 0;
        boolean zZzh8 = zzfwVar.zzh();
        int i33 = 1;
        while (i33 < iZza5) {
            if (zZzh8) {
                iArr12[i33] = zzfwVar.zza(6);
            } else {
                iArr12[i33] = i33;
            }
            if (zZzh6) {
                z2 = zZzh6 ? 1 : 0;
                int i34 = 0;
                while (i34 < i27) {
                    int i35 = i34 + 1;
                    iArr11[i33][i34] = (iArr12[i33] & ((1 << iArr10[i35]) - 1)) >> iArr10[i34];
                    i34 = i35;
                }
            } else {
                int i36 = 0;
                while (i36 < i27) {
                    iArr11[i33][i36] = zzfwVar.zza(iArr9[i36] + 1);
                    i36++;
                    zZzh6 = zZzh6 ? 1 : 0;
                }
                z2 = zZzh6;
            }
            i33++;
            zZzh6 = z2;
        }
        int[] iArr13 = new int[i19];
        int i37 = 1;
        for (int i38 = 0; i38 < iZza5; i38++) {
            iArr13[iArr12[i38]] = -1;
            int i39 = 0;
            int i40 = 0;
            while (i39 < 16) {
                if (zArr2[i39]) {
                    i9 = 1;
                    if (i39 == 1) {
                        iArr13[iArr12[i38]] = iArr11[i38][i40];
                        i10 = 1;
                    } else {
                        i10 = i39;
                    }
                    i40++;
                    i39 = i10;
                } else {
                    i9 = 1;
                }
                i39 += i9;
            }
            if (i38 > 0) {
                int i41 = 0;
                while (true) {
                    if (i41 >= i38) {
                        i37++;
                        break;
                    }
                    if (iArr13[iArr12[i38]] == iArr13[iArr12[i41]]) {
                        break;
                    }
                    i41++;
                }
            }
        }
        int iZza8 = zzfwVar.zza(4);
        if (i37 < 2 || iZza8 == 0) {
            return new zzfs(zzfjVarZzm, null, zzflVar2, null, null);
        }
        int[] iArr14 = new int[i37];
        for (int i42 = 0; i42 < i37; i42++) {
            iArr14[i42] = zzfwVar.zza(iZza8);
        }
        int[] iArr15 = new int[i19];
        for (int i43 = 0; i43 < iZza5; i43++) {
            iArr15[Math.min(iArr12[i43], iZza7)] = i43;
        }
        zzfyc zzfycVar = new zzfyc();
        int i44 = 0;
        while (i44 <= iZza7) {
            int[] iArr16 = iArr13;
            int iMin = Math.min(iArr13[i44], i37 - 1);
            zzfycVar.zzf(new zzfi(iArr15[i44], iMin >= 0 ? iArr14[iMin] : -1));
            i44++;
            iArr13 = iArr16;
        }
        zzfyf zzfyfVarZzi = zzfycVar.zzi();
        if (((zzfi) zzfyfVarZzi.get(0)).zzb == -1) {
            return new zzfs(zzfjVarZzm, null, zzflVar2, null, null);
        }
        int i45 = 1;
        while (true) {
            if (i45 > iZza7) {
                i3 = -1;
                i45 = -1;
                break;
            }
            i3 = -1;
            if (((zzfi) zzfyfVarZzi.get(i45)).zzb != -1) {
                break;
            }
            i45++;
        }
        if (i45 == i3) {
            return new zzfs(zzfjVarZzm, null, zzflVar2, null, null);
        }
        Class cls = Boolean.TYPE;
        boolean[][] zArr3 = (boolean[][]) Array.newInstance((Class<?>) cls, iZza5, iZza5);
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls, iZza5, iZza5);
        for (int i46 = 1; i46 < iZza5; i46++) {
            for (int i47 = 0; i47 < i46; i47++) {
                boolean[] zArr5 = zArr3[i46];
                boolean[] zArr6 = zArr4[i46];
                boolean zZzh9 = zzfwVar.zzh();
                zArr6[i47] = zZzh9;
                zArr5[i47] = zZzh9;
            }
        }
        for (int i48 = 1; i48 < iZza5; i48++) {
            int i49 = iZza5 - 1;
            for (int i50 = 0; i50 < i49; i50++) {
                for (int i51 = 0; i51 < i48; i51++) {
                    boolean[] zArr7 = zArr4[i48];
                    if (zArr7[i51] && zArr4[i51][i50]) {
                        zArr7[i50] = true;
                        break;
                    }
                }
            }
        }
        int[] iArr17 = new int[i19];
        for (int i52 = 0; i52 < iZza5; i52++) {
            int i53 = 0;
            for (int i54 = 0; i54 < i52; i54++) {
                i53 += zArr3[i52][i54] ? 1 : 0;
            }
            iArr17[iArr12[i52]] = i53;
        }
        int i55 = 0;
        for (int i56 = 0; i56 < iZza5; i56++) {
            if (iArr17[iArr12[i56]] == 0) {
                i55++;
            }
        }
        if (i55 > 1) {
            return new zzfs(zzfjVarZzm, null, zzflVar2, null, null);
        }
        int[] iArr18 = new int[iZza5];
        int[] iArr19 = new int[iZzc2];
        if (zzfwVar.zzh()) {
            for (int i57 = 0; i57 < iZza5; i57++) {
                iArr18[i57] = zzfwVar.zza(3);
            }
            i4 = iZza6;
        } else {
            i4 = iZza6;
            Arrays.fill(iArr18, 0, iZza5, i4);
        }
        int i58 = 0;
        while (i58 < iZzc2) {
            boolean[][] zArr8 = zArr4;
            int[] iArr20 = iArr17;
            int[] iArr21 = iArr12;
            int iMax = 0;
            for (int i59 = 0; i59 < iArr3[i58]; i59++) {
                iMax = Math.max(iMax, iArr18[((zzfi) zzfyfVarZzi.get(iArr2[i58][i59])).zza]);
            }
            iArr19[i58] = iMax + 1;
            i58++;
            zArr4 = zArr8;
            iArr12 = iArr21;
            iArr17 = iArr20;
        }
        boolean[][] zArr9 = zArr4;
        int[] iArr22 = iArr17;
        int[] iArr23 = iArr12;
        if (zzfwVar.zzh()) {
            int i60 = 0;
            while (i60 < iZza5 - 1) {
                int i61 = i60 + 1;
                for (int i62 = i61; i62 < iZza5; i62++) {
                    if (zArr3[i62][i60]) {
                        zzfwVar.zzf(3);
                    }
                }
                i60 = i61;
            }
        }
        zzfwVar.zze();
        int iZzc4 = zzfwVar.zzc() + 1;
        zzfyc zzfycVar2 = new zzfyc();
        zzfycVar2.zzf(zzfkVarZzn);
        if (iZzc4 > 1) {
            zzfycVar2.zzf(zzfkVarZzn2);
            zzfk zzfkVarZzn3 = zzfkVarZzn2;
            for (int i63 = 2; i63 < iZzc4; i63++) {
                zzfkVarZzn3 = zzn(zzfwVar, zzfwVar.zzh(), i4, zzfkVarZzn3);
                zzfycVar2.zzf(zzfkVarZzn3);
            }
        }
        zzfyf zzfyfVarZzi2 = zzfycVar2.zzi();
        int iZzc5 = zzfwVar.zzc() + iZzc2;
        if (iZzc5 > iZzc2) {
            return new zzfs(zzfjVarZzm, null, zzflVar2, null, null);
        }
        int iZza9 = zzfwVar.zza(2);
        boolean[][] zArr10 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, iZzc5, i19);
        int[] iArr24 = new int[iZzc5];
        int[] iArr25 = new int[iZzc5];
        int i64 = 0;
        while (i64 < iZzc2) {
            int i65 = iZzc2;
            iArr24[i64] = 0;
            int i66 = iArr8[i64];
            iArr25[i64] = i66;
            if (iZza9 == 0) {
                iArr = iArr19;
                i8 = iZza5;
                zzflVar = zzflVar2;
                Arrays.fill(zArr10[i64], 0, iArr3[i64], true);
                iArr24[i64] = iArr3[i64];
            } else {
                i8 = iZza5;
                zzflVar = zzflVar2;
                iArr = iArr19;
                if (iZza9 == 1) {
                    for (int i67 = 0; i67 < iArr3[i64]; i67++) {
                        zArr10[i64][i67] = iArr2[i64][i67] == i66;
                    }
                    iArr24[i64] = 1;
                } else {
                    zArr10[0][0] = true;
                    iArr24[0] = 1;
                }
                i64++;
                iZzc2 = i65;
                iArr19 = iArr;
                iZza5 = i8;
                zzflVar2 = zzflVar;
            }
            i64++;
            iZzc2 = i65;
            iArr19 = iArr;
            iZza5 = i8;
            zzflVar2 = zzflVar;
        }
        int i68 = iZza5;
        zzfl zzflVar3 = zzflVar2;
        int[] iArr26 = iArr19;
        int i69 = iZzc2;
        int[] iArr27 = new int[i19];
        int i70 = 2;
        boolean[][] zArr11 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, iZzc5, i19);
        int i71 = 0;
        int i72 = 1;
        while (i72 < iZzc5) {
            if (iZza9 == i70) {
                for (int i73 = 0; i73 < iArr3[i72]; i73++) {
                    zArr10[i72][i73] = zzfwVar.zzh();
                    int i74 = iArr24[i72];
                    boolean z7 = zArr10[i72][i73];
                    iArr24[i72] = i74 + (z7 ? 1 : 0);
                    if (z7) {
                        iArr25[i72] = iArr2[i72][i73];
                    }
                }
            }
            if (i71 == 0) {
                if (iArr2[i72][0] == 0 && zArr10[i72][0]) {
                    i71 = 0;
                    for (int i75 = 1; i75 < iArr3[i72]; i75++) {
                        if (iArr2[i72][i75] == i45 && zArr10[i72][i45]) {
                            i71 = i72;
                        }
                    }
                } else {
                    i71 = 0;
                }
            }
            int i76 = 0;
            while (i76 < iArr3[i72]) {
                if (iZzc4 > 1) {
                    zArr11[i72][i76] = zArr10[i72][i76];
                    zArr = zArr10;
                    i7 = iZza9;
                    i5 = i45;
                    int iZza10 = zzgay.zza(iZzc4, RoundingMode.CEILING);
                    if (zArr11[i72][i76]) {
                        i6 = iZzc4;
                        break;
                    }
                    int i77 = ((zzfi) zzfyfVarZzi.get(iArr2[i72][i76])).zza;
                    int i78 = 0;
                    while (true) {
                        if (i78 >= i76) {
                            i6 = iZzc4;
                            break;
                        }
                        i6 = iZzc4;
                        if (zArr9[i77][((zzfi) zzfyfVarZzi.get(iArr2[i72][i78])).zza]) {
                            zArr11[i72][i76] = true;
                            break;
                        }
                        i78++;
                        iZzc4 = i6;
                    }
                    if (zArr11[i72][i76]) {
                        if (i71 <= 0 || i72 != i71) {
                            zzfwVar.zzf(iZza10);
                        } else {
                            iArr27[i76] = zzfwVar.zza(iZza10);
                        }
                    }
                } else {
                    i5 = i45;
                    i6 = iZzc4;
                    zArr = zArr10;
                    i7 = iZza9;
                }
                i76++;
                iZza9 = i7;
                zArr10 = zArr;
                i45 = i5;
                iZzc4 = i6;
            }
            int i79 = i45;
            int i80 = iZzc4;
            boolean[][] zArr12 = zArr10;
            int i81 = iZza9;
            if (iArr24[i72] == 1 && iArr22[iArr25[i72]] > 0) {
                zzfwVar.zze();
            }
            i72++;
            iZza9 = i81;
            zArr10 = zArr12;
            i45 = i79;
            iZzc4 = i80;
            i70 = 2;
        }
        if (i71 == 0) {
            return new zzfs(zzfjVarZzm, null, zzflVar3, null, null);
        }
        int iZzc6 = zzfwVar.zzc() + 1;
        zzfyc zzfycVarZzi = zzfyf.zzi(iZzc6);
        int[] iArr28 = new int[i68];
        int i82 = 0;
        while (i82 < iZzc6) {
            int iZza11 = zzfwVar.zza(16);
            int iZza12 = zzfwVar.zza(16);
            if (zzfwVar.zzh()) {
                iZza2 = zzfwVar.zza(2);
                if (iZza2 == 3) {
                    zzfwVar.zze();
                }
                iZza3 = zzfwVar.zza(4);
                iZza4 = zzfwVar.zza(4);
            } else {
                iZza2 = 0;
                iZza3 = 0;
                iZza4 = 0;
            }
            if (zzfwVar.zzh()) {
                int iZzc7 = zzfwVar.zzc();
                int iZzc8 = zzfwVar.zzc();
                int iZzc9 = zzfwVar.zzc();
                int iZzc10 = zzfwVar.zzc();
                iZza11 = zzl(iZza11, iZza2, iZzc7, iZzc8);
                iZza12 = zzk(iZza12, iZza2, iZzc9, iZzc10);
            }
            zzfycVarZzi.zzf(new zzfm(iZza2, iZza3, iZza4, iZza11, iZza12));
            i82++;
            zzfyfVarZzi = zzfyfVarZzi;
            zzfjVarZzm = zzfjVarZzm;
        }
        zzfj zzfjVar = zzfjVarZzm;
        zzfyf zzfyfVar = zzfyfVarZzi;
        if (iZzc6 <= 1 || !zzfwVar.zzh()) {
            for (int i83 = 1; i83 < i68; i83++) {
                iArr28[i83] = Math.min(i83, iZzc6 - 1);
            }
        } else {
            int iZza13 = zzgay.zza(iZzc6, RoundingMode.CEILING);
            for (int i84 = 1; i84 < i68; i84++) {
                iArr28[i84] = zzfwVar.zza(iZza13);
            }
        }
        zzfn zzfnVar = new zzfn(zzfycVarZzi.zzi(), iArr28);
        zzfwVar.zzf(2);
        for (int i85 = 1; i85 < i68; i85++) {
            if (iArr22[iArr23[i85]] == 0) {
                zzfwVar.zze();
            }
        }
        for (int i86 = 1; i86 < iZzc5; i86++) {
            boolean zZzh10 = zzfwVar.zzh();
            int i87 = 0;
            while (i87 < iArr26[i86]) {
                if ((i87 <= 0 || !zZzh10) ? i87 == 0 : zzfwVar.zzh()) {
                    for (int i88 = 0; i88 < iArr3[i86]; i88++) {
                        if (zArr11[i86][i88]) {
                            zzfwVar.zzc();
                        }
                    }
                    zzfwVar.zzc();
                    zzfwVar.zzc();
                }
                i87++;
            }
        }
        int iZzc11 = zzfwVar.zzc() + 2;
        if (zzfwVar.zzh()) {
            zzfwVar.zzf(iZzc11);
        } else {
            for (int i89 = 1; i89 < i68; i89++) {
                for (int i90 = 0; i90 < i89; i90++) {
                    if (zArr3[i89][i90]) {
                        zzfwVar.zzf(iZzc11);
                    }
                }
            }
        }
        int iZzc12 = zzfwVar.zzc();
        for (int i91 = 1; i91 <= iZzc12; i91++) {
            zzfwVar.zzf(8);
        }
        if (zzfwVar.zzh()) {
            zzfwVar.zzd();
            if (zzfwVar.zzh() || zzfwVar.zzh()) {
                zzfwVar.zze();
            }
            boolean zZzh11 = zzfwVar.zzh();
            boolean zZzh12 = zzfwVar.zzh();
            if (zZzh11 || zZzh12) {
                for (int i92 = 0; i92 < i69; i92++) {
                    for (int i93 = 0; i93 < iArr26[i92]; i93++) {
                        boolean zZzh13 = zZzh11 ? zzfwVar.zzh() : false;
                        boolean zZzh14 = zZzh12 ? zzfwVar.zzh() : false;
                        if (zZzh13) {
                            zzfwVar.zzf(32);
                        }
                        if (zZzh14) {
                            zzfwVar.zzf(18);
                        }
                    }
                }
            }
            boolean zZzh15 = zzfwVar.zzh();
            if (zZzh15) {
                z = true;
                iZza = zzfwVar.zza(4) + 1;
            } else {
                z = true;
                iZza = i68;
            }
            zzfyc zzfycVarZzi2 = zzfyf.zzi(iZza);
            int[] iArr29 = new int[i68];
            int i94 = 0;
            while (i94 < iZza) {
                zzfwVar.zzf(3);
                int i95 = z != zzfwVar.zzh() ? 2 : 1;
                int iZza14 = zzk.zza(zzfwVar.zza(8));
                int iZzb = zzk.zzb(zzfwVar.zza(8));
                zzfwVar.zzf(8);
                zzfycVarZzi2.zzf(new zzfq(iZza14, i95, iZzb));
                i94++;
                z = true;
            }
            if (zZzh15 && iZza > 1) {
                for (int i96 = 0; i96 < i68; i96++) {
                    iArr29[i96] = zzfwVar.zza(4);
                }
            }
            zzfrVar = new zzfr(zzfycVarZzi2.zzi(), iArr29);
        } else {
            zzfrVar = null;
        }
        return new zzfs(zzfjVar, zzfyfVar, new zzfl(zzfyfVarZzi2, iArr27), zzfnVar, zzfrVar);
    }

    public static zzft zzf(byte[] bArr, int i, int i2) {
        zzfw zzfwVar = new zzfw(bArr, 4, i2);
        int iZzc = zzfwVar.zzc();
        int iZzc2 = zzfwVar.zzc();
        zzfwVar.zze();
        return new zzft(iZzc, iZzc2, zzfwVar.zzh());
    }

    /* JADX WARN: Code duplicated, block: B:101:0x019e */
    /* JADX WARN: Code duplicated, block: B:102:0x01a3 */
    /* JADX WARN: Code duplicated, block: B:103:0x01b9 */
    /* JADX WARN: Code duplicated, block: B:106:0x01c1 */
    /* JADX WARN: Code duplicated, block: B:109:0x01ca */
    /* JADX WARN: Code duplicated, block: B:111:0x01d4 */
    /* JADX WARN: Code duplicated, block: B:114:0x01db */
    /* JADX WARN: Code duplicated, block: B:115:0x01f2 */
    /* JADX WARN: Code duplicated, block: B:117:0x01f6 */
    /* JADX WARN: Code duplicated, block: B:120:0x01fe */
    /* JADX WARN: Code duplicated, block: B:123:0x020a */
    /* JADX WARN: Code duplicated, block: B:126:0x0215 */
    /* JADX WARN: Code duplicated, block: B:129:0x021e */
    /* JADX WARN: Code duplicated, block: B:132:0x0225 */
    /* JADX WARN: Code duplicated, block: B:135:0x0231 */
    /* JADX WARN: Code duplicated, block: B:137:0x0250 */
    /* JADX WARN: Code duplicated, block: B:142:0x00a6 */
    /* JADX WARN: Code duplicated, block: B:145:0x00a1 */
    /* JADX WARN: Code duplicated, block: B:20:0x0057 */
    /* JADX WARN: Code duplicated, block: B:21:0x005d */
    /* JADX WARN: Code duplicated, block: B:24:0x0070 */
    /* JADX WARN: Code duplicated, block: B:25:0x0072 */
    /* JADX WARN: Code duplicated, block: B:26:0x0075 */
    /* JADX WARN: Code duplicated, block: B:29:0x007a */
    /* JADX WARN: Code duplicated, block: B:31:0x0080 */
    /* JADX WARN: Code duplicated, block: B:33:0x0083 */
    /* JADX WARN: Code duplicated, block: B:34:0x0086 */
    /* JADX WARN: Code duplicated, block: B:37:0x008f */
    /* JADX WARN: Code duplicated, block: B:38:0x0091 */
    /* JADX WARN: Code duplicated, block: B:40:0x009f */
    /* JADX WARN: Code duplicated, block: B:57:0x010e */
    /* JADX WARN: Code duplicated, block: B:60:0x0120 */
    /* JADX WARN: Code duplicated, block: B:62:0x0132 */
    /* JADX WARN: Code duplicated, block: B:63:0x0135 */
    /* JADX WARN: Code duplicated, block: B:65:0x0138 */
    /* JADX WARN: Code duplicated, block: B:66:0x013b */
    /* JADX WARN: Code duplicated, block: B:68:0x013f */
    /* JADX WARN: Code duplicated, block: B:69:0x0141 */
    /* JADX WARN: Code duplicated, block: B:85:0x0167 */
    /* JADX WARN: Code duplicated, block: B:87:0x016b */
    /* JADX WARN: Code duplicated, block: B:88:0x016e */
    /* JADX WARN: Code duplicated, block: B:91:0x0178 */
    /* JADX WARN: Code duplicated, block: B:93:0x017e */
    /* JADX WARN: Code duplicated, block: B:95:0x0188 */
    /* JADX WARN: Code duplicated, block: B:99:0x019a */
    /* JADX WARN: Instruction removed from duplicated block: B:102:0x01a3, please report this as an issue */
    public static zzfu zzg(byte[] bArr, int i, int i2) {
        int iZzc;
        int i3;
        boolean zZzh;
        int iZzc2;
        int i4;
        boolean z;
        int i5;
        int i6;
        int i7;
        int i8;
        int iZzb;
        int i9;
        int iZzc3;
        boolean z2;
        boolean zZzh2;
        int i10;
        int i11;
        int i12;
        int i13;
        int iZzc4;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        float f;
        float f2;
        int iZza;
        int iZzb2;
        boolean zZzh3;
        boolean zZzh4;
        int iZza2;
        int iZza3;
        int i19;
        int i20;
        zzfw zzfwVar = new zzfw(bArr, i, i2);
        int iZza4 = zzfwVar.zza(8);
        int iZza5 = zzfwVar.zza(8);
        int iZza6 = zzfwVar.zza(8);
        int iZzc5 = zzfwVar.zzc();
        if (iZza4 == 100 || iZza4 == 110 || iZza4 == 122 || iZza4 == 244 || iZza4 == 44 || iZza4 == 83 || iZza4 == 86 || iZza4 == 118 || iZza4 == 128) {
            iZzc = zzfwVar.zzc();
            if (iZzc == 3) {
                zZzh = zzfwVar.zzh();
                i3 = 3;
            } else {
                i3 = iZzc;
                zZzh = false;
            }
            int iZzc6 = zzfwVar.zzc();
            iZzc2 = zzfwVar.zzc();
            zzfwVar.zze();
            if (zzfwVar.zzh()) {
                if (i3 != 3) {
                    i5 = 8;
                } else {
                    i5 = 12;
                }
                for (i6 = 0; i6 < i5; i6++) {
                    if (!zzfwVar.zzh()) {
                        if (i6 < 6) {
                            i7 = 16;
                        } else {
                            i7 = 64;
                        }
                        iZzb = 8;
                        i9 = 8;
                        for (i8 = 0; i8 < i7; i8++) {
                            if (iZzb != 0) {
                                iZzb = ((i9 + zzfwVar.zzb()) + 256) % 256;
                            }
                            if (iZzb != 0) {
                                i9 = iZzb;
                            }
                        }
                    }
                }
            }
            i4 = iZzc6;
            z = zZzh;
        } else if (iZza4 == 138) {
            iZza4 = 138;
            iZzc = zzfwVar.zzc();
            if (iZzc == 3) {
                zZzh = zzfwVar.zzh();
                i3 = 3;
            } else {
                i3 = iZzc;
                zZzh = false;
            }
            int iZzc7 = zzfwVar.zzc();
            iZzc2 = zzfwVar.zzc();
            zzfwVar.zze();
            if (zzfwVar.zzh()) {
                if (i3 != 3) {
                    i5 = 8;
                } else {
                    i5 = 12;
                }
                while (i6 < i5) {
                    if (!zzfwVar.zzh()) {
                        if (i6 < 6) {
                            i7 = 16;
                        } else {
                            i7 = 64;
                        }
                        iZzb = 8;
                        i9 = 8;
                        while (i8 < i7) {
                            if (iZzb != 0) {
                                iZzb = ((i9 + zzfwVar.zzb()) + 256) % 256;
                            }
                            if (iZzb != 0) {
                                i9 = iZzb;
                            }
                        }
                    }
                }
            }
            i4 = iZzc7;
            z = zZzh;
        } else {
            iZzc = 1;
            i4 = 0;
            z = false;
            iZzc2 = 0;
        }
        int iZzc8 = zzfwVar.zzc() + 4;
        int iZzc9 = zzfwVar.zzc();
        if (iZzc9 != 0) {
            if (iZzc9 == 1) {
                boolean zZzh5 = zzfwVar.zzh();
                zzfwVar.zzb();
                zzfwVar.zzb();
                long jZzc = zzfwVar.zzc();
                for (int i21 = 0; i21 < jZzc; i21++) {
                    zzfwVar.zzc();
                }
                z2 = zZzh5;
                iZzc9 = 1;
                iZzc3 = 0;
            } else {
                iZzc3 = 0;
            }
            int iZzc10 = zzfwVar.zzc();
            zzfwVar.zze();
            int iZzc11 = zzfwVar.zzc() + 1;
            int iZzc12 = zzfwVar.zzc() + 1;
            zZzh2 = zzfwVar.zzh();
            i10 = 2 - (zZzh2 ? 1 : 0);
            if (!zZzh2) {
                zzfwVar.zze();
            }
            zzfwVar.zze();
            i11 = iZzc11 * 16;
            i12 = iZzc12 * i10 * 16;
            if (zzfwVar.zzh()) {
                int iZzc13 = zzfwVar.zzc();
                int iZzc14 = zzfwVar.zzc();
                int iZzc15 = zzfwVar.zzc();
                int iZzc16 = zzfwVar.zzc();
                if (iZzc == 0) {
                    i19 = 1;
                } else {
                    if (iZzc == 3) {
                        i19 = 1;
                    } else {
                        i19 = 2;
                    }
                    if (iZzc == 1) {
                        i20 = 2;
                    } else {
                        i20 = 1;
                    }
                    i10 *= i20;
                }
                i11 -= (iZzc13 + iZzc14) * i19;
                i12 -= (iZzc15 + iZzc16) * i10;
            }
            int i22 = i11;
            int i23 = i12;
            if (iZza4 != 44 || iZza4 == 86 || iZza4 == 100 || iZza4 == 110 || iZza4 == 122) {
                if ((iZza5 & 16) != 0) {
                    i13 = iZza4;
                    iZzc4 = 0;
                } else {
                    i13 = iZza4;
                    iZzc4 = 16;
                }
            } else if (iZza4 == 244) {
                iZza4 = 244;
                if ((iZza5 & 16) != 0) {
                    i13 = iZza4;
                    iZzc4 = 0;
                } else {
                    i13 = iZza4;
                    iZzc4 = 16;
                }
            } else {
                i13 = iZza4;
                iZzc4 = 16;
            }
            i14 = -1;
            if (zzfwVar.zzh()) {
                if (zzfwVar.zzh()) {
                    iZza2 = zzfwVar.zza(8);
                    if (iZza2 == 255) {
                        iZza3 = zzfwVar.zza(16);
                        int iZza7 = zzfwVar.zza(16);
                        if (iZza3 != 0 || iZza7 == 0) {
                            f2 = 1.0f;
                        } else {
                            f2 = iZza3 / iZza7;
                        }
                    } else if (iZza2 < 17) {
                        f2 = zzb[iZza2];
                    } else {
                        zzea.zzf("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iZza2);
                        f2 = 1.0f;
                    }
                } else {
                    f2 = 1.0f;
                }
                if (zzfwVar.zzh()) {
                    zzfwVar.zze();
                }
                if (zzfwVar.zzh()) {
                    zzfwVar.zzf(3);
                    int i24 = true != zzfwVar.zzh() ? 2 : 1;
                    if (zzfwVar.zzh()) {
                        int iZza8 = zzfwVar.zza(8);
                        int iZza9 = zzfwVar.zza(8);
                        zzfwVar.zzf(8);
                        iZza = zzk.zza(iZza8);
                        iZzb2 = zzk.zzb(iZza9);
                    } else {
                        iZza = -1;
                        iZzb2 = -1;
                    }
                    i14 = i24;
                } else {
                    iZza = -1;
                    iZzb2 = -1;
                }
                if (zzfwVar.zzh()) {
                    zzfwVar.zzc();
                    zzfwVar.zzc();
                }
                if (zzfwVar.zzh()) {
                    zzfwVar.zzf(65);
                }
                zZzh3 = zzfwVar.zzh();
                if (zZzh3) {
                    zzo(zzfwVar);
                }
                zZzh4 = zzfwVar.zzh();
                if (zZzh4) {
                    zzo(zzfwVar);
                }
                if (zZzh3 || zZzh4) {
                    zzfwVar.zze();
                }
                zzfwVar.zze();
                if (zzfwVar.zzh()) {
                    zzfwVar.zze();
                    zzfwVar.zzc();
                    zzfwVar.zzc();
                    zzfwVar.zzc();
                    zzfwVar.zzc();
                    iZzc4 = zzfwVar.zzc();
                    zzfwVar.zzc();
                }
                i15 = iZzc4;
                i16 = iZza;
                i18 = iZzb2;
                i17 = i14;
                f = f2;
            } else {
                i15 = iZzc4;
                i16 = -1;
                i17 = -1;
                i18 = -1;
                f = 1.0f;
            }
            return new zzfu(i13, iZza5, iZza6, iZzc5, iZzc10, i22, i23, f, i4, iZzc2, z, zZzh2, iZzc8, iZzc9, iZzc3, z2, i16, i17, i18, i15);
        }
        iZzc3 = zzfwVar.zzc() + 4;
        z2 = false;
        int iZzc17 = zzfwVar.zzc();
        zzfwVar.zze();
        int iZzc18 = zzfwVar.zzc() + 1;
        int iZzc19 = zzfwVar.zzc() + 1;
        zZzh2 = zzfwVar.zzh();
        i10 = 2 - (zZzh2 ? 1 : 0);
        if (!zZzh2) {
            zzfwVar.zze();
        }
        zzfwVar.zze();
        i11 = iZzc18 * 16;
        i12 = iZzc19 * i10 * 16;
        if (zzfwVar.zzh()) {
            int iZzc110 = zzfwVar.zzc();
            int iZzc111 = zzfwVar.zzc();
            int iZzc112 = zzfwVar.zzc();
            int iZzc113 = zzfwVar.zzc();
            if (iZzc == 0) {
                i19 = 1;
            } else {
                if (iZzc == 3) {
                    i19 = 1;
                } else {
                    i19 = 2;
                }
                if (iZzc == 1) {
                    i20 = 2;
                } else {
                    i20 = 1;
                }
                i10 *= i20;
            }
            i11 -= (iZzc110 + iZzc111) * i19;
            i12 -= (iZzc112 + iZzc113) * i10;
        }
        int i25 = i11;
        int i26 = i12;
        if (iZza4 != 44) {
            if ((iZza5 & 16) != 0) {
                i13 = iZza4;
                iZzc4 = 0;
            } else {
                i13 = iZza4;
                iZzc4 = 16;
            }
        } else if ((iZza5 & 16) != 0) {
            i13 = iZza4;
            iZzc4 = 0;
        } else {
            i13 = iZza4;
            iZzc4 = 16;
        }
        i14 = -1;
        if (zzfwVar.zzh()) {
            if (zzfwVar.zzh()) {
                f2 = 1.0f;
            } else {
                iZza2 = zzfwVar.zza(8);
                if (iZza2 == 255) {
                    iZza3 = zzfwVar.zza(16);
                    int iZza10 = zzfwVar.zza(16);
                    if (iZza3 != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 1.0f;
                    }
                } else if (iZza2 < 17) {
                    f2 = zzb[iZza2];
                } else {
                    zzea.zzf("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iZza2);
                    f2 = 1.0f;
                }
            }
            if (zzfwVar.zzh()) {
                zzfwVar.zze();
            }
            if (zzfwVar.zzh()) {
                zzfwVar.zzf(3);
                if (true != zzfwVar.zzh()) {
                }
                if (zzfwVar.zzh()) {
                    int iZza11 = zzfwVar.zza(8);
                    int iZza12 = zzfwVar.zza(8);
                    zzfwVar.zzf(8);
                    iZza = zzk.zza(iZza11);
                    iZzb2 = zzk.zzb(iZza12);
                } else {
                    iZza = -1;
                    iZzb2 = -1;
                }
                i14 = i24;
            } else {
                iZza = -1;
                iZzb2 = -1;
            }
            if (zzfwVar.zzh()) {
                zzfwVar.zzc();
                zzfwVar.zzc();
            }
            if (zzfwVar.zzh()) {
                zzfwVar.zzf(65);
            }
            zZzh3 = zzfwVar.zzh();
            if (zZzh3) {
                zzo(zzfwVar);
            }
            zZzh4 = zzfwVar.zzh();
            if (zZzh4) {
                zzo(zzfwVar);
            }
            if (zZzh3) {
                zzfwVar.zze();
            } else {
                zzfwVar.zze();
            }
            zzfwVar.zze();
            if (zzfwVar.zzh()) {
                zzfwVar.zze();
                zzfwVar.zzc();
                zzfwVar.zzc();
                zzfwVar.zzc();
                zzfwVar.zzc();
                iZzc4 = zzfwVar.zzc();
                zzfwVar.zzc();
            }
            i15 = iZzc4;
            i16 = iZza;
            i18 = iZzb2;
            i17 = i14;
            f = f2;
        } else {
            i15 = iZzc4;
            i16 = -1;
            i17 = -1;
            i18 = -1;
            f = 1.0f;
        }
        return new zzfu(i13, iZza5, iZza6, iZzc5, iZzc17, i25, i26, f, i4, iZzc2, z, zZzh2, iZzc8, iZzc9, iZzc3, z2, i16, i17, i18, i15);
    }

    public static boolean zzj(byte[] bArr, int i, int i2, zzz zzzVar) {
        int i3;
        String str = zzzVar.zzo;
        if (Objects.equals(str, "video/avc")) {
            byte b = bArr[4];
            if (((b & 96) >> 5) == 0 && ((i3 = b & 31) == 1 || i3 == 9 || i3 == 14)) {
                return false;
            }
        } else if (Objects.equals(str, "video/hevc")) {
            zzfj zzfjVarZzm = zzm(new zzfw(bArr, 4, i2 + 4));
            int i4 = zzfjVarZzm.zza;
            if (i4 == 35) {
                return false;
            }
            if (i4 <= 14 && i4 % 2 == 0 && zzfjVarZzm.zzc == zzzVar.zzF - 1) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005c */
    /* JADX WARN: Code duplicated, block: B:23:0x0062 */
    /* JADX WARN: Code duplicated, block: B:26:0x006a */
    /* JADX WARN: Code duplicated, block: B:30:0x0074 */
    /* JADX WARN: Code duplicated, block: B:39:0x006c */
    private static zzfk zzn(zzfw zzfwVar, boolean z, int i, @Nullable zzfk zzfkVar) {
        int[] iArr;
        int i2;
        boolean z2;
        int i3;
        int i4;
        boolean zZzh;
        int iZza;
        int i5;
        int i6;
        int[] iArr2 = new int[6];
        if (!z) {
            if (zzfkVar != null) {
                int i7 = zzfkVar.zza;
                zZzh = zzfkVar.zzb;
                iZza = zzfkVar.zzc;
                i5 = zzfkVar.zzd;
                iArr2 = zzfkVar.zze;
                i2 = i7;
            } else {
                iArr = iArr2;
                i2 = 0;
                z2 = false;
                i3 = 0;
                i4 = 0;
            }
            int iZza2 = zzfwVar.zza(8);
            i6 = 0;
            for (int i8 = 0; i8 < i; i8++) {
                if (zzfwVar.zzh()) {
                    i6 += 88;
                }
                if (zzfwVar.zzh()) {
                    i6 += 8;
                }
            }
            zzfwVar.zzf(i6);
            if (i > 0) {
                int i9 = 8 - i;
                zzfwVar.zzf(i9 + i9);
            }
            return new zzfk(i2, z2, i3, i4, iArr, iZza2);
        }
        int iZza3 = zzfwVar.zza(2);
        zZzh = zzfwVar.zzh();
        iZza = zzfwVar.zza(5);
        i5 = 0;
        for (int i10 = 0; i10 < 32; i10++) {
            if (zzfwVar.zzh()) {
                i5 |= 1 << i10;
            }
        }
        for (int i11 = 0; i11 < 6; i11++) {
            iArr2[i11] = zzfwVar.zza(8);
        }
        i2 = iZza3;
        iArr = iArr2;
        z2 = zZzh;
        i3 = iZza;
        i4 = i5;
        int iZza4 = zzfwVar.zza(8);
        i6 = 0;
        while (i8 < i) {
            if (zzfwVar.zzh()) {
                i6 += 88;
            }
            if (zzfwVar.zzh()) {
                i6 += 8;
            }
        }
        zzfwVar.zzf(i6);
        if (i > 0) {
            int i12 = 8 - i;
            zzfwVar.zzf(i12 + i12);
        }
        return new zzfk(i2, z2, i3, i4, iArr, iZza4);
    }

    private static zzfj zzm(zzfw zzfwVar) {
        zzfwVar.zze();
        return new zzfj(zzfwVar.zza(6), zzfwVar.zza(6), zzfwVar.zza(3) - 1);
    }

    private static void zzo(zzfw zzfwVar) {
        int iZzc = zzfwVar.zzc() + 1;
        zzfwVar.zzf(8);
        for (int i = 0; i < iZzc; i++) {
            zzfwVar.zzc();
            zzfwVar.zzc();
            zzfwVar.zze();
        }
        zzfwVar.zzf(20);
    }
}
