package com.ironsource.adqualitysdk.sdk.i;

import com.google.protobuf.ByteString;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class ic {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f207 = 1;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f208;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static /* synthetic */ boolean f209;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static final byte[] f210;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static final byte[] f211;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f212;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f213;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m190() {
        f212 = (char) 6;
        f213 = new char[]{'i', 'n', 'v', 'a', 'l', 'd', ' ', 'p', 'g', 'b', 'y', 't', 'e', '\'', '=', 'o', 'f', 's', 'c', 'u', 'h', 'r', 'B', '6', '4', ':', '(', 'm', ')', 'j', 'k', 'q', 'w', 'x', 'z', '{'};
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static byte[] m192(byte[] bArr, int i, int i2, byte[] bArr2) {
        int i3;
        byte[] bArr3;
        int i4;
        int i5 = f208 + 119;
        f207 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i6 = 0;
        if ((i5 % 2 == 0 ? 'B' : '3') != '3') {
            int i7 = ((i2 - 2) - 3) % 3;
            i3 = i2 / 2;
            bArr3 = new byte[i7 - (i7 % Integer.MAX_VALUE)];
            i4 = 1;
        } else {
            int i8 = ((i2 + 2) / 3) << 2;
            i3 = i2 - 2;
            bArr3 = new byte[i8 + (i8 / Integer.MAX_VALUE)];
            i4 = 0;
        }
        int i9 = 0;
        while (true) {
            if (i4 >= i3) {
                break;
            }
            int i10 = ((bArr[i4] << 24) >>> 8) | ((bArr[i4 + 1] << 24) >>> 16) | ((bArr[i4 + 2] << 24) >>> 24);
            bArr3[i6] = bArr2[i10 >>> 18];
            int i11 = i6 + 1;
            bArr3[i11] = bArr2[(i10 >>> 12) & 63];
            bArr3[i6 + 2] = bArr2[(i10 >>> 6) & 63];
            bArr3[i6 + 3] = bArr2[i10 & 63];
            i9 += 4;
            if ((i9 == Integer.MAX_VALUE ? (char) 28 : '\\') != '\\') {
                int i12 = f207 + 21;
                int i13 = i12 % ByteString.CONCATENATE_BY_COPY_SIZE;
                f208 = i13;
                int i14 = i12 % 2;
                bArr3[i6 + 4] = 10;
                int i15 = i13 + 125;
                f207 = i15 % ByteString.CONCATENATE_BY_COPY_SIZE;
                int i16 = i15 % 2;
                i9 = 0;
                i6 = i11;
            }
            i4 += 3;
            i6 += 4;
        }
        if (i4 < i2) {
            m196(bArr, i4, i2 - i4, bArr3, i6, bArr2);
            if (i9 + 4 == Integer.MAX_VALUE) {
                bArr3[i6 + 4] = 10;
                i6++;
            }
            i6 += 4;
            int i17 = f207 + 95;
            f208 = i17 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i18 = i17 % 2;
        }
        if (f209 || i6 == bArr3.length) {
            return bArr3;
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static byte[] m196(byte[] bArr, int i, int i2, byte[] bArr2, int i3, byte[] bArr3) {
        int i4;
        int i5;
        int i6 = f208;
        int i7 = i6 + 51;
        f207 = i7 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i8 = i7 % 2;
        int i9 = 0;
        if ((i2 > 0 ? '=' : (char) 16) != 16) {
            int i10 = i6 + 81;
            f207 = i10 % ByteString.CONCATENATE_BY_COPY_SIZE;
            i4 = i10 % 2 == 0 ? (bArr[i] / 49) >> 15 : (bArr[i] << 24) >>> 8;
        } else {
            i4 = 0;
        }
        if (i2 > 1) {
            i5 = (bArr[i + 1] << 24) >>> 16;
        } else {
            int i11 = f207 + 83;
            f208 = i11 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i12 = i11 % 2;
            i5 = 0;
        }
        int i13 = i4 | i5;
        if (i2 > 2) {
            int i14 = f208 + 93;
            f207 = i14 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i15 = i14 % 2;
            i9 = (bArr[i + 2] << 24) >>> 24;
        }
        int i16 = i13 | i9;
        if (i2 == 1) {
            bArr2[i3] = bArr3[i16 >>> 18];
            bArr2[i3 + 1] = bArr3[(i16 >>> 12) & 63];
            bArr2[i3 + 2] = 61;
            bArr2[i3 + 3] = 61;
            return bArr2;
        }
        if (i2 == 2) {
            bArr2[i3] = bArr3[i16 >>> 18];
            bArr2[i3 + 1] = bArr3[(i16 >>> 12) & 63];
            bArr2[i3 + 2] = bArr3[(i16 >>> 6) & 63];
            bArr2[i3 + 3] = 61;
            return bArr2;
        }
        if (i2 != 3) {
            return bArr2;
        }
        bArr2[i3] = bArr3[i16 >>> 18];
        bArr2[i3 + 1] = bArr3[(i16 >>> 12) & 63];
        bArr2[i3 + 2] = bArr3[(i16 >>> 6) & 63];
        bArr2[i3 + 3] = bArr3[i16 & 63];
        return bArr2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m197(byte[] bArr) {
        int i = f208 + 19;
        f207 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        String strM194 = m194(bArr, bArr.length, f210);
        int i3 = f208 + 29;
        f207 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i3 % 2 == 0 ? 'S' : (char) 14) != 'S') {
            return strM194;
        }
        int i4 = 75 / 0;
        return strM194;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m189(byte b, String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (i.ﻏ) {
            char[] cArr2 = f213;
            char c = f212;
            char[] cArr3 = new char[i];
            if (i % 2 != 0) {
                i--;
                cArr3[i] = (char) (cArr[i] - b);
            }
            if (i > 1) {
                i.ﾒ = 0;
                while (true) {
                    int i2 = i.ﾒ;
                    if (i2 >= i) {
                        break;
                    }
                    i.ﾇ = cArr[i2];
                    i.ﻛ = cArr[i.ﾒ + 1];
                    if (i.ﾇ == i.ﻛ) {
                        cArr3[i.ﾒ] = (char) (i.ﾇ - b);
                        cArr3[i.ﾒ + 1] = (char) (i.ﻛ - b);
                    } else {
                        i.ｋ = i.ﾇ / c;
                        i.ﱟ = i.ﾇ % c;
                        i.ﻐ = i.ﻛ / c;
                        i.ﮐ = i.ﻛ % c;
                        if (i.ﱟ == i.ﮐ) {
                            i.ｋ = ((i.ｋ + c) - 1) % c;
                            i.ﻐ = ((i.ﻐ + c) - 1) % c;
                            int i3 = (i.ｋ * c) + i.ﱟ;
                            int i4 = (i.ﻐ * c) + i.ﮐ;
                            int i5 = i.ﾒ;
                            cArr3[i5] = cArr2[i3];
                            cArr3[i5 + 1] = cArr2[i4];
                        } else if (i.ｋ == i.ﻐ) {
                            i.ﱟ = ((i.ﱟ + c) - 1) % c;
                            i.ﮐ = ((i.ﮐ + c) - 1) % c;
                            int i6 = (i.ｋ * c) + i.ﱟ;
                            int i7 = (i.ﻐ * c) + i.ﮐ;
                            int i8 = i.ﾒ;
                            cArr3[i8] = cArr2[i6];
                            cArr3[i8 + 1] = cArr2[i7];
                        } else {
                            int i9 = (i.ｋ * c) + i.ﮐ;
                            int i10 = (i.ﻐ * c) + i.ﱟ;
                            int i11 = i.ﾒ;
                            cArr3[i11] = cArr2[i9];
                            cArr3[i11 + 1] = cArr2[i10];
                        }
                    }
                    i.ﾒ += 2;
                }
            }
            str2 = new String(cArr3);
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static byte[] m198(byte[] bArr, int i) throws ie {
        int i2 = f207 + 51;
        f208 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        return (i2 % 2 != 0 ? '\"' : (char) 23) != 23 ? m195(bArr, 0, i, f211) : m195(bArr, 0, i, f211);
    }

    static {
        m190();
        f209 = true;
        f210 = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
        f211 = new byte[]{-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, -9, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9};
        int i = f207 + 31;
        f208 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
    }

    private ic() {
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m194(byte[] bArr, int i, byte[] bArr2) {
        byte[] bArrM192 = m192(bArr, 0, i, bArr2);
        String str = new String(bArrM192, 0, bArrM192.length);
        int i2 = f208 + 29;
        f207 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (!(i2 % 2 == 0)) {
            return str;
        }
        int i3 = 86 / 0;
        return str;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static byte[] m191(String str) throws ie {
        int i = f207 + 47;
        f208 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        byte[] bytes = str.getBytes();
        byte[] bArrM198 = m198(bytes, bytes.length);
        int i3 = f207 + 95;
        f208 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (!(i3 % 2 != 0)) {
            return bArrM198;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int m193(byte[] bArr, byte[] bArr2, int i, byte[] bArr3) {
        byte b = bArr[2];
        if ((b == 61 ? 'R' : '6') != '6') {
            int i2 = f208 + 23;
            int i3 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
            f207 = i3;
            int i4 = i2 % 2;
            bArr2[i] = (byte) ((((bArr3[bArr[1]] << 24) >>> 12) | ((bArr3[bArr[0]] << 24) >>> 6)) >>> 16);
            int i5 = i3 + 47;
            f208 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i6 = i5 % 2;
            return 1;
        }
        byte b2 = bArr[3];
        if ((b2 == 61 ? (char) 3 : '0') != 3) {
            int i7 = ((bArr3[bArr[1]] << 24) >>> 12) | ((bArr3[bArr[0]] << 24) >>> 6) | ((bArr3[b] << 24) >>> 18) | ((bArr3[b2] << 24) >>> 24);
            bArr2[i] = (byte) (i7 >> 16);
            bArr2[i + 1] = (byte) (i7 >> 8);
            bArr2[i + 2] = (byte) i7;
            return 3;
        }
        int i8 = ((bArr3[bArr[1]] << 24) >>> 12) | ((bArr3[bArr[0]] << 24) >>> 6) | ((bArr3[b] << 24) >>> 18);
        bArr2[i] = (byte) (i8 >>> 16);
        bArr2[i + 1] = (byte) (i8 >>> 8);
        return 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x006d, code lost:
    
        if (r11 <= 1) goto L32;
     */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static byte[] m195(byte[] r16, int r17, int r18, byte[] r19) throws com.ironsource.adqualitysdk.sdk.i.ie {
        /*
            Method dump skipped, instruction units count: 482
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ic.m195(byte[], int, int, byte[]):byte[]");
    }
}
