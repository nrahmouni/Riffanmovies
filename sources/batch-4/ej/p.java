package ej;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: SpecialDanmaku.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class p extends ej.c {
    public float L;
    public float M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public long R;
    public long S;
    public c T;
    public int U;
    public int Y;
    public int Z;
    public int a0;
    public long b0;
    public a[] d0;
    public int V = 0;
    public int W = 0;
    public boolean X = false;
    public float[] c0 = new float[4];

    /* JADX INFO: compiled from: SpecialDanmaku.java */
    public class a {
        public b a;
        public b b;
        public long c;
        public long d;
        public long e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f20f;
        public float g;

        public float[] a() {
            b bVar = this.a;
            return new float[]{bVar.a, bVar.b};
        }

        public float[] c() {
            b bVar = this.b;
            return new float[]{bVar.a, bVar.b};
        }

        public a() {
        }

        public float b() {
            return this.b.a(this.a);
        }

        public void d(b bVar, b bVar2) {
            this.a = bVar;
            this.b = bVar2;
            this.f20f = bVar2.a - bVar.a;
            this.g = bVar2.b - bVar.b;
        }
    }

    /* JADX INFO: compiled from: SpecialDanmaku.java */
    public class b {
        public float a;
        public float b;

        public b(float f2, float f3) {
            this.a = f2;
            this.b = f3;
        }

        public float a(b bVar) {
            float fAbs = Math.abs(this.a - bVar.a);
            float fAbs2 = Math.abs(this.b - bVar.b);
            return (float) Math.sqrt((fAbs * fAbs) + (fAbs2 * fAbs2));
        }
    }

    /* JADX INFO: compiled from: SpecialDanmaku.java */
    public static class c {
        public int a = 0;
        public float b;
        public float c;
        public int d;
        public int e;

        public boolean a(int i, int i2, int i3) {
            return (this.a == i || (this.d == i2 && this.e == i3)) ? false : true;
        }

        public void update(int i, int i2, float f2, float f3) {
            if (Float.compare(this.b, f2) != 0 || Float.compare(this.c, f3) != 0) {
                this.a++;
            }
            this.d = i;
            this.e = i2;
            this.b = f2;
            this.c = f3;
        }

        public c(int i, int i2, float f2, float f3) {
            update(i, i2, f2, f3);
        }
    }

    public static final float D(long j, long j2) {
        float f2 = j / j2;
        return (-1.0f) * f2 * (f2 - 2.0f);
    }

    @Override // ej.c
    public int getType() {
        return 7;
    }

    public void E(float[][] fArr) {
        a[] aVarArr;
        if (fArr != null) {
            int length = fArr.length;
            int i = 0;
            float[] fArr2 = fArr[0];
            this.L = fArr2[0];
            this.M = fArr2[1];
            float[] fArr3 = fArr[length - 1];
            this.N = fArr3[0];
            this.O = fArr3[1];
            if (fArr.length > 1) {
                this.d0 = new a[fArr.length - 1];
                int i2 = 0;
                while (true) {
                    aVarArr = this.d0;
                    if (i2 >= aVarArr.length) {
                        break;
                    }
                    aVarArr[i2] = new a();
                    a aVar = this.d0[i2];
                    float[] fArr4 = fArr[i2];
                    b bVar = new b(fArr4[0], fArr4[1]);
                    i2++;
                    float[] fArr5 = fArr[i2];
                    aVar.d(bVar, new b(fArr5[0], fArr5[1]));
                }
                float fB = 0.0f;
                for (a aVar2 : aVarArr) {
                    fB += aVar2.b();
                }
                a aVar3 = null;
                a[] aVarArr2 = this.d0;
                int length2 = aVarArr2.length;
                while (i < length2) {
                    a aVar4 = aVarArr2[i];
                    long jB = (long) ((aVar4.b() / fB) * this.R);
                    aVar4.c = jB;
                    long j = aVar3 == null ? 0L : aVar3.e;
                    aVar4.d = j;
                    aVar4.e = j + jB;
                    i++;
                    aVar3 = aVar4;
                }
            }
        }
    }

    public void F(c cVar) {
        this.T = cVar;
        this.U = cVar.a;
    }

    public void G(float f2, float f3, float f4, float f6, long j, long j2) {
        this.L = f2;
        this.M = f3;
        this.N = f4;
        this.O = f6;
        this.P = f4 - f2;
        this.Q = f6 - f3;
        this.R = j;
        this.S = j2;
    }

    @Override // ej.c
    public float d() {
        return this.c0[3];
    }

    @Override // ej.c
    public float g() {
        return this.c0[0];
    }

    @Override // ej.c
    public float[] h(l lVar, long j) {
        a aVar;
        int i;
        if (!p()) {
            return null;
        }
        if (this.T.a(this.U, this.V, this.W)) {
            c cVar = this.T;
            float f2 = cVar.b;
            float f3 = cVar.c;
            G(this.L * f2, this.M * f3, this.N * f2, this.O * f3, this.R, this.S);
            a[] aVarArr = this.d0;
            if (aVarArr != null && aVarArr.length > 0) {
                int length = aVarArr.length;
                float[][] fArr = (float[][]) Array.newInstance((Class<?>) Float.TYPE, length + 1, 2);
                int i2 = 0;
                while (i2 < length) {
                    fArr[i2] = this.d0[i2].a();
                    int i3 = i2 + 1;
                    fArr[i3] = this.d0[i2].c();
                    i2 = i3;
                }
                for (float[] fArr2 : fArr) {
                    fArr2[0] = fArr2[0] * f2;
                    fArr2[1] = fArr2[1] * f3;
                }
                E(fArr);
            }
            c cVar2 = this.T;
            this.U = cVar2.a;
            this.V = cVar2.d;
            this.W = cVar2.e;
        }
        long jB = j - b();
        long j2 = this.b0;
        if (j2 > 0 && (i = this.a0) != 0) {
            if (jB >= j2) {
                this.E = this.Z;
            } else {
                this.E = this.Y + ((int) (i * (jB / j2)));
            }
        }
        float f4 = this.L;
        float f6 = this.M;
        long j3 = jB - this.S;
        long j4 = this.R;
        if (j4 > 0 && j3 >= 0 && j3 <= j4) {
            a[] aVarArr2 = this.d0;
            if (aVarArr2 != null) {
                int length2 = aVarArr2.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length2) {
                        aVar = null;
                        break;
                    }
                    a aVar2 = aVarArr2[i4];
                    if (j3 >= aVar2.d && j3 < aVar2.e) {
                        aVar = aVar2;
                        break;
                    }
                    b bVar = aVar2.b;
                    float f7 = bVar.a;
                    i4++;
                    f6 = bVar.b;
                    f4 = f7;
                }
                if (aVar != null) {
                    float f8 = aVar.f20f;
                    float f9 = aVar.g;
                    float f10 = (jB - aVar.d) / aVar.c;
                    b bVar2 = aVar.a;
                    float f11 = bVar2.a;
                    float f12 = bVar2.b;
                    if (f8 != 0.0f) {
                        f4 = f11 + (f8 * f10);
                    }
                    if (f9 != 0.0f) {
                        f6 = f12 + (f9 * f10);
                    }
                }
            } else {
                float fD = this.X ? D(j3, j4) : j3 / j4;
                float f13 = this.P;
                if (f13 != 0.0f) {
                    f4 = this.L + (f13 * fD);
                }
                float f14 = this.Q;
                if (f14 != 0.0f) {
                    f6 = this.M + (f14 * fD);
                }
            }
        } else if (j3 > j4) {
            f4 = this.N;
            f6 = this.O;
        }
        float[] fArr3 = this.c0;
        fArr3[0] = f4;
        fArr3[1] = f6;
        fArr3[2] = f4 + this.o;
        fArr3[3] = f6 + this.p;
        C(!r());
        return this.c0;
    }

    @Override // ej.c
    public float i() {
        return this.c0[2];
    }

    @Override // ej.c
    public float l() {
        return this.c0[1];
    }

    @Override // ej.c
    public void x(l lVar, float f2, float f3) {
        h(lVar, this.D.a);
    }

    @Override // ej.c
    public void y(l lVar, boolean z) {
        super.y(lVar, z);
        if (this.V == 0 || this.W == 0) {
            this.V = lVar.getWidth();
            this.W = lVar.getHeight();
        }
    }
}
