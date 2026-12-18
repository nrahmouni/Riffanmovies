package o6;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: PDF417CodewordDecoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class h {
    public static final float[][] a = (float[][]) Array.newInstance((Class<?>) Float.TYPE, n6.a.b.length, 8);

    public static int a(int[] iArr) {
        long j2 = 0;
        for (int i = 0; i < iArr.length; i++) {
            for (int i2 = 0; i2 < iArr[i]; i2++) {
                int i3 = 1;
                long j4 = j2 << 1;
                if (i % 2 != 0) {
                    i3 = 0;
                }
                j2 = j4 | ((long) i3);
            }
        }
        return (int) j2;
    }

    static {
        int i;
        int i2 = 0;
        while (true) {
            int[] iArr = n6.a.b;
            if (i2 >= iArr.length) {
                return;
            }
            int i3 = iArr[i2];
            int i4 = i3 & 1;
            int i5 = 0;
            while (i5 < 8) {
                float f = 0.0f;
                while (true) {
                    i = i3 & 1;
                    if (i == i4) {
                        f += 1.0f;
                        i3 >>= 1;
                    }
                }
                a[i2][(8 - i5) - 1] = f / 17.0f;
                i5++;
                i4 = i;
            }
            i2++;
        }
    }

    public static int b(int[] iArr) {
        int iD = b6.a.d(iArr);
        float[] fArr = new float[8];
        if (iD > 1) {
            for (int i = 0; i < 8; i++) {
                fArr[i] = iArr[i] / iD;
            }
        }
        float f = Float.MAX_VALUE;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            float[][] fArr2 = a;
            if (i3 < fArr2.length) {
                float f2 = 0.0f;
                float[] fArr3 = fArr2[i3];
                for (int i4 = 0; i4 < 8; i4++) {
                    float f3 = fArr3[i4] - fArr[i4];
                    f2 += f3 * f3;
                    if (f2 >= f) {
                        break;
                    }
                }
                if (f2 < f) {
                    i2 = n6.a.b[i3];
                    f = f2;
                }
                i3++;
            } else {
                return i2;
            }
        }
    }

    public static int c(int[] iArr) {
        int iA = a(iArr);
        if (n6.a.a(iA) == -1) {
            return -1;
        }
        return iA;
    }

    public static int d(int[] iArr) {
        int iC = c(e(iArr));
        if (iC != -1) {
            return iC;
        }
        return b(iArr);
    }

    public static int[] e(int[] iArr) {
        float fD = b6.a.d(iArr);
        int[] iArr2 = new int[8];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 17; i3++) {
            float f = (fD / 34.0f) + ((i3 * fD) / 17.0f);
            int i4 = iArr[i2];
            if (i + i4 <= f) {
                i += i4;
                i2++;
            }
            iArr2[i2] = iArr2[i2] + 1;
        }
        return iArr2;
    }
}
