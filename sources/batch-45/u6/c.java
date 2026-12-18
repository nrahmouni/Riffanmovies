package u6;

import a6.f;
import a6.h;
import a6.j;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.qrcode.detector.FinderPatternFinder;
import java.util.Map;
import w5.k;

/* JADX INFO: compiled from: Detector.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class c {
    public final a6.b a;
    public k b;

    public final a f(float f, int i, int i2, float f2) throws NotFoundException {
        int i3 = (int) (f2 * f);
        int iMax = Math.max(0, i - i3);
        int iMin = Math.min(this.a.j() - 1, i + i3) - iMax;
        float f3 = 3.0f * f;
        if (iMin < f3) {
            throw NotFoundException.getNotFoundInstance();
        }
        int iMax2 = Math.max(0, i2 - i3);
        int iMin2 = Math.min(this.a.g() - 1, i2 + i3) - iMax2;
        if (iMin2 >= f3) {
            return new b(this.a, iMax, iMax2, iMin, iMin2, f, this.b).c();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static j d(w5.j jVar, w5.j jVar2, w5.j jVar3, w5.j jVar4, int i) {
        float fC;
        float fD;
        float f;
        float f2 = i - 3.5f;
        if (jVar4 != null) {
            fC = jVar4.c();
            fD = jVar4.d();
            f = f2 - 3.0f;
        } else {
            fC = (jVar2.c() - jVar.c()) + jVar3.c();
            fD = (jVar2.d() - jVar.d()) + jVar3.d();
            f = f2;
        }
        return j.b(3.5f, 3.5f, f2, 3.5f, f, f, 3.5f, f2, jVar.c(), jVar.d(), jVar2.c(), jVar2.d(), fC, fD, jVar3.c(), jVar3.d());
    }

    public final f e(Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        this.b = map == null ? null : (k) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        return g(new FinderPatternFinder(this.a, this.b).g(map));
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0089 */
    /* JADX WARN: Code duplicated, block: B:43:0x0090 */
    public final float i(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = 1;
        boolean z = Math.abs(i4 - i2) > Math.abs(i3 - i);
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int iAbs = Math.abs(i7 - i5);
        int iAbs2 = Math.abs(i8 - i6);
        int i11 = 2;
        int i12 = (-iAbs) / 2;
        int i13 = i5 < i7 ? 1 : -1;
        int i14 = i6 < i8 ? 1 : -1;
        int i15 = i7 + i13;
        int i16 = i5;
        int i17 = i6;
        int i18 = 0;
        while (i16 != i15) {
            if ((i18 == i10 ? i10 : 0) == (this.a.d(z ? i17 : i16, z ? i16 : i17) ? 1 : 0)) {
                if (i18 == 2) {
                    return b6.a.b(i16, i17, i5, i6);
                }
                i18++;
            }
            i12 += iAbs2;
            if (i12 > 0) {
                if (i17 == i8) {
                    i9 = 2;
                    if (i18 == i9) {
                        return b6.a.b(i15, i8, i5, i6);
                    }
                    return Float.NaN;
                }
                i17 += i14;
                i12 -= iAbs;
            }
            i16 += i13;
            i15 = i15;
            z = z;
            i10 = 1;
            i11 = 2;
        }
        i15 = i15;
        i9 = i11;
        if (i18 == i9) {
            return b6.a.b(i15, i8, i5, i6);
        }
        return Float.NaN;
    }

    public c(a6.b bVar) {
        this.a = bVar;
    }

    public static int c(w5.j jVar, w5.j jVar2, w5.j jVar3, float f) throws NotFoundException {
        int iC = ((b6.a.c(w5.j.b(jVar, jVar2) / f) + b6.a.c(w5.j.b(jVar, jVar3) / f)) / 2) + 7;
        int i = iC & 3;
        if (i != 0) {
            if (i != 2) {
                if (i == 3) {
                    throw NotFoundException.getNotFoundInstance();
                }
                return iC;
            }
            return iC - 1;
        }
        return iC + 1;
    }

    public static a6.b h(a6.b bVar, j jVar, int i) throws NotFoundException {
        return h.b().d(bVar, i, i, jVar);
    }

    public final float a(w5.j jVar, w5.j jVar2, w5.j jVar3) {
        return (b(jVar, jVar2) + b(jVar, jVar3)) / 2.0f;
    }

    public final float b(w5.j jVar, w5.j jVar2) {
        float fJ = j((int) jVar.c(), (int) jVar.d(), (int) jVar2.c(), (int) jVar2.d());
        float fJ2 = j((int) jVar2.c(), (int) jVar2.d(), (int) jVar.c(), (int) jVar.d());
        if (Float.isNaN(fJ)) {
            return fJ2 / 7.0f;
        }
        if (Float.isNaN(fJ2)) {
            return fJ / 7.0f;
        }
        return (fJ + fJ2) / 14.0f;
    }

    public final f g(e eVar) throws NotFoundException, FormatException {
        w5.j[] jVarArr;
        d dVarB = eVar.b();
        d dVarC = eVar.c();
        d dVarA = eVar.a();
        float fA = a(dVarB, dVarC, dVarA);
        if (fA >= 1.0f) {
            int iC = c(dVarB, dVarC, dVarA, fA);
            t6.f fVarG = t6.f.g(iC);
            int iE = fVarG.e() - 7;
            a aVarF = null;
            if (fVarG.d().length > 0) {
                float fC = (dVarC.c() - dVarB.c()) + dVarA.c();
                float fD = (dVarC.d() - dVarB.d()) + dVarA.d();
                float f = 1.0f - (3.0f / iE);
                int iC2 = (int) (dVarB.c() + ((fC - dVarB.c()) * f));
                int iD = (int) (dVarB.d() + (f * (fD - dVarB.d())));
                for (int i = 4; i <= 16; i <<= 1) {
                    try {
                        aVarF = f(fA, iC2, iD, i);
                        break;
                    } catch (NotFoundException unused) {
                    }
                }
            }
            a6.b bVarH = h(this.a, d(dVarB, dVarC, dVarA, aVarF, iC), iC);
            if (aVarF == null) {
                jVarArr = new w5.j[]{dVarA, dVarB, dVarC};
            } else {
                jVarArr = new w5.j[]{dVarA, dVarB, dVarC, aVarF};
            }
            return new f(bVarH, jVarArr);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final float j(int i, int i2, int i3, int i4) {
        float fJ;
        float fG;
        float fI = i(i, i2, i3, i4);
        int iJ = i - (i3 - i);
        int iG = 0;
        if (iJ < 0) {
            fJ = i / (i - iJ);
            iJ = 0;
        } else if (iJ >= this.a.j()) {
            fJ = ((this.a.j() - 1) - i) / (iJ - i);
            iJ = this.a.j() - 1;
        } else {
            fJ = 1.0f;
        }
        float f = i2;
        int i5 = (int) (f - ((i4 - i2) * fJ));
        if (i5 < 0) {
            fG = f / (i2 - i5);
        } else if (i5 >= this.a.g()) {
            fG = ((this.a.g() - 1) - i2) / (i5 - i2);
            iG = this.a.g() - 1;
        } else {
            iG = i5;
            fG = 1.0f;
        }
        return (fI + i(i, i2, (int) (i + ((iJ - i) * fG)), iG)) - 1.0f;
    }
}
