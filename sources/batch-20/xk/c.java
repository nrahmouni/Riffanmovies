package xk;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: UnixCrypt.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class c {
    public static final byte[] a = {58, 50, 42, 34, 26, 18, 10, 2, 60, 52, 44, 36, 28, 20, 12, 4, 62, 54, 46, 38, 30, 22, 14, 6, 64, 56, 48, 40, 32, 24, 16, 8, 57, 49, 41, 33, 25, 17, 9, 1, 59, 51, 43, 35, 27, 19, 11, 3, 61, 53, 45, 37, 29, 21, 13, 5, 63, 55, 47, 39, 31, 23, 15, 7};
    public static final byte[] b = {32, 1, 2, 3, 4, 5, 4, 5, 6, 7, 8, 9, 8, 9, 10, 11, 12, 13, 12, 13, 14, 15, 16, 17, 16, 17, 18, 19, 20, 21, 20, 21, 22, 23, 24, 25, 24, 25, 26, 27, 28, 29, 28, 29, 30, 31, 32, 1};
    public static final byte[] c = {57, 49, 41, 33, 25, 17, 9, 1, 58, 50, 42, 34, 26, 18, 10, 2, 59, 51, 43, 35, 27, 19, 11, 3, 60, 52, 44, 36, 63, 55, 47, 39, 31, 23, 15, 7, 62, 54, 46, 38, 30, 22, 14, 6, 61, 53, 45, 37, 29, 21, 13, 5, 28, 20, 12, 4};
    public static final byte[] d = {1, 1, 2, 2, 2, 2, 2, 2, 1, 2, 2, 2, 2, 2, 2, 1};
    public static final byte[] e = {9, 18, 14, 17, 11, 24, 1, 5, 22, 25, 3, 28, 15, 6, 21, 10, 35, 38, 23, 19, 12, 4, 26, 8, 43, 54, 16, 7, 27, 20, 13, 2, 0, 0, 41, 52, 31, 37, 47, 55, 0, 0, 30, 40, 51, 45, 33, 48, 0, 0, 44, 49, 39, 56, 34, 53, 0, 0, 46, 42, 50, 36, 29, 32};
    public static final byte[][] f = {new byte[]{14, 4, 13, 1, 2, 15, 11, 8, 3, 10, 6, 12, 5, 9, 0, 7, 0, 15, 7, 4, 14, 2, 13, 1, 10, 6, 12, 11, 9, 5, 3, 8, 4, 1, 14, 8, 13, 6, 2, 11, 15, 12, 9, 7, 3, 10, 5, 0, 15, 12, 8, 2, 4, 9, 1, 7, 5, 11, 3, 14, 10, 0, 6, 13}, new byte[]{15, 1, 8, 14, 6, 11, 3, 4, 9, 7, 2, 13, 12, 0, 5, 10, 3, 13, 4, 7, 15, 2, 8, 14, 12, 0, 1, 10, 6, 9, 11, 5, 0, 14, 7, 11, 10, 4, 13, 1, 5, 8, 12, 6, 9, 3, 2, 15, 13, 8, 10, 1, 3, 15, 4, 2, 11, 6, 7, 12, 0, 5, 14, 9}, new byte[]{10, 0, 9, 14, 6, 3, 15, 5, 1, 13, 12, 7, 11, 4, 2, 8, 13, 7, 0, 9, 3, 4, 6, 10, 2, 8, 5, 14, 12, 11, 15, 1, 13, 6, 4, 9, 8, 15, 3, 0, 11, 1, 2, 12, 5, 10, 14, 7, 1, 10, 13, 0, 6, 9, 8, 7, 4, 15, 14, 3, 11, 5, 2, 12}, new byte[]{7, 13, 14, 3, 0, 6, 9, 10, 1, 2, 8, 5, 11, 12, 4, 15, 13, 8, 11, 5, 6, 15, 0, 3, 4, 7, 2, 12, 1, 10, 14, 9, 10, 6, 9, 0, 12, 11, 7, 13, 15, 1, 3, 14, 5, 2, 8, 4, 3, 15, 0, 6, 10, 1, 13, 8, 9, 4, 5, 11, 12, 7, 2, 14}, new byte[]{2, 12, 4, 1, 7, 10, 11, 6, 8, 5, 3, 15, 13, 0, 14, 9, 14, 11, 2, 12, 4, 7, 13, 1, 5, 0, 15, 10, 3, 9, 8, 6, 4, 2, 1, 11, 10, 13, 7, 8, 15, 9, 12, 5, 6, 3, 0, 14, 11, 8, 12, 7, 1, 14, 2, 13, 6, 15, 0, 9, 10, 4, 5, 3}, new byte[]{12, 1, 10, 15, 9, 2, 6, 8, 0, 13, 3, 4, 14, 7, 5, 11, 10, 15, 4, 2, 7, 12, 9, 5, 6, 1, 13, 14, 0, 11, 3, 8, 9, 14, 15, 5, 2, 8, 12, 3, 7, 0, 4, 10, 1, 13, 11, 6, 4, 3, 2, 12, 9, 5, 15, 10, 11, 14, 1, 7, 6, 0, 8, 13}, new byte[]{4, 11, 2, 14, 15, 0, 8, 13, 3, 12, 9, 7, 5, 10, 6, 1, 13, 0, 11, 7, 4, 9, 1, 10, 14, 3, 5, 12, 2, 15, 8, 6, 1, 4, 11, 13, 12, 3, 7, 14, 10, 15, 6, 8, 0, 5, 9, 2, 6, 11, 13, 8, 1, 4, 10, 7, 9, 5, 0, 15, 14, 2, 3, 12}, new byte[]{13, 2, 8, 4, 6, 15, 11, 1, 10, 9, 3, 14, 5, 0, 12, 7, 1, 15, 13, 8, 10, 3, 7, 4, 12, 5, 6, 11, 0, 14, 9, 2, 7, 11, 4, 1, 9, 12, 14, 2, 0, 6, 10, 13, 15, 3, 5, 8, 2, 1, 14, 7, 4, 10, 8, 13, 15, 12, 9, 0, 3, 5, 6, 11}};
    public static final byte[] g = {16, 7, 20, 21, 29, 12, 28, 17, 1, 15, 23, 26, 5, 18, 31, 10, 2, 8, 24, 14, 32, 27, 3, 9, 19, 13, 30, 6, 22, 11, 4, 25};
    public static final byte[] h = {1, 2, 3, 4, 17, 18, 19, 20, 5, 6, 7, 8, 21, 22, 23, 24, 9, 10, 11, 12, 25, 26, 27, 28, 13, 14, 15, 16, 29, 30, 31, 32, 33, 34, 35, 36, 49, 50, 51, 52, 37, 38, 39, 40, 53, 54, 55, 56, 41, 42, 43, 44, 57, 58, 59, 60, 45, 46, 47, 48, 61, 62, 63, 64};
    public static final byte[] i = {46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122};
    public static final byte[] j = new byte[128];
    public static final long[][] k;
    public static final long[][][] l;
    public static final long[][] m;
    public static final long[][] n;
    public static final long[][] o;

    public static void d(long[][] jArr, byte[] bArr, int i2) {
        for (int i3 = 0; i3 < i2 * 8; i3++) {
            int i4 = bArr[i3] - 1;
            if (i4 >= 0) {
                int i5 = i4 >> 2;
                int i6 = 1 << (i4 & 3);
                for (int i7 = 0; i7 < 16; i7++) {
                    int i8 = (i3 & 7) + ((7 - (i3 >> 3)) << 3);
                    if ((i7 & i6) != 0) {
                        long[] jArr2 = jArr[i5];
                        jArr2[i7] = jArr2[i7] | (1 << i8);
                    }
                }
            }
        }
    }

    public static long e(int i2, long[][] jArr) {
        long j2 = 0;
        int i3 = 4;
        while (true) {
            i3--;
            if (i3 < 0) {
                return j2;
            }
            int i4 = i2 & 255;
            i2 >>= 8;
            int i5 = i3 << 1;
            j2 = j2 | jArr[i5][i4 & 15] | jArr[i5 + 1][i4 >> 4];
        }
    }

    public static int g(int i2) {
        return ((i2 >> 16) & 252) | ((i2 << 26) & (-67108864)) | ((i2 << 12) & 16515072) | ((i2 >> 2) & 64512);
    }

    public static long h(long j2) {
        return ((j2 >> 16) & 1082331758844L) | ((j2 << 26) & (-288230371923853312L)) | ((j2 << 12) & 70931694147600384L) | ((j2 >> 2) & 277076930264064L);
    }

    static {
        int i2 = 64;
        int i3 = 8;
        int i4 = 2;
        int i5 = 3;
        int i6 = 32;
        Class cls = Long.TYPE;
        k = (long[][]) Array.newInstance((Class<?>) cls, 16, 16);
        l = (long[][][]) Array.newInstance((Class<?>) cls, 2, 16, 16);
        m = (long[][]) Array.newInstance((Class<?>) cls, 8, 16);
        n = (long[][]) Array.newInstance((Class<?>) cls, 8, 64);
        o = (long[][]) Array.newInstance((Class<?>) cls, 16, 16);
        byte[] bArr = new byte[64];
        byte[] bArr2 = new byte[64];
        for (int i7 = 0; i7 < 64; i7++) {
            j[i[i7]] = (byte) i7;
        }
        for (int i8 = 0; i8 < 64; i8++) {
            bArr[i8] = 0;
        }
        for (int i9 = 0; i9 < 64; i9++) {
            byte b2 = e[i9];
            if (b2 != 0) {
                byte b3 = d[0];
                int i10 = b2 + (b3 - 1);
                if (i10 % 28 < b3) {
                    i10 -= 28;
                }
                int i11 = c[i10];
                if (i11 > 0) {
                    int i12 = i11 - 1;
                    i11 = ((i12 | 7) - (i12 & 7)) + 1;
                }
                bArr[i9] = (byte) i11;
            }
        }
        d(k, bArr, 8);
        for (int i13 = 0; i13 < 2; i13++) {
            for (int i14 = 0; i14 < 64; i14++) {
                bArr2[i14] = 0;
                bArr[i14] = 0;
            }
            for (int i15 = 0; i15 < 64; i15++) {
                byte b4 = e[i15];
                if (b4 != 0) {
                    bArr2[b4 - 1] = (byte) (i15 + 1);
                }
            }
            for (int i16 = 0; i16 < 64; i16++) {
                byte b5 = e[i16];
                if (b5 != 0) {
                    int i17 = b5 + i13;
                    if (i17 % 28 <= i13) {
                        i17 -= 28;
                    }
                    bArr[i16] = bArr2[i17];
                }
            }
            d(l[i13], bArr, 8);
        }
        for (int i18 = 0; i18 < 8; i18++) {
            int i19 = 0;
            while (i19 < 8) {
                int i20 = i19 < 2 ? 0 : a[b[((i18 * 6) + i19) - 2] - 1];
                if (i20 > 32) {
                    i20 -= 32;
                } else if (i20 > 0) {
                    i20--;
                }
                if (i20 > 0) {
                    int i21 = i20 - 1;
                    i20 = ((i21 | 7) - (i21 & 7)) + 1;
                }
                bArr[(i18 * 8) + i19] = (byte) i20;
                i19++;
            }
        }
        d(m, bArr, 8);
        int i22 = 0;
        while (i22 < 64) {
            int i23 = a[h[i22] - 1];
            if (i23 > 0) {
                int i24 = i23 - 1;
                i23 = ((i24 | 7) - (i24 & 7)) + 1;
            }
            i22++;
            bArr[i23 - 1] = (byte) i22;
        }
        d(o, bArr, 8);
        for (int i25 = 0; i25 < 48; i25++) {
            bArr[i25] = g[b[i25] - 1];
        }
        int i26 = 0;
        while (i26 < i3) {
            int i27 = 0;
            while (i27 < i2) {
                byte b6 = f[i26][(((i27 >> 0) & 1) << 5) | (((i27 >> 1) & 1) << i5) | (((i27 >> 2) & 1) << i4) | (((i27 >> 3) & 1) << 1) | (((i27 >> 4) & 1) << 0) | (((i27 >> 5) & 1) << 4)];
                int i28 = (((b6 >> 0) & 1) << i5) | (((b6 >> 3) & 1) << 0) | (((b6 >> 2) & 1) << 1) | (((b6 >> 1) & 1) << i4);
                for (int i29 = 0; i29 < i6; i29++) {
                    bArr2[i29] = 0;
                }
                for (int i30 = 0; i30 < 4; i30++) {
                    bArr2[(i26 * 4) + i30] = (byte) ((i28 >> i30) & 1);
                }
                long j2 = 0;
                int i31 = 24;
                while (true) {
                    i31--;
                    if (i31 >= 0) {
                        j2 = (((long) bArr2[bArr[i31] - 1]) << i6) | (j2 << 1) | ((long) bArr2[bArr[i31 + 24] - 1]);
                        i6 = 32;
                    }
                }
                n[i26][i27] = h(j2);
                i27++;
                i2 = 64;
                i6 = 32;
                i4 = 2;
                i5 = 3;
            }
            i26++;
            i2 = 64;
            i3 = 8;
            i6 = 32;
            i4 = 2;
            i5 = 3;
        }
    }

    public static String a(String str, String str2) {
        byte[] bArr = new byte[13];
        if (str == null || str2 == null) {
            return "*";
        }
        int length = str.length();
        long jCharAt = 0;
        int i2 = 0;
        while (i2 < 8) {
            jCharAt = (jCharAt << 8) | ((long) (i2 < length ? str.charAt(i2) * 2 : 0));
            i2++;
        }
        long[] jArrC = c(jCharAt);
        int i3 = 0;
        int i4 = 2;
        while (true) {
            i4--;
            if (i4 < 0) {
                break;
            }
            char cCharAt = i4 < str2.length() ? str2.charAt(i4) : '.';
            bArr[i4] = (byte) cCharAt;
            i3 = (i3 << 6) | (j[cCharAt] & 255);
        }
        long jB = b(0L, i3, 25, jArrC);
        int i5 = 12;
        bArr[12] = i[(((int) jB) << 2) & 63];
        char c2 = 4;
        while (true) {
            jB >>= c2;
            i5--;
            if (i5 < 2) {
                return new String(bArr, 0, 13);
            }
            bArr[i5] = i[((int) jB) & 63];
            c2 = 6;
        }
    }

    public static long[] c(long j2) {
        long jF = f(j2, k);
        long[] jArr = new long[16];
        jArr[0] = jF & (-217020518463700993L);
        for (int i2 = 1; i2 < 16; i2++) {
            jArr[i2] = jF;
            jF = f(jF, l[d[i2] - 1]);
            jArr[i2] = jF & (-217020518463700993L);
        }
        return jArr;
    }

    public static long f(long j2, long[][] jArr) {
        long j3 = 0;
        int i2 = 8;
        while (true) {
            i2--;
            if (i2 < 0) {
                return j3;
            }
            int i3 = (int) (255 & j2);
            j2 >>= 8;
            int i4 = i2 << 1;
            j3 = j3 | jArr[i4][i3 & 15] | jArr[i4 + 1][i3 >> 4];
        }
    }

    public static long b(long j2, int i2, int i3, long[] jArr) {
        int iG = g(i2);
        long j3 = j2 & 6148914691236517205L;
        char c2 = 1;
        long j4 = (j2 & (-6148914694099828736L)) | ((j2 >> 1) & 1431655765);
        char c3 = ' ';
        long j5 = 4294967295L;
        long[][] jArr2 = m;
        long jE = e((int) (((((j3 << 32) | (j3 << 1)) & (-4294967296L)) | ((j4 | (j4 >> 32)) & 4294967295L)) >> 32), jArr2);
        long j6 = jE;
        long jE2 = e((int) (jE & (-1)), jArr2);
        int i4 = i3;
        while (true) {
            i4--;
            if (i4 >= 0) {
                char c4 = 0;
                int i5 = 0;
                while (i5 < 8) {
                    int i6 = i5 << 1;
                    long j7 = iG;
                    long j8 = ((jE2 >> c3) ^ jE2) & j7 & j5;
                    long j9 = ((j8 | (j8 << c3)) ^ jE2) ^ jArr[i6];
                    long[][] jArr3 = n;
                    long[] jArr4 = jArr3[c4];
                    long j10 = jArr4[(int) ((j9 >> 58) & 63)];
                    long[] jArr5 = jArr3[c2];
                    long j11 = j10 ^ jArr5[(int) ((j9 >> 50) & 63)];
                    long[] jArr6 = jArr3[2];
                    long j12 = jArr6[(int) ((j9 >> 42) & 63)] ^ j11;
                    long[] jArr7 = jArr3[3];
                    long j13 = j6;
                    long j14 = j12 ^ jArr7[(int) ((j9 >> 34) & 63)];
                    long[] jArr8 = jArr3[4];
                    int i7 = i5;
                    long j15 = j14 ^ jArr8[(int) ((j9 >> 26) & 63)];
                    long[] jArr9 = jArr3[5];
                    long j16 = j15 ^ jArr9[(int) ((j9 >> 18) & 63)];
                    long[] jArr10 = jArr3[6];
                    long j17 = j16 ^ jArr10[(int) ((j9 >> 10) & 63)];
                    long[] jArr11 = jArr3[7];
                    long j18 = j13 ^ (j17 ^ jArr11[(int) ((j9 >> 2) & 63)]);
                    long j19 = ((j18 >> 32) ^ j18) & j7 & 4294967295L;
                    long j20 = ((j19 | (j19 << 32)) ^ j18) ^ jArr[i6 + 1];
                    jE2 ^= ((((((jArr5[(int) ((j20 >> 50) & 63)] ^ jArr4[(int) ((j20 >> 58) & 63)]) ^ jArr6[(int) ((j20 >> 42) & 63)]) ^ jArr7[(int) ((j20 >> 34) & 63)]) ^ jArr8[(int) ((j20 >> 26) & 63)]) ^ jArr9[(int) ((j20 >> 18) & 63)]) ^ jArr10[(int) ((j20 >> 10) & 63)]) ^ jArr11[(int) ((j20 >> 2) & 63)];
                    i5 = i7 + 1;
                    j6 = j18;
                    j5 = 4294967295L;
                    c4 = 0;
                    c2 = 1;
                    c3 = ' ';
                }
                long j21 = j6 ^ jE2;
                jE2 ^= j21;
                j6 = j21 ^ jE2;
                c2 = 1;
                c3 = ' ';
            } else {
                return f((((jE2 & (-1)) << 1) & 4042322160L) | (252645135 & (jE2 >> 35)) | ((((j6 >> 35) & 252645135) | (((j6 & (-1)) << 1) & 4042322160L)) << 32), o);
            }
        }
    }
}
