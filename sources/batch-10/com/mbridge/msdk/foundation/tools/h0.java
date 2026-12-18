package com.mbridge.msdk.foundation.tools;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: SameBase64Decoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class h0 {
    public static final char[] a;
    public static final int[] b;

    static {
        char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        a = charArray;
        int[] iArr = new int[256];
        b = iArr;
        Arrays.fill(iArr, -1);
        int length = charArray.length;
        for (int i = 0; i < length; i++) {
            b[a[i]] = i;
        }
        b[61] = 0;
    }

    public static String a(String str) {
        byte[] bArrB = b(str);
        if (bArrB != null && bArrB.length != 0) {
            return new String(bArrB, StandardCharsets.UTF_8);
        }
        return "";
    }

    public static byte[] b(String str) {
        int i;
        int i2;
        int i3;
        int length = str.length();
        int i4 = 0;
        if (length == 0) {
            return new byte[0];
        }
        int i5 = length - 1;
        int i6 = 0;
        while (i6 < i5 && b[str.charAt(i6) & 255] < 0) {
            i6++;
        }
        while (i5 > 0 && b[str.charAt(i5) & 255] < 0) {
            i5--;
        }
        if (str.charAt(i5) == '=') {
            if (str.charAt(i5 - 1) == '=') {
                i = 2;
            } else {
                i = 1;
            }
        } else {
            i = 0;
        }
        int i7 = (i5 - i6) + 1;
        if (length > 76) {
            if (str.charAt(76) == '\r') {
                i3 = i7 / 78;
            } else {
                i3 = 0;
            }
            i2 = i3 << 1;
        } else {
            i2 = 0;
        }
        int i8 = (((i7 - i2) * 6) >> 3) - i;
        byte[] bArr = new byte[i8];
        int i9 = (i8 / 3) * 3;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i9) {
            int[] iArr = b;
            int i12 = i6 + 1;
            int i13 = i12 + 1;
            int i14 = (iArr[str.charAt(i6)] << 18) | (iArr[str.charAt(i12)] << 12);
            int i15 = i13 + 1;
            int i16 = i14 | (iArr[str.charAt(i13)] << 6);
            int i17 = i15 + 1;
            int i18 = i16 | iArr[str.charAt(i15)];
            int i19 = i10 + 1;
            bArr[i10] = (byte) (i18 >> 16);
            int i20 = i19 + 1;
            bArr[i19] = (byte) (i18 >> 8);
            i10 = i20 + 1;
            bArr[i20] = (byte) i18;
            if (i2 > 0 && (i11 = i11 + 1) == 19) {
                i6 = i17 + 2;
                i11 = 0;
            } else {
                i6 = i17;
            }
        }
        if (i10 < i8) {
            int i21 = 0;
            while (i6 <= i5 - i) {
                i4 |= b[str.charAt(i6)] << (18 - (i21 * 6));
                i21++;
                i6++;
            }
            int i22 = 16;
            while (i10 < i8) {
                bArr[i10] = (byte) (i4 >> i22);
                i22 -= 8;
                i10++;
            }
        }
        return bArr;
    }
}
