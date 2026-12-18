package com.mbridge.msdk.foundation.tools;

import android.graphics.Bitmap;
import java.lang.reflect.Array;

/* JADX INFO: compiled from: FastBlurUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class y {
    public static Bitmap a(Bitmap bitmap, int i, boolean z) {
        int i2 = i;
        Bitmap bitmapCopy = z ? bitmap : bitmap.copy(bitmap.getConfig(), true);
        if (i2 < 1) {
            return null;
        }
        int width = bitmapCopy.getWidth();
        int height = bitmapCopy.getHeight();
        int i3 = width * height;
        int[] iArr = new int[i3];
        bitmapCopy.getPixels(iArr, 0, width, 0, 0, width, height);
        int i4 = width - 1;
        int i5 = height - 1;
        int i6 = i2 + i2 + 1;
        int[] iArr2 = new int[i3];
        int[] iArr3 = new int[i3];
        int[] iArr4 = new int[i3];
        int[] iArr5 = new int[Math.max(width, height)];
        int i7 = (i6 + 1) >> 1;
        int i8 = i7 * i7;
        int i9 = i8 * 256;
        int[] iArr6 = new int[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            iArr6[i10] = i10 / i8;
        }
        int[][] iArr7 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i6, 3);
        int i11 = i2 + 1;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i12 < height) {
            Bitmap bitmap2 = bitmapCopy;
            int i15 = height;
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            int i24 = -i2;
            int i25 = 0;
            while (i24 <= i2) {
                int i26 = i5;
                int[] iArr8 = iArr5;
                int i27 = iArr[i13 + Math.min(i4, Math.max(i24, 0))];
                int[] iArr9 = iArr7[i24 + i2];
                iArr9[0] = (i27 & 16711680) >> 16;
                iArr9[1] = (i27 & 65280) >> 8;
                iArr9[2] = i27 & 255;
                int iAbs = i11 - Math.abs(i24);
                int i28 = iArr9[0];
                i17 += i28 * iAbs;
                int i29 = iArr9[1];
                i16 += i29 * iAbs;
                int i30 = iArr9[2];
                i25 += iAbs * i30;
                if (i24 > 0) {
                    i21 += i28;
                    i22 += i29;
                    i23 += i30;
                } else {
                    i20 += i28;
                    i19 += i29;
                    i18 += i30;
                }
                i24++;
                i5 = i26;
                iArr5 = iArr8;
            }
            int i31 = i5;
            int[] iArr10 = iArr5;
            int i32 = i2;
            int i33 = i25;
            int i34 = 0;
            while (i34 < width) {
                iArr2[i13] = iArr6[i17];
                iArr3[i13] = iArr6[i16];
                iArr4[i13] = iArr6[i33];
                int i35 = i17 - i20;
                int i36 = i16 - i19;
                int i37 = i33 - i18;
                int[] iArr11 = iArr7[((i32 - i2) + i6) % i6];
                int i38 = i20 - iArr11[0];
                int i39 = i19 - iArr11[1];
                int i40 = i18 - iArr11[2];
                if (i12 == 0) {
                    iArr10[i34] = Math.min(i34 + i2 + 1, i4);
                }
                int i41 = iArr[i14 + iArr10[i34]];
                int i42 = (i41 & 16711680) >> 16;
                iArr11[0] = i42;
                int i43 = (i41 & 65280) >> 8;
                iArr11[1] = i43;
                int i44 = i41 & 255;
                iArr11[2] = i44;
                int i45 = i21 + i42;
                int i46 = i22 + i43;
                int i47 = i23 + i44;
                i17 = i35 + i45;
                i16 = i36 + i46;
                i33 = i37 + i47;
                i32 = (i32 + 1) % i6;
                int[] iArr12 = iArr7[i32 % i6];
                int i48 = iArr12[0];
                i20 = i38 + i48;
                int i49 = iArr12[1];
                i19 = i39 + i49;
                int i50 = iArr12[2];
                i18 = i40 + i50;
                i21 = i45 - i48;
                i22 = i46 - i49;
                i23 = i47 - i50;
                i13++;
                i34++;
                iArr6 = iArr6;
            }
            i14 += width;
            i12++;
            bitmapCopy = bitmap2;
            height = i15;
            i5 = i31;
            iArr5 = iArr10;
        }
        Bitmap bitmap3 = bitmapCopy;
        int i51 = i5;
        int[] iArr13 = iArr5;
        int i52 = height;
        int[] iArr14 = iArr6;
        int i53 = 0;
        while (i53 < width) {
            int i54 = -i2;
            int i55 = i6;
            int[] iArr15 = iArr;
            int i56 = 0;
            int i57 = 0;
            int i58 = 0;
            int i59 = 0;
            int i60 = 0;
            int i61 = 0;
            int i62 = 0;
            int i63 = i54;
            int i64 = i54 * width;
            int i65 = 0;
            int i66 = 0;
            while (i63 <= i2) {
                int i67 = width;
                int iMax = Math.max(0, i64) + i53;
                int[] iArr16 = iArr7[i63 + i2];
                iArr16[0] = iArr2[iMax];
                iArr16[1] = iArr3[iMax];
                iArr16[2] = iArr4[iMax];
                int iAbs2 = i11 - Math.abs(i63);
                i56 += iArr2[iMax] * iAbs2;
                i66 += iArr3[iMax] * iAbs2;
                i65 += iArr4[iMax] * iAbs2;
                if (i63 > 0) {
                    i60 += iArr16[0];
                    i61 += iArr16[1];
                    i62 += iArr16[2];
                } else {
                    i59 += iArr16[0];
                    i58 += iArr16[1];
                    i57 += iArr16[2];
                }
                int i68 = i51;
                if (i63 < i68) {
                    i64 += i67;
                }
                i63++;
                i51 = i68;
                width = i67;
            }
            int i69 = width;
            int i70 = i51;
            int i71 = i2;
            int i72 = i53;
            int i73 = i66;
            int i74 = i52;
            int i75 = i65;
            int i76 = 0;
            while (i76 < i74) {
                iArr15[i72] = (iArr15[i72] & (-16777216)) | (iArr14[i56] << 16) | (iArr14[i73] << 8) | iArr14[i75];
                int i77 = i56 - i59;
                int i78 = i73 - i58;
                int i79 = i75 - i57;
                int[] iArr17 = iArr7[((i71 - i2) + i55) % i55];
                int i80 = i59 - iArr17[0];
                int i81 = i58 - iArr17[1];
                int i82 = i57 - iArr17[2];
                if (i53 == 0) {
                    iArr13[i76] = Math.min(i76 + i11, i70) * i69;
                }
                int i83 = iArr13[i76] + i53;
                int i84 = iArr2[i83];
                iArr17[0] = i84;
                int i85 = iArr3[i83];
                iArr17[1] = i85;
                int i86 = iArr4[i83];
                iArr17[2] = i86;
                int i87 = i60 + i84;
                int i88 = i61 + i85;
                int i89 = i62 + i86;
                i56 = i77 + i87;
                i73 = i78 + i88;
                i75 = i79 + i89;
                i71 = (i71 + 1) % i55;
                int[] iArr18 = iArr7[i71];
                int i90 = iArr18[0];
                i59 = i80 + i90;
                int i91 = iArr18[1];
                i58 = i81 + i91;
                int i92 = iArr18[2];
                i57 = i82 + i92;
                i60 = i87 - i90;
                i61 = i88 - i91;
                i62 = i89 - i92;
                i72 += i69;
                i76++;
                i2 = i;
            }
            i53++;
            i2 = i;
            i51 = i70;
            i52 = i74;
            i6 = i55;
            iArr = iArr15;
            width = i69;
        }
        int i93 = width;
        bitmap3.setPixels(iArr, 0, i93, 0, 0, i93, i52);
        return bitmap3;
    }

    public static Bitmap a(Bitmap bitmap, int i) {
        if (i <= 0) {
            i = 10;
        }
        return a(Bitmap.createScaledBitmap(bitmap, bitmap.getWidth() / i, bitmap.getHeight() / i, false), 8, true);
    }
}
