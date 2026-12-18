package y5;

import a6.b;
import a6.h;
import c6.c;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import w5.j;

/* JADX INFO: compiled from: Detector.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class a {
    public static final int[] g = {3808, 476, 2107, 1799};
    public final b a;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public int f;

    /* JADX INFO: renamed from: y5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Detector.java */
    public static final class C0002a {
        public final int a;
        public final int b;

        public int a() {
            return this.a;
        }

        public int b() {
            return this.b;
        }

        public j c() {
            return new j(this.a, this.b);
        }

        public String toString() {
            return "<" + this.a + ' ' + this.b + '>';
        }

        public C0002a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    public static j[] d(j[] jVarArr, int i, int i2) {
        float f = i2 / (i * 2.0f);
        float fC = jVarArr[0].c() - jVarArr[2].c();
        float fD = jVarArr[0].d() - jVarArr[2].d();
        float fC2 = (jVarArr[0].c() + jVarArr[2].c()) / 2.0f;
        float fD2 = (jVarArr[0].d() + jVarArr[2].d()) / 2.0f;
        float f2 = fC * f;
        float f3 = fD * f;
        j jVar = new j(fC2 + f2, fD2 + f3);
        j jVar2 = new j(fC2 - f2, fD2 - f3);
        float fC3 = jVarArr[1].c() - jVarArr[3].c();
        float fD3 = jVarArr[1].d() - jVarArr[3].d();
        float fC4 = (jVarArr[1].c() + jVarArr[3].c()) / 2.0f;
        float fD4 = (jVarArr[1].d() + jVarArr[3].d()) / 2.0f;
        float f4 = fC3 * f;
        float f5 = f * fD3;
        return new j[]{jVar, new j(fC4 + f4, fD4 + f5), jVar2, new j(fC4 - f4, fD4 - f5)};
    }

    public static int h(long j, boolean z) throws NotFoundException {
        int i;
        int i2;
        if (z) {
            i = 7;
            i2 = 2;
        } else {
            i = 10;
            i2 = 4;
        }
        int i3 = i - i2;
        int[] iArr = new int[i];
        for (int i4 = i - 1; i4 >= 0; i4--) {
            iArr[i4] = ((int) j) & 15;
            j >>= 4;
        }
        try {
            new c(c6.a.k).a(iArr, i3);
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                i5 = (i5 << 4) + iArr[i6];
            }
            return i5;
        } catch (ReedSolomonException unused) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    public static int m(int[] iArr, int i) throws NotFoundException {
        int i2 = 0;
        for (int i3 : iArr) {
            i2 = (i2 << 3) + ((i3 >> (i - 2)) << 1) + (i3 & 1);
        }
        int i4 = ((i2 & 1) << 11) + (i2 >> 1);
        for (int i5 = 0; i5 < 4; i5++) {
            if (Integer.bitCount(g[i5] ^ i4) <= 2) {
                return i5;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final void e(j[] jVarArr) throws NotFoundException {
        long j;
        long j2;
        if (!o(jVarArr[0]) || !o(jVarArr[1]) || !o(jVarArr[2]) || !o(jVarArr[3])) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i = this.e * 2;
        int[] iArr = {r(jVarArr[0], jVarArr[1], i), r(jVarArr[1], jVarArr[2], i), r(jVarArr[2], jVarArr[3], i), r(jVarArr[3], jVarArr[0], i)};
        this.f = m(iArr, i);
        long j3 = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = iArr[(this.f + i2) % 4];
            if (this.b) {
                j = j3 << 7;
                j2 = (i3 >> 1) & 127;
            } else {
                j = j3 << 10;
                j2 = ((i3 >> 2) & 992) + ((i3 >> 1) & 31);
            }
            j3 = j + j2;
        }
        int iH = h(j3, this.b);
        if (this.b) {
            this.c = (iH >> 6) + 1;
            this.d = (iH & 63) + 1;
        } else {
            this.c = (iH >> 11) + 1;
            this.d = (iH & 2047) + 1;
        }
    }

    public final j[] f(C0002a c0002a) throws NotFoundException {
        this.e = 1;
        C0002a c0002a2 = c0002a;
        C0002a c0002a3 = c0002a2;
        C0002a c0002a4 = c0002a3;
        boolean z = true;
        while (this.e < 9) {
            C0002a c0002aJ = j(c0002a, z, 1, -1);
            C0002a c0002aJ2 = j(c0002a2, z, 1, 1);
            C0002a c0002aJ3 = j(c0002a3, z, -1, 1);
            C0002a c0002aJ4 = j(c0002a4, z, -1, -1);
            if (this.e > 2) {
                double dC = (c(c0002aJ4, c0002aJ) * this.e) / (c(c0002a4, c0002a) * (this.e + 2));
                if (dC < 0.75d || dC > 1.25d || !p(c0002aJ, c0002aJ2, c0002aJ3, c0002aJ4)) {
                    break;
                }
            }
            z = !z;
            this.e++;
            c0002a4 = c0002aJ4;
            c0002a = c0002aJ;
            c0002a2 = c0002aJ2;
            c0002a3 = c0002aJ3;
        }
        int i = this.e;
        if (i != 5 && i != 7) {
            throw NotFoundException.getNotFoundInstance();
        }
        this.b = i == 5;
        j[] jVarArr = {new j(c0002a.a() + 0.5f, c0002a.b() - 0.5f), new j(c0002a2.a() + 0.5f, c0002a2.b() + 0.5f), new j(c0002a3.a() - 0.5f, c0002a3.b() + 0.5f), new j(c0002a4.a() - 0.5f, c0002a4.b() - 0.5f)};
        int i2 = this.e;
        return d(jVarArr, (i2 * 2) - 3, i2 * 2);
    }

    public final C0002a k() {
        j jVarC;
        j jVar;
        j jVar2;
        j jVar3;
        j jVarC2;
        j jVarC3;
        j jVarC4;
        j jVarC5;
        try {
            j[] jVarArrC = new b6.b(this.a).c();
            jVar2 = jVarArrC[0];
            jVar3 = jVarArrC[1];
            jVar = jVarArrC[2];
            jVarC = jVarArrC[3];
        } catch (NotFoundException unused) {
            int iJ = this.a.j() / 2;
            int iG = this.a.g() / 2;
            int i = iJ + 7;
            int i2 = iG - 7;
            j jVarC6 = j(new C0002a(i, i2), false, 1, -1).c();
            int i3 = iG + 7;
            j jVarC7 = j(new C0002a(i, i3), false, 1, 1).c();
            int i4 = iJ - 7;
            j jVarC8 = j(new C0002a(i4, i3), false, -1, 1).c();
            jVarC = j(new C0002a(i4, i2), false, -1, -1).c();
            jVar = jVarC8;
            jVar2 = jVarC6;
            jVar3 = jVarC7;
        }
        int iC = b6.a.c((((jVar2.c() + jVarC.c()) + jVar3.c()) + jVar.c()) / 4.0f);
        int iC2 = b6.a.c((((jVar2.d() + jVarC.d()) + jVar3.d()) + jVar.d()) / 4.0f);
        try {
            j[] jVarArrC2 = new b6.b(this.a, 15, iC, iC2).c();
            jVarC2 = jVarArrC2[0];
            jVarC3 = jVarArrC2[1];
            jVarC4 = jVarArrC2[2];
            jVarC5 = jVarArrC2[3];
        } catch (NotFoundException unused2) {
            int i5 = iC + 7;
            int i6 = iC2 - 7;
            jVarC2 = j(new C0002a(i5, i6), false, 1, -1).c();
            int i7 = iC2 + 7;
            jVarC3 = j(new C0002a(i5, i7), false, 1, 1).c();
            int i8 = iC - 7;
            jVarC4 = j(new C0002a(i8, i7), false, -1, 1).c();
            jVarC5 = j(new C0002a(i8, i6), false, -1, -1).c();
        }
        return new C0002a(b6.a.c((((jVarC2.c() + jVarC5.c()) + jVarC3.c()) + jVarC4.c()) / 4.0f), b6.a.c((((jVarC2.d() + jVarC5.d()) + jVarC3.d()) + jVarC4.d()) / 4.0f));
    }

    public final int i() {
        if (this.b) {
            return (this.c * 4) + 11;
        }
        int i = this.c;
        return i <= 4 ? (i * 4) + 15 : (i * 4) + ((((i - 4) / 8) + 1) * 2) + 15;
    }

    public final j[] l(j[] jVarArr) {
        return d(jVarArr, this.e * 2, i());
    }

    public final boolean n(int i, int i2) {
        return i >= 0 && i < this.a.j() && i2 > 0 && i2 < this.a.g();
    }

    public final boolean p(C0002a c0002a, C0002a c0002a2, C0002a c0002a3, C0002a c0002a4) {
        C0002a c0002a5 = new C0002a(c0002a.a() - 3, c0002a.b() + 3);
        C0002a c0002a6 = new C0002a(c0002a2.a() - 3, c0002a2.b() - 3);
        C0002a c0002a7 = new C0002a(c0002a3.a() + 3, c0002a3.b() - 3);
        C0002a c0002a8 = new C0002a(c0002a4.a() + 3, c0002a4.b() + 3);
        int iG = g(c0002a8, c0002a5);
        return iG != 0 && g(c0002a5, c0002a6) == iG && g(c0002a6, c0002a7) == iG && g(c0002a7, c0002a8) == iG;
    }

    public final b q(b bVar, j jVar, j jVar2, j jVar3, j jVar4) throws NotFoundException {
        h hVarB = h.b();
        int i = i();
        float f = i / 2.0f;
        int i2 = this.e;
        float f2 = f - i2;
        float f3 = f + i2;
        return hVarB.c(bVar, i, i, f2, f2, f3, f2, f3, f3, f2, f3, jVar.c(), jVar.d(), jVar2.c(), jVar2.d(), jVar3.c(), jVar3.d(), jVar4.c(), jVar4.d());
    }

    public a(b bVar) {
        this.a = bVar;
    }

    public static float b(j jVar, j jVar2) {
        return b6.a.a(jVar.c(), jVar.d(), jVar2.c(), jVar2.d());
    }

    public static float c(C0002a c0002a, C0002a c0002a2) {
        return b6.a.b(c0002a.a(), c0002a.b(), c0002a2.a(), c0002a2.b());
    }

    public x5.a a(boolean z) throws NotFoundException {
        j[] jVarArrF = f(k());
        if (z) {
            j jVar = jVarArrF[0];
            jVarArrF[0] = jVarArrF[2];
            jVarArrF[2] = jVar;
        }
        e(jVarArrF);
        b bVar = this.a;
        int i = this.f;
        return new x5.a(q(bVar, jVarArrF[i % 4], jVarArrF[(i + 1) % 4], jVarArrF[(i + 2) % 4], jVarArrF[(i + 3) % 4]), l(jVarArrF), this.b, this.d, this.c);
    }

    public final int g(C0002a c0002a, C0002a c0002a2) {
        float fC = c(c0002a, c0002a2);
        float fA = (c0002a2.a() - c0002a.a()) / fC;
        float fB = (c0002a2.b() - c0002a.b()) / fC;
        float fA2 = c0002a.a();
        float fB2 = c0002a.b();
        boolean zD = this.a.d(c0002a.a(), c0002a.b());
        int iCeil = (int) Math.ceil(fC);
        boolean z = false;
        int i = 0;
        for (int i2 = 0; i2 < iCeil; i2++) {
            fA2 += fA;
            fB2 += fB;
            if (this.a.d(b6.a.c(fA2), b6.a.c(fB2)) != zD) {
                i++;
            }
        }
        float f = i / fC;
        if (f > 0.1f && f < 0.9f) {
            return 0;
        }
        if (f <= 0.1f) {
            z = true;
        }
        if (z == zD) {
            return 1;
        }
        return -1;
    }

    public final C0002a j(C0002a c0002a, boolean z, int i, int i2) {
        int iA = c0002a.a() + i;
        int iB = c0002a.b();
        while (true) {
            iB += i2;
            if (!n(iA, iB) || this.a.d(iA, iB) != z) {
                break;
            }
            iA += i;
        }
        int i3 = iA - i;
        int i4 = iB - i2;
        while (n(i3, i4) && this.a.d(i3, i4) == z) {
            i3 += i;
        }
        int i5 = i3 - i;
        while (n(i5, i4) && this.a.d(i5, i4) == z) {
            i4 += i2;
        }
        return new C0002a(i5, i4 - i2);
    }

    public final boolean o(j jVar) {
        return n(b6.a.c(jVar.c()), b6.a.c(jVar.d()));
    }

    public final int r(j jVar, j jVar2, int i) {
        float fB = b(jVar, jVar2);
        float f = fB / i;
        float fC = jVar.c();
        float fD = jVar.d();
        float fC2 = ((jVar2.c() - jVar.c()) * f) / fB;
        float fD2 = (f * (jVar2.d() - jVar.d())) / fB;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            float f2 = i3;
            if (this.a.d(b6.a.c((f2 * fC2) + fC), b6.a.c((f2 * fD2) + fD))) {
                i2 |= 1 << ((i - i3) - 1);
            }
        }
        return i2;
    }
}
