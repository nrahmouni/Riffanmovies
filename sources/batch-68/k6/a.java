package k6;

import com.google.zxing.NotFoundException;
import j6.q;

/* JADX INFO: compiled from: AbstractRSSReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class a extends q {
    public final int[] b;
    public final int[] e;
    public final int[] f;
    public final int[] a = new int[4];
    public final float[] c = new float[4];
    public final float[] d = new float[4];

    public static void g(int[] iArr, float[] fArr) {
        int i = 0;
        float f = fArr[0];
        for (int i3 = 1; i3 < iArr.length; i3++) {
            float f2 = fArr[i3];
            if (f2 < f) {
                i = i3;
                f = f2;
            }
        }
        iArr[i] = iArr[i] - 1;
    }

    public static void n(int[] iArr, float[] fArr) {
        int i = 0;
        float f = fArr[0];
        for (int i3 = 1; i3 < iArr.length; i3++) {
            float f2 = fArr[i3];
            if (f2 > f) {
                i = i3;
                f = f2;
            }
        }
        iArr[i] = iArr[i] + 1;
    }

    public static boolean o(int[] iArr) {
        int i = iArr[0] + iArr[1];
        float f = i / ((iArr[2] + i) + iArr[3]);
        if (f >= 0.7916667f && f <= 0.89285713f) {
            int i3 = Integer.MAX_VALUE;
            int i4 = Integer.MIN_VALUE;
            for (int i5 : iArr) {
                if (i5 > i4) {
                    i4 = i5;
                }
                if (i5 < i3) {
                    i3 = i5;
                }
            }
            if (i4 < i3 * 10) {
                return true;
            }
        }
        return false;
    }

    public static int p(int[] iArr, int[][] iArr2) throws NotFoundException {
        for (int i = 0; i < iArr2.length; i++) {
            if (q.d(iArr, iArr2[i], 0.45f) < 0.2f) {
                return i;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final int[] h() {
        return this.b;
    }

    public final int[] i() {
        return this.a;
    }

    public final int[] j() {
        return this.f;
    }

    public final float[] k() {
        return this.d;
    }

    public final int[] l() {
        return this.e;
    }

    public final float[] m() {
        return this.c;
    }

    public a() {
        int[] iArr = new int[8];
        this.b = iArr;
        this.e = new int[iArr.length / 2];
        this.f = new int[iArr.length / 2];
    }
}
