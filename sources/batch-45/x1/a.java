package x1;

import jh.n;
import wh.p;

/* JADX INFO: compiled from: MTensor.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class a {
    public static final C0001a d = new C0001a(null);
    public int[] a;
    public int b;
    public float[] c;

    /* JADX INFO: renamed from: x1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MTensor.kt */
    public static final class C0001a {
        public C0001a() {
        }

        public /* synthetic */ C0001a(wh.i iVar) {
            this();
        }

        public final int b(int[] iArr) {
            int i = 1;
            if (iArr.length == 0) {
                throw new UnsupportedOperationException("Empty array can't be reduced.");
            }
            int i2 = iArr[0];
            int iC = n.C(iArr);
            if (1 <= iC) {
                while (true) {
                    i2 *= iArr[i];
                    if (i == iC) {
                        break;
                    }
                    i++;
                }
            }
            return i2;
        }
    }

    public a(int[] iArr) {
        p.g(iArr, "shape");
        this.a = iArr;
        int iB = d.b(iArr);
        this.b = iB;
        this.c = new float[iB];
    }

    public final float[] a() {
        return this.c;
    }

    public final int b(int i) {
        return this.a[i];
    }

    public final int c() {
        return this.a.length;
    }

    public final void d(int[] iArr) {
        p.g(iArr, "shape");
        this.a = iArr;
        int iB = d.b(iArr);
        float[] fArr = new float[iB];
        System.arraycopy(this.c, 0, fArr, 0, Math.min(this.b, iB));
        this.c = fArr;
        this.b = iB;
    }
}
