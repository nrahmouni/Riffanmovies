package com.google.zxing.qrcode.detector;

import a6.b;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import u6.d;
import u6.e;
import w5.j;
import w5.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class FinderPatternFinder {
    public static final EstimatedModuleComparator f = new EstimatedModuleComparator();
    public final b a;
    public boolean c;
    public final k e;
    public final List<d> b = new ArrayList();
    public final int[] d = new int[5];

    public static final class EstimatedModuleComparator implements Serializable, Comparator<d> {
        private EstimatedModuleComparator() {
        }

        @Override // java.util.Comparator
        public int compare(d dVar, d dVar2) {
            return Float.compare(dVar.i(), dVar2.i());
        }
    }

    public static float a(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static void e(int[] iArr) {
        Arrays.fill(iArr, 0);
    }

    public static void f(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }

    public static boolean i(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = iArr[i2];
            if (i3 == 0) {
                return false;
            }
            i += i3;
        }
        if (i < 7) {
            return false;
        }
        float f2 = i / 7.0f;
        float f3 = f2 / 2.0f;
        return Math.abs(f2 - ((float) iArr[0])) < f3 && Math.abs(f2 - ((float) iArr[1])) < f3 && Math.abs((f2 * 3.0f) - ((float) iArr[2])) < 3.0f * f3 && Math.abs(f2 - ((float) iArr[3])) < f3 && Math.abs(f2 - ((float) iArr[4])) < f3;
    }

    public static boolean j(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = iArr[i2];
            if (i3 == 0) {
                return false;
            }
            i += i3;
        }
        if (i < 7) {
            return false;
        }
        float f2 = i / 7.0f;
        float f3 = f2 / 1.333f;
        return Math.abs(f2 - ((float) iArr[0])) < f3 && Math.abs(f2 - ((float) iArr[1])) < f3 && Math.abs((f2 * 3.0f) - ((float) iArr[2])) < 3.0f * f3 && Math.abs(f2 - ((float) iArr[3])) < f3 && Math.abs(f2 - ((float) iArr[4])) < f3;
    }

    public final e g(Map<DecodeHintType, ?> map) throws NotFoundException {
        boolean z = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        int iG = this.a.g();
        int iJ = this.a.j();
        int i = (iG * 3) / 388;
        if (i < 3 || z) {
            i = 3;
        }
        int[] iArr = new int[5];
        int i2 = i - 1;
        boolean zM = false;
        while (i2 < iG && !zM) {
            e(iArr);
            int i3 = 0;
            int i4 = 0;
            while (i3 < iJ) {
                if (this.a.d(i3, i2)) {
                    if ((i4 & 1) == 1) {
                        i4++;
                    }
                    iArr[i4] = iArr[i4] + 1;
                } else if ((i4 & 1) != 0) {
                    iArr[i4] = iArr[i4] + 1;
                } else if (i4 != 4) {
                    i4++;
                    iArr[i4] = iArr[i4] + 1;
                } else if (i(iArr) && l(iArr, i2, i3)) {
                    if (this.c) {
                        zM = m();
                    } else {
                        int iH = h();
                        int i5 = iArr[2];
                        if (iH > i5) {
                            i2 += (iH - i5) - 2;
                            i3 = iJ - 1;
                        }
                    }
                    e(iArr);
                    i4 = 0;
                    i = 2;
                } else {
                    f(iArr);
                    i4 = 3;
                }
                i3++;
            }
            if (i(iArr) && l(iArr, i2, iJ)) {
                i = iArr[0];
                if (this.c) {
                    zM = m();
                }
            }
            i2 += i;
        }
        d[] dVarArrN = n();
        j.e(dVarArrN);
        return new e(dVarArrN);
    }

    public final boolean l(int[] iArr, int i, int i2) {
        boolean z = false;
        int i3 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int iA = (int) a(iArr, i2);
        float fD = d(i, iA, iArr[2], i3);
        if (!Float.isNaN(fD)) {
            int i4 = (int) fD;
            float fC = c(iA, i4, iArr[2], i3);
            if (!Float.isNaN(fC) && b(i4, (int) fC)) {
                float f2 = i3 / 7.0f;
                for (int i5 = 0; i5 < this.b.size(); i5++) {
                    d dVar = this.b.get(i5);
                    if (dVar.f(f2, fD, fC)) {
                        this.b.set(i5, dVar.g(fD, fC, f2));
                        z = true;
                        break;
                    }
                }
                if (!z) {
                    d dVar2 = new d(fC, fD, f2);
                    this.b.add(dVar2);
                    k kVar = this.e;
                    if (kVar != null) {
                        kVar.a(dVar2);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final float c(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        b bVar = this.a;
        int iJ = bVar.j();
        int[] iArrK = k();
        int i8 = i;
        while (i8 >= 0 && bVar.d(i8, i2)) {
            iArrK[2] = iArrK[2] + 1;
            i8--;
        }
        if (i8 < 0) {
            return Float.NaN;
        }
        while (i8 >= 0 && !bVar.d(i8, i2)) {
            int i9 = iArrK[1];
            if (i9 > i3) {
                break;
            }
            iArrK[1] = i9 + 1;
            i8--;
        }
        if (i8 >= 0 && iArrK[1] <= i3) {
            while (i8 >= 0 && bVar.d(i8, i2) && (i7 = iArrK[0]) <= i3) {
                iArrK[0] = i7 + 1;
                i8--;
            }
            if (iArrK[0] > i3) {
                return Float.NaN;
            }
            int i10 = i + 1;
            while (i10 < iJ && bVar.d(i10, i2)) {
                iArrK[2] = iArrK[2] + 1;
                i10++;
            }
            if (i10 == iJ) {
                return Float.NaN;
            }
            while (i10 < iJ && !bVar.d(i10, i2) && (i6 = iArrK[3]) < i3) {
                iArrK[3] = i6 + 1;
                i10++;
            }
            if (i10 != iJ && iArrK[3] < i3) {
                while (i10 < iJ && bVar.d(i10, i2) && (i5 = iArrK[4]) < i3) {
                    iArrK[4] = i5 + 1;
                    i10++;
                }
                int i11 = iArrK[4];
                if (i11 < i3 && Math.abs(((((iArrK[0] + iArrK[1]) + iArrK[2]) + iArrK[3]) + i11) - i4) * 5 < i4 && i(iArrK)) {
                    return a(iArrK, i10);
                }
            }
        }
        return Float.NaN;
    }

    public final float d(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        b bVar = this.a;
        int iG = bVar.g();
        int[] iArrK = k();
        int i8 = i;
        while (i8 >= 0 && bVar.d(i2, i8)) {
            iArrK[2] = iArrK[2] + 1;
            i8--;
        }
        if (i8 < 0) {
            return Float.NaN;
        }
        while (i8 >= 0 && !bVar.d(i2, i8)) {
            int i9 = iArrK[1];
            if (i9 > i3) {
                break;
            }
            iArrK[1] = i9 + 1;
            i8--;
        }
        if (i8 >= 0 && iArrK[1] <= i3) {
            while (i8 >= 0 && bVar.d(i2, i8) && (i7 = iArrK[0]) <= i3) {
                iArrK[0] = i7 + 1;
                i8--;
            }
            if (iArrK[0] > i3) {
                return Float.NaN;
            }
            int i10 = i + 1;
            while (i10 < iG && bVar.d(i2, i10)) {
                iArrK[2] = iArrK[2] + 1;
                i10++;
            }
            if (i10 == iG) {
                return Float.NaN;
            }
            while (i10 < iG && !bVar.d(i2, i10) && (i6 = iArrK[3]) < i3) {
                iArrK[3] = i6 + 1;
                i10++;
            }
            if (i10 != iG && iArrK[3] < i3) {
                while (i10 < iG && bVar.d(i2, i10) && (i5 = iArrK[4]) < i3) {
                    iArrK[4] = i5 + 1;
                    i10++;
                }
                int i11 = iArrK[4];
                if (i11 < i3 && Math.abs(((((iArrK[0] + iArrK[1]) + iArrK[2]) + iArrK[3]) + i11) - i4) * 5 < i4 * 2 && i(iArrK)) {
                    return a(iArrK, i10);
                }
            }
        }
        return Float.NaN;
    }

    public final int h() {
        if (this.b.size() <= 1) {
            return 0;
        }
        d dVar = null;
        for (d dVar2 : this.b) {
            if (dVar2.h() >= 2) {
                if (dVar != null) {
                    this.c = true;
                    return ((int) (Math.abs(dVar.c() - dVar2.c()) - Math.abs(dVar.d() - dVar2.d()))) / 2;
                }
                dVar = dVar2;
            }
        }
        return 0;
    }

    public final int[] k() {
        e(this.d);
        return this.d;
    }

    public final boolean m() {
        int size = this.b.size();
        float fAbs = 0.0f;
        float fI = 0.0f;
        int i = 0;
        for (d dVar : this.b) {
            if (dVar.h() >= 2) {
                i++;
                fI += dVar.i();
            }
        }
        if (i < 3) {
            return false;
        }
        float f2 = fI / size;
        Iterator<d> it = this.b.iterator();
        while (it.hasNext()) {
            fAbs += Math.abs(it.next().i() - f2);
        }
        return fAbs <= fI * 0.05f;
    }

    public final d[] n() throws NotFoundException {
        double d;
        if (this.b.size() < 3) {
            throw NotFoundException.getNotFoundInstance();
        }
        this.b.sort(f);
        d[] dVarArr = new d[3];
        int i = 0;
        double d2 = Double.MAX_VALUE;
        while (i < this.b.size() - 2) {
            d dVar = this.b.get(i);
            float fI = dVar.i();
            i++;
            int i2 = i;
            while (i2 < this.b.size() - 1) {
                d dVar2 = this.b.get(i2);
                double dO = o(dVar, dVar2);
                i2++;
                for (int i3 = i2; i3 < this.b.size(); i3++) {
                    d dVar3 = this.b.get(i3);
                    if (dVar3.i() <= 1.4f * fI) {
                        double dO2 = o(dVar2, dVar3);
                        double dO3 = o(dVar, dVar3);
                        if (dO >= dO2) {
                            if (dO2 >= dO3) {
                                d = dO3;
                                dO3 = dO2;
                            } else if (dO < dO3) {
                                d = dO2;
                                dO2 = dO3;
                                dO3 = dO;
                            } else {
                                d = dO2;
                            }
                            dO2 = dO;
                        } else if (dO2 <= dO3) {
                            d = dO;
                            dO2 = dO3;
                            dO3 = dO2;
                        } else if (dO < dO3) {
                            d = dO;
                        } else {
                            d = dO3;
                            dO3 = dO;
                        }
                        double dAbs = Math.abs(dO2 - (dO3 * 2.0d)) + Math.abs(dO2 - (d * 2.0d));
                        if (dAbs < d2) {
                            dVarArr[0] = dVar;
                            dVarArr[1] = dVar2;
                            dVarArr[2] = dVar3;
                            d2 = dAbs;
                        }
                    }
                }
            }
        }
        if (d2 != Double.MAX_VALUE) {
            return dVarArr;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public FinderPatternFinder(b bVar, k kVar) {
        this.a = bVar;
        this.e = kVar;
    }

    public static double o(d dVar, d dVar2) {
        double dC = dVar.c() - dVar2.c();
        double d = dVar.d() - dVar2.d();
        return (dC * dC) + (d * d);
    }

    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int[] iArrK = k();
        int i6 = 0;
        while (i >= i6 && i2 >= i6 && this.a.d(i2 - i6, i - i6)) {
            iArrK[2] = iArrK[2] + 1;
            i6++;
        }
        if (iArrK[2] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && !this.a.d(i2 - i6, i - i6)) {
            iArrK[1] = iArrK[1] + 1;
            i6++;
        }
        if (iArrK[1] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && this.a.d(i2 - i6, i - i6)) {
            iArrK[0] = iArrK[0] + 1;
            i6++;
        }
        if (iArrK[0] == 0) {
            return false;
        }
        int iG = this.a.g();
        int iJ = this.a.j();
        int i7 = 1;
        while (true) {
            int i8 = i + i7;
            if (i8 >= iG || (i5 = i2 + i7) >= iJ || !this.a.d(i5, i8)) {
                break;
            }
            iArrK[2] = iArrK[2] + 1;
            i7++;
        }
        while (true) {
            int i9 = i + i7;
            if (i9 >= iG || (i4 = i2 + i7) >= iJ || this.a.d(i4, i9)) {
                break;
            }
            iArrK[3] = iArrK[3] + 1;
            i7++;
        }
        if (iArrK[3] == 0) {
            return false;
        }
        while (true) {
            int i10 = i + i7;
            if (i10 >= iG || (i3 = i2 + i7) >= iJ || !this.a.d(i3, i10)) {
                break;
            }
            iArrK[4] = iArrK[4] + 1;
            i7++;
        }
        if (iArrK[4] == 0) {
            return false;
        }
        return j(iArrK);
    }
}
