package com.mbridge.msdk.foundation.tools;

import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: FastBuffer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class z {
    public byte[] a;
    public int b;
    private char[] c;

    public z(int i) {
        this(new byte[i], 0);
    }

    public static int b(String str) {
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                i2++;
            } else if (cCharAt < 2048) {
                i2 += 2;
            } else if (cCharAt < 55296 || cCharAt > 57343) {
                i2 += 3;
            } else {
                i = i3 + 1;
                i2 += 4;
            }
            i = i3;
        }
        return i2;
    }

    public static int f(int i) {
        if ((i >> 7) == 0) {
            return 1;
        }
        if ((i >> 14) == 0) {
            return 2;
        }
        if ((i >> 21) == 0) {
            return 3;
        }
        return (i >> 28) == 0 ? 4 : 5;
    }

    public byte a() {
        byte[] bArr = this.a;
        int i = this.b;
        this.b = i + 1;
        return bArr[i];
    }

    public float c() {
        return Float.intBitsToFloat(d());
    }

    public long d(int i) {
        byte[] bArr = this.a;
        int i2 = i + 1;
        long j = ((long) bArr[i]) & 255;
        int i3 = i2 + 1;
        int i4 = i3 + 1;
        long j2 = j | ((((long) bArr[i2]) & 255) << 8) | ((((long) bArr[i3]) & 255) << 16);
        int i5 = i4 + 1;
        long j3 = j2 | ((((long) bArr[i4]) & 255) << 24);
        int i6 = i5 + 1;
        long j4 = j3 | ((((long) bArr[i5]) & 255) << 32);
        int i7 = i6 + 1;
        return j4 | ((((long) bArr[i6]) & 255) << 40) | ((255 & ((long) bArr[i7])) << 48) | (((long) bArr[i7 + 1]) << 56);
    }

    public long e() {
        long jD = d(this.b);
        this.b += 8;
        return jD;
    }

    public int g() {
        byte[] bArr = this.a;
        int i = this.b;
        int i2 = i + 1;
        this.b = i2;
        byte b = bArr[i];
        if ((b >> 7) == 0) {
            return b;
        }
        int i3 = i2 + 1;
        this.b = i3;
        int i4 = (b & 127) | (bArr[i2] << 7);
        if ((i4 >> 14) == 0) {
            return i4;
        }
        int i5 = i3 + 1;
        this.b = i5;
        int i6 = (i4 & 16383) | (bArr[i3] << 14);
        if ((i6 >> 21) == 0) {
            return i6;
        }
        int i7 = i5 + 1;
        this.b = i7;
        int i8 = (i6 & 2097151) | (bArr[i5] << 21);
        if ((i8 >> 28) == 0) {
            return i8;
        }
        this.b = i7 + 1;
        return (bArr[i7] << 28) | (i8 & 268435455);
    }

    public z(byte[] bArr, int i) {
        this.c = null;
        this.a = bArr;
        this.b = i;
    }

    private char[] c(int i) {
        char[] cArr = this.c;
        if (cArr == null) {
            if (i <= 256) {
                this.c = new char[256];
            } else {
                this.c = new char[2048];
            }
        } else if (cArr.length < i) {
            this.c = new char[2048];
        }
        return this.c;
    }

    public long a(int i, int i2) {
        long jD = 0;
        if (i2 <= 0) {
            return 0L;
        }
        int i3 = i2 >> 3;
        int i4 = i2 & 7;
        int i5 = 0;
        int i6 = i;
        for (int i7 = 0; i7 < i3; i7++) {
            jD ^= d(i6);
            i6 += 8;
        }
        int i8 = i4 << 3;
        while (i5 < i8) {
            jD ^= (((long) this.a[i6]) & 255) << i5;
            i5 += 8;
            i6++;
        }
        int i9 = (i & 7) << 3;
        return (jD >>> (64 - i9)) | (jD << i9);
    }

    public int d() {
        byte[] bArr = this.a;
        int i = this.b;
        int i2 = i + 1;
        int i3 = i2 + 1;
        int i4 = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i5 = i3 + 1;
        int i6 = i4 | ((bArr[i3] & 255) << 16);
        this.b = i5 + 1;
        return (bArr[i5] << 24) | i6;
    }

    public short f() {
        byte[] bArr = this.a;
        int i = this.b;
        int i2 = i + 1;
        int i3 = bArr[i] & 255;
        this.b = i2 + 1;
        return (short) ((bArr[i2] << 8) | i3);
    }

    public void h(int i) {
        this.b = c(this.b, i);
    }

    public byte[] b(int i) {
        byte[] bArr = new byte[i];
        System.arraycopy(this.a, this.b, bArr, 0, i);
        this.b += i;
        return bArr;
    }

    public String e(int i) {
        if (i < 0) {
            return null;
        }
        if (i == 0) {
            return "";
        }
        String strA = a(i);
        this.b += i;
        return strA;
    }

    private String a(int i) {
        if (i > 2048) {
            return new String(this.a, this.b, i, StandardCharsets.UTF_8);
        }
        char[] cArrC = c(i);
        byte[] bArr = this.a;
        int i2 = this.b;
        int i3 = i + i2;
        int i4 = 0;
        while (i2 < i3) {
            int i5 = i2 + 1;
            byte b = bArr[i2];
            if (b > 0) {
                cArrC[i4] = (char) b;
                i2 = i5;
                i4++;
            } else if (b < -32) {
                cArrC[i4] = (char) (((b & 31) << 6) | (bArr[i5] & 63));
                i2 = i5 + 1;
                i4++;
            } else if (b < -16) {
                int i6 = i5 + 1;
                cArrC[i4] = (char) (((b & 15) << 12) | ((bArr[i5] & 63) << 6) | (bArr[i6] & 63));
                i2 = i6 + 1;
                i4++;
            } else {
                int i7 = i5 + 1;
                int i8 = i7 + 1;
                int i9 = ((b & 7) << 18) | ((bArr[i5] & 63) << 12) | ((bArr[i7] & 63) << 6) | (bArr[i8] & 63);
                int i10 = i4 + 1;
                cArrC[i4] = (char) ((i9 >>> 10) + 55232);
                i4 = i10 + 1;
                cArrC[i10] = (char) ((i9 & 1023) + 56320);
                i2 = i8 + 1;
            }
        }
        if (i2 <= i3) {
            return new String(cArrC, 0, i4);
        }
        throw new IllegalArgumentException("Invalid String");
    }

    public z(byte[] bArr) {
        this(bArr, 0);
    }

    public double b() {
        return Double.longBitsToDouble(e());
    }

    public void g(int i) {
        byte[] bArr = this.a;
        int i2 = this.b;
        int i3 = i2 + 1;
        bArr[i2] = (byte) i;
        int i4 = i3 + 1;
        bArr[i3] = (byte) (i >> 8);
        int i5 = i4 + 1;
        bArr[i4] = (byte) (i >> 16);
        this.b = i5 + 1;
        bArr[i5] = (byte) (i >> 24);
    }

    public void b(int i, int i2) {
        byte[] bArr = this.a;
        int i3 = i + 1;
        bArr[i] = (byte) i2;
        int i4 = i3 + 1;
        bArr[i3] = (byte) (i2 >> 8);
        bArr[i4] = (byte) (i2 >> 16);
        bArr[i4 + 1] = (byte) (i2 >> 24);
    }

    public void c(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        a(str);
    }

    public int c(int i, int i2) {
        while ((i2 & (-128)) != 0) {
            this.a[i] = (byte) ((i2 & 127) | 128);
            i2 >>>= 7;
            i++;
        }
        int i3 = i + 1;
        this.a[i] = (byte) i2;
        return i3;
    }

    public final void a(byte b) {
        byte[] bArr = this.a;
        int i = this.b;
        this.b = i + 1;
        bArr[i] = b;
    }

    public void a(byte[] bArr) {
        int length = bArr.length;
        if (length > 0) {
            System.arraycopy(bArr, 0, this.a, this.b, length);
            this.b += length;
        }
    }

    public void a(long j) {
        a(this.b, j);
        this.b += 8;
    }

    public void a(int i, long j) {
        byte[] bArr = this.a;
        int i2 = i + 1;
        bArr[i] = (byte) j;
        int i3 = i2 + 1;
        bArr[i2] = (byte) (j >> 8);
        int i4 = i3 + 1;
        bArr[i3] = (byte) (j >> 16);
        int i5 = i4 + 1;
        bArr[i4] = (byte) (j >> 24);
        int i6 = i5 + 1;
        bArr[i5] = (byte) (j >> 32);
        int i7 = i6 + 1;
        bArr[i6] = (byte) (j >> 40);
        bArr[i7] = (byte) (j >> 48);
        bArr[i7 + 1] = (byte) (j >> 56);
    }

    public void a(short s) {
        byte[] bArr = this.a;
        int i = this.b;
        int i2 = i + 1;
        bArr[i] = (byte) s;
        this.b = i2 + 1;
        bArr[i2] = (byte) (s >> 8);
    }

    private void a(String str) {
        byte[] bArr = this.a;
        int i = this.b;
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                bArr[i] = (byte) cCharAt;
                i2 = i3;
                i++;
            } else if (cCharAt < 2048) {
                int i4 = i + 1;
                bArr[i] = (byte) ((cCharAt >>> 6) | 192);
                i = i4 + 1;
                bArr[i4] = (byte) ((cCharAt & '?') | 128);
                i2 = i3;
            } else if (cCharAt >= 55296 && cCharAt <= 57343) {
                int i5 = i3 + 1;
                int iCharAt = ((cCharAt << '\n') + str.charAt(i3)) - 56613888;
                int i6 = i + 1;
                bArr[i] = (byte) ((iCharAt >>> 18) | 240);
                int i7 = i6 + 1;
                bArr[i6] = (byte) (((iCharAt >>> 12) & 63) | 128);
                int i8 = i7 + 1;
                bArr[i7] = (byte) (((iCharAt >>> 6) & 63) | 128);
                i = i8 + 1;
                bArr[i8] = (byte) ((iCharAt & 63) | 128);
                i2 = i5;
            } else {
                int i9 = i + 1;
                bArr[i] = (byte) ((cCharAt >>> '\f') | 224);
                int i10 = i9 + 1;
                bArr[i9] = (byte) (((cCharAt >>> 6) & 63) | 128);
                bArr[i10] = (byte) ((cCharAt & '?') | 128);
                i2 = i3;
                i = i10 + 1;
            }
        }
        this.b = i;
    }
}
