package f6;

import a6.b;
import a6.f;
import a6.h;
import com.google.zxing.NotFoundException;
import w5.j;

/* JADX INFO: compiled from: Detector.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a {
    public final b a;
    public final b6.b b;

    public final j a(j[] jVarArr) {
        j jVar = jVarArr[0];
        j jVar2 = jVarArr[1];
        j jVar3 = jVarArr[2];
        j jVar4 = jVarArr[3];
        int iJ = j(jVar, jVar4);
        j jVarH = h(jVar, jVar2, (j(jVar2, jVar4) + 1) << 2);
        j jVarH2 = h(jVar3, jVar2, (iJ + 1) << 2);
        int iJ2 = j(jVarH, jVar4);
        int iJ3 = j(jVarH2, jVar4);
        float f = iJ2 + 1;
        j jVar5 = new j(jVar4.c() + ((jVar3.c() - jVar2.c()) / f), jVar4.d() + ((jVar3.d() - jVar2.d()) / f));
        float f2 = iJ3 + 1;
        j jVar6 = new j(jVar4.c() + ((jVar.c() - jVar2.c()) / f2), jVar4.d() + ((jVar.d() - jVar2.d()) / f2));
        if (e(jVar5)) {
            return (e(jVar6) && j(jVarH, jVar5) + j(jVarH2, jVar5) <= j(jVarH, jVar6) + j(jVarH2, jVar6)) ? jVar6 : jVar5;
        }
        if (e(jVar6)) {
            return jVar6;
        }
        return null;
    }

    public final j[] c(j[] jVarArr) {
        j jVar = jVarArr[0];
        j jVar2 = jVarArr[1];
        j jVar3 = jVarArr[3];
        j jVar4 = jVarArr[2];
        int iJ = j(jVar, jVar2);
        int iJ2 = j(jVar2, jVar3);
        int iJ3 = j(jVar3, jVar4);
        int iJ4 = j(jVar4, jVar);
        j[] jVarArr2 = {jVar4, jVar, jVar2, jVar3};
        if (iJ > iJ2) {
            jVarArr2[0] = jVar;
            jVarArr2[1] = jVar2;
            jVarArr2[2] = jVar3;
            jVarArr2[3] = jVar4;
            iJ = iJ2;
        }
        if (iJ > iJ3) {
            jVarArr2[0] = jVar2;
            jVarArr2[1] = jVar3;
            jVarArr2[2] = jVar4;
            jVarArr2[3] = jVar;
        } else {
            iJ3 = iJ;
        }
        if (iJ3 > iJ4) {
            jVarArr2[0] = jVar3;
            jVarArr2[1] = jVar4;
            jVarArr2[2] = jVar;
            jVarArr2[3] = jVar2;
        }
        return jVarArr2;
    }

    public final j[] d(j[] jVarArr) {
        j jVar = jVarArr[0];
        j jVar2 = jVarArr[1];
        j jVar3 = jVarArr[2];
        j jVar4 = jVarArr[3];
        int iJ = (j(jVar, jVar4) + 1) << 2;
        if (j(h(jVar2, jVar3, iJ), jVar) < j(h(jVar3, jVar2, iJ), jVar4)) {
            jVarArr[0] = jVar;
            jVarArr[1] = jVar2;
            jVarArr[2] = jVar3;
            jVarArr[3] = jVar4;
        } else {
            jVarArr[0] = jVar2;
            jVarArr[1] = jVar3;
            jVarArr[2] = jVar4;
            jVarArr[3] = jVar;
        }
        return jVarArr;
    }

    public final j[] i(j[] jVarArr) {
        j jVar = jVarArr[0];
        j jVar2 = jVarArr[1];
        j jVar3 = jVarArr[2];
        j jVar4 = jVarArr[3];
        int iJ = j(jVar, jVar4) + 1;
        j jVarH = h(jVar, jVar2, (j(jVar3, jVar4) + 1) << 2);
        j jVarH2 = h(jVar3, jVar2, iJ << 2);
        int iJ2 = j(jVarH, jVar4) + 1;
        int iJ3 = j(jVarH2, jVar4) + 1;
        if ((iJ2 & 1) == 1) {
            iJ2++;
        }
        if ((iJ3 & 1) == 1) {
            iJ3++;
        }
        float fC = (((jVar.c() + jVar2.c()) + jVar3.c()) + jVar4.c()) / 4.0f;
        float fD = (((jVar.d() + jVar2.d()) + jVar3.d()) + jVar4.d()) / 4.0f;
        j jVarF = f(jVar, fC, fD);
        j jVarF2 = f(jVar2, fC, fD);
        j jVarF3 = f(jVar3, fC, fD);
        j jVarF4 = f(jVar4, fC, fD);
        int i = iJ3 << 2;
        int i2 = iJ2 << 2;
        return new j[]{h(h(jVarF, jVarF2, i), jVarF4, i2), h(h(jVarF2, jVarF, i), jVarF3, i2), h(h(jVarF3, jVarF4, i), jVarF2, i2), h(h(jVarF4, jVarF3, i), jVarF, i2)};
    }

    public static b g(b bVar, j jVar, j jVar2, j jVar3, j jVar4, int i, int i2) throws NotFoundException {
        float f = i - 0.5f;
        float f2 = i2 - 0.5f;
        return h.b().c(bVar, i, i2, 0.5f, 0.5f, f, 0.5f, f, f2, 0.5f, f2, jVar.c(), jVar.d(), jVar4.c(), jVar4.d(), jVar3.c(), jVar3.d(), jVar2.c(), jVar2.d());
    }

    public f b() throws NotFoundException {
        int iMax;
        int i;
        j[] jVarArrD = d(c(this.b.c()));
        j jVarA = a(jVarArrD);
        jVarArrD[3] = jVarA;
        if (jVarA == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        j[] jVarArrI = i(jVarArrD);
        j jVar = jVarArrI[0];
        j jVar2 = jVarArrI[1];
        j jVar3 = jVarArrI[2];
        j jVar4 = jVarArrI[3];
        int iJ = j(jVar, jVar4) + 1;
        int iJ2 = j(jVar3, jVar4) + 1;
        if ((iJ & 1) == 1) {
            iJ++;
        }
        if ((iJ2 & 1) == 1) {
            iJ2++;
        }
        if (iJ * 4 >= iJ2 * 7 || iJ2 * 4 >= iJ * 7) {
            iMax = iJ;
            i = iJ2;
        } else {
            iMax = Math.max(iJ, iJ2);
            i = iMax;
        }
        return new f(g(this.a, jVar, jVar2, jVar3, jVar4, iMax, i), new j[]{jVar, jVar2, jVar3, jVar4});
    }

    public final int j(j jVar, j jVar2) {
        int iC = (int) jVar.c();
        int iD = (int) jVar.d();
        int iC2 = (int) jVar2.c();
        int iD2 = (int) jVar2.d();
        int i = 0;
        boolean z = Math.abs(iD2 - iD) > Math.abs(iC2 - iC);
        if (z) {
            iD = iC;
            iC = iD;
            iD2 = iC2;
            iC2 = iD2;
        }
        int iAbs = Math.abs(iC2 - iC);
        int iAbs2 = Math.abs(iD2 - iD);
        int i2 = (-iAbs) / 2;
        int i3 = iD < iD2 ? 1 : -1;
        int i5 = iC >= iC2 ? -1 : 1;
        boolean zD = this.a.d(z ? iD : iC, z ? iC : iD);
        while (iC != iC2) {
            boolean zD2 = this.a.d(z ? iD : iC, z ? iC : iD);
            if (zD2 != zD) {
                i++;
                zD = zD2;
            }
            i2 += iAbs2;
            if (i2 > 0) {
                if (iD == iD2) {
                    break;
                }
                iD += i3;
                i2 -= iAbs;
            }
            iC += i5;
        }
        return i;
    }

    public a(b bVar) throws NotFoundException {
        this.a = bVar;
        this.b = new b6.b(bVar);
    }

    public static j f(j jVar, float f, float f2) {
        float f3;
        float f5;
        float fC = jVar.c();
        float fD = jVar.d();
        if (fC < f) {
            f3 = fC - 1.0f;
        } else {
            f3 = fC + 1.0f;
        }
        if (fD < f2) {
            f5 = fD - 1.0f;
        } else {
            f5 = fD + 1.0f;
        }
        return new j(f3, f5);
    }

    public static j h(j jVar, j jVar2, int i) {
        float f = i + 1;
        return new j(jVar.c() + ((jVar2.c() - jVar.c()) / f), jVar.d() + ((jVar2.d() - jVar.d()) / f));
    }

    public final boolean e(j jVar) {
        if (jVar.c() >= 0.0f && jVar.c() < this.a.j() && jVar.d() > 0.0f && jVar.d() < this.a.g()) {
            return true;
        }
        return false;
    }
}
