package o6;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.pdf417.decoder.DecodedBitStreamParser;
import java.lang.reflect.Array;
import java.util.ArrayList;
import w5.j;

/* JADX INFO: compiled from: PDF417ScanningDecoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class i {
    public static final p6.a a = new p6.a();

    public static c a(g gVar) throws NotFoundException {
        int[] iArrJ;
        if (gVar == null || (iArrJ = gVar.j()) == null) {
            return null;
        }
        int iP = p(iArrJ);
        int i = 0;
        int i2 = 0;
        for (int i3 : iArrJ) {
            i2 += iP - i3;
            if (i3 > 0) {
                break;
            }
        }
        d[] dVarArrD = gVar.d();
        for (int i4 = 0; i2 > 0 && dVarArrD[i4] == null; i4++) {
            i2--;
        }
        for (int length = iArrJ.length - 1; length >= 0; length--) {
            int i5 = iArrJ[length];
            i += iP - i5;
            if (i5 > 0) {
                break;
            }
        }
        for (int length2 = dVarArrD.length - 1; i > 0 && dVarArrD[length2] == null; length2--) {
            i--;
        }
        return gVar.a().a(i2, i, gVar.k());
    }

    public static void b(e eVar, b[][] bVarArr) throws NotFoundException {
        b bVar = bVarArr[0][1];
        int[] iArrA = bVar.a();
        int iJ = (eVar.j() * eVar.l()) - r(eVar.k());
        if (iArrA.length == 0) {
            if (iJ <= 0 || iJ > 928) {
                throw NotFoundException.getNotFoundInstance();
            }
            bVar.b(iJ);
            return;
        }
        if (iArrA[0] == iJ || iJ <= 0 || iJ > 928) {
            return;
        }
        bVar.b(iJ);
    }

    public static boolean d(int i, int i2, int i3) {
        return i2 + (-2) <= i && i <= i3 + 2;
    }

    public static a6.d h(int i, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4) throws ChecksumException, FormatException {
        int length = iArr3.length;
        int[] iArr5 = new int[length];
        int i2 = 100;
        while (true) {
            int i3 = i2 - 1;
            if (i2 <= 0) {
                throw ChecksumException.getChecksumInstance();
            }
            for (int i4 = 0; i4 < length; i4++) {
                iArr[iArr3[i4]] = iArr4[i4][iArr5[i4]];
            }
            try {
                return j(iArr, i, iArr2);
            } catch (ChecksumException unused) {
                if (length == 0) {
                    throw ChecksumException.getChecksumInstance();
                }
                for (int i5 = 0; i5 < length; i5++) {
                    int i6 = iArr5[i5];
                    if (i6 < iArr4[i5].length - 1) {
                        iArr5[i5] = i6 + 1;
                        break;
                    }
                    iArr5[i5] = 0;
                    if (i5 == length - 1) {
                        throw ChecksumException.getChecksumInstance();
                    }
                }
                i2 = i3;
            }
        }
    }

    public static a6.d j(int[] iArr, int i, int[] iArr2) throws ChecksumException, FormatException {
        if (iArr.length == 0) {
            throw FormatException.getFormatInstance();
        }
        int i2 = 1 << (i + 1);
        int iE = e(iArr, iArr2, i2);
        w(iArr, i2);
        a6.d dVarB = DecodedBitStreamParser.b(iArr, String.valueOf(i));
        dVarB.k(Integer.valueOf(iE));
        dVarB.j(Integer.valueOf(iArr2.length));
        return dVarB;
    }

    public static a l(g gVar, g gVar2) {
        a aVarI;
        a aVarI2;
        if (gVar == null || (aVarI = gVar.i()) == null) {
            if (gVar2 == null) {
                return null;
            }
            return gVar2.i();
        }
        if (gVar2 == null || (aVarI2 = gVar2.i()) == null || aVarI.a() == aVarI2.a() || aVarI.b() == aVarI2.b() || aVarI.c() == aVarI2.c()) {
            return aVarI;
        }
        return null;
    }

    public static int o(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }

    public static int p(int[] iArr) {
        int iMax = -1;
        for (int i : iArr) {
            iMax = Math.max(iMax, i);
        }
        return iMax;
    }

    public static int r(int i) {
        return 2 << i;
    }

    public static e v(g gVar, g gVar2) throws NotFoundException {
        a aVarL;
        if ((gVar == null && gVar2 == null) || (aVarL = l(gVar, gVar2)) == null) {
            return null;
        }
        return new e(aVarL, c.j(a(gVar), a(gVar2)));
    }

    public static void w(int[] iArr, int i) throws FormatException {
        if (iArr.length < 4) {
            throw FormatException.getFormatInstance();
        }
        int i2 = iArr[0];
        if (i2 > iArr.length) {
            throw FormatException.getFormatInstance();
        }
        if (i2 == 0) {
            if (i >= iArr.length) {
                throw FormatException.getFormatInstance();
            }
            iArr[0] = iArr.length - i;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0011 */
    /* JADX WARN: Code duplicated, block: B:14:0x0017 */
    /* JADX WARN: Code duplicated, block: B:17:0x0020 */
    /* JADX WARN: Code duplicated, block: B:21:0x001f */
    /* JADX WARN: Code duplicated, block: B:24:0x0022 */
    public static int c(a6.b bVar, int i, int i2, boolean z, int i3, int i4) {
        int i5 = z ? -1 : 1;
        int i6 = i3;
        for (int i7 = 0; i7 < 2; i7++) {
            while (true) {
                if (!z) {
                    if (i6 >= i2) {
                        break;
                    }
                    if (z == bVar.d(i6, i4)) {
                        break;
                        break;
                    }
                    if (Math.abs(i3 - i6) > 2) {
                        return i3;
                    }
                    i6 += i5;
                } else {
                    if (i6 < i) {
                        break;
                    }
                    if (z == bVar.d(i6, i4)) {
                        break;
                    }
                    if (Math.abs(i3 - i6) > 2) {
                        return i3;
                    }
                    i6 += i5;
                }
            }
            i5 = -i5;
            z = !z;
        }
        return i6;
    }

    public static int e(int[] iArr, int[] iArr2, int i) throws ChecksumException {
        if ((iArr2 == null || iArr2.length <= (i / 2) + 3) && i >= 0 && i <= 512) {
            return a.a(iArr, i, iArr2);
        }
        throw ChecksumException.getChecksumInstance();
    }

    public static a6.d i(a6.b bVar, j jVar, j jVar2, j jVar3, j jVar4, int i, int i2) throws NotFoundException, ChecksumException, FormatException {
        int i3;
        int i4;
        int i5;
        c cVar = new c(bVar, jVar, jVar2, jVar3, jVar4);
        g gVarS = null;
        g gVarS2 = null;
        boolean z = true;
        while (true) {
            c cVar2 = cVar;
            if (jVar != null) {
                gVarS = s(bVar, cVar2, jVar, true, i, i2);
            }
            if (jVar3 != null) {
                gVarS2 = s(bVar, cVar2, jVar3, false, i, i2);
            }
            e eVarV = v(gVarS, gVarS2);
            if (eVarV == null) {
                throw NotFoundException.getNotFoundInstance();
            }
            cVar = eVarV.m();
            if (!z || cVar == null || (cVar.g() >= cVar2.g() && cVar.e() <= cVar2.e())) {
                eVarV.p(cVar2);
                int iJ = eVarV.j() + 1;
                eVarV.q(0, gVarS);
                eVarV.q(iJ, gVarS2);
                boolean z2 = gVarS != null;
                int iMin = i;
                int iMax = i2;
                for (int i6 = 1; i6 <= iJ; i6++) {
                    int i7 = z2 ? i6 : iJ - i6;
                    if (eVarV.n(i7) == null) {
                        f gVar = (i7 == 0 || i7 == iJ) ? new g(cVar2, i7 == 0) : new f(cVar2);
                        eVarV.q(i7, gVar);
                        int i8 = -1;
                        int iG = cVar2.g();
                        int i9 = -1;
                        while (iG <= cVar2.e()) {
                            int iT = t(eVarV, i7, iG, z2);
                            if (iT < 0 || iT > cVar2.d()) {
                                if (i9 != i8) {
                                    i5 = i9;
                                } else {
                                    i3 = iG;
                                    i4 = i8;
                                }
                                i9 = i9;
                                iG = i3 + 1;
                                i8 = i4;
                            } else {
                                i5 = iT;
                            }
                            int i10 = iG;
                            i4 = i8;
                            d dVarK = k(bVar, cVar2.f(), cVar2.d(), z2, i5, i10, iMin, iMax);
                            i3 = i10;
                            if (dVarK != null) {
                                gVar.f(i3, dVarK);
                                iMin = Math.min(iMin, dVarK.f());
                                iMax = Math.max(iMax, dVarK.f());
                                i9 = i5;
                            } else {
                                i9 = i9;
                            }
                            iG = i3 + 1;
                            i8 = i4;
                        }
                    }
                }
                return g(eVarV);
            }
            z = false;
        }
    }

    public static int[] m(int i) {
        int[] iArr = new int[8];
        int i2 = 0;
        int i3 = 7;
        while (true) {
            int i4 = i & 1;
            if (i4 != i2) {
                i3--;
                if (i3 < 0) {
                    return iArr;
                }
                i2 = i4;
            }
            iArr[i3] = iArr[i3] + 1;
            i >>= 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0013 */
    /* JADX WARN: Code duplicated, block: B:12:0x0015 */
    /* JADX WARN: Code duplicated, block: B:28:0x0027 */
    /* JADX WARN: Code duplicated, block: B:29:0x0022 */
    /* JADX WARN: Code duplicated, block: B:30:0x001b */
    public static int[] q(a6.b bVar, int i, int i2, boolean z, int i3, int i4) {
        int[] iArr = new int[8];
        int i5 = z ? 1 : -1;
        int i6 = 0;
        boolean z2 = z;
        while (true) {
            if (!z) {
                if (i3 < i) {
                    break;
                }
                if (i6 < 8) {
                    break;
                    break;
                }
                if (bVar.d(i3, i4) == z2) {
                    iArr[i6] = iArr[i6] + 1;
                    i3 += i5;
                } else {
                    i6++;
                    z2 = !z2;
                }
            } else {
                if (i3 >= i2) {
                    break;
                }
                if (i6 < 8) {
                    break;
                }
                if (bVar.d(i3, i4) == z2) {
                    iArr[i6] = iArr[i6] + 1;
                    i3 += i5;
                } else {
                    i6++;
                    z2 = !z2;
                }
            }
        }
        if (i6 != 8) {
            if (z) {
                i = i2;
            }
            if (i3 != i || i6 != 7) {
                return null;
            }
        }
        return iArr;
    }

    public static g s(a6.b bVar, c cVar, j jVar, boolean z, int i, int i2) {
        g gVar = new g(cVar, z);
        int i3 = 0;
        while (i3 < 2) {
            int i4 = i3 == 0 ? 1 : -1;
            int iC = (int) jVar.c();
            for (int iD = (int) jVar.d(); iD <= cVar.e() && iD >= cVar.g(); iD += i4) {
                d dVarK = k(bVar, 0, bVar.j(), z, iC, iD, i, i2);
                if (dVarK != null) {
                    gVar.f(iD, dVarK);
                    iC = z ? dVarK.d() : dVarK.b();
                }
            }
            i3++;
        }
        return gVar;
    }

    public static int t(e eVar, int i, int i2, boolean z) {
        int i3 = z ? 1 : -1;
        int i4 = i - i3;
        d dVarB = u(eVar, i4) ? eVar.n(i4).b(i2) : null;
        if (dVarB != null) {
            return z ? dVarB.b() : dVarB.d();
        }
        d dVarC = eVar.n(i).c(i2);
        if (dVarC != null) {
            return z ? dVarC.d() : dVarC.b();
        }
        if (u(eVar, i4)) {
            dVarC = eVar.n(i4).c(i2);
        }
        if (dVarC != null) {
            return z ? dVarC.b() : dVarC.d();
        }
        int i5 = 0;
        while (true) {
            i -= i3;
            if (!u(eVar, i)) {
                c cVarM = eVar.m();
                return z ? cVarM.f() : cVarM.d();
            }
            for (d dVar : eVar.n(i).d()) {
                if (dVar != null) {
                    return (z ? dVar.b() : dVar.d()) + (i3 * i5 * (dVar.b() - dVar.d()));
                }
            }
            i5++;
        }
    }

    public static boolean u(e eVar, int i) {
        return i >= 0 && i <= eVar.j() + 1;
    }

    public static b[][] f(e eVar) {
        int iC;
        b[][] bVarArr = (b[][]) Array.newInstance((Class<?>) b.class, eVar.l(), eVar.j() + 2);
        for (b[] bVarArr2 : bVarArr) {
            int i = 0;
            while (true) {
                if (i < bVarArr2.length) {
                    bVarArr2[i] = new b();
                    i++;
                }
            }
        }
        int i2 = 0;
        for (f fVar : eVar.o()) {
            if (fVar != null) {
                for (d dVar : fVar.d()) {
                    if (dVar != null && (iC = dVar.c()) >= 0 && iC < bVarArr.length) {
                        bVarArr[iC][i2].b(dVar.e());
                    }
                }
            }
            i2++;
        }
        return bVarArr;
    }

    public static a6.d g(e eVar) throws NotFoundException, ChecksumException, FormatException {
        b[][] bVarArrF = f(eVar);
        b(eVar, bVarArrF);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[eVar.l() * eVar.j()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i = 0; i < eVar.l(); i++) {
            int i2 = 0;
            while (i2 < eVar.j()) {
                int i3 = i2 + 1;
                int[] iArrA = bVarArrF[i][i3].a();
                int iJ = (eVar.j() * i) + i2;
                if (iArrA.length == 0) {
                    arrayList.add(Integer.valueOf(iJ));
                } else if (iArrA.length == 1) {
                    iArr[iJ] = iArrA[0];
                } else {
                    arrayList3.add(Integer.valueOf(iJ));
                    arrayList2.add(iArrA);
                }
                i2 = i3;
            }
        }
        int size = arrayList2.size();
        int[][] iArr2 = new int[size][];
        for (int i4 = 0; i4 < size; i4++) {
            iArr2[i4] = (int[]) arrayList2.get(i4);
        }
        return h(eVar.k(), iArr, n6.a.b(arrayList), n6.a.b(arrayList3), iArr2);
    }

    public static d k(a6.b bVar, int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
        int i7;
        int iD;
        int iA;
        int iC = c(bVar, i, i2, z, i3, i4);
        int[] iArrQ = q(bVar, i, i2, z, iC, i4);
        if (iArrQ == null) {
            return null;
        }
        int iD2 = b6.a.d(iArrQ);
        if (z) {
            i7 = iC + iD2;
        } else {
            for (int i8 = 0; i8 < iArrQ.length / 2; i8++) {
                int i9 = iArrQ[i8];
                iArrQ[i8] = iArrQ[(iArrQ.length - 1) - i8];
                iArrQ[(iArrQ.length - 1) - i8] = i9;
            }
            iC -= iD2;
            i7 = iC;
        }
        if (!d(iD2, i5, i6) || (iA = n6.a.a((iD = h.d(iArrQ)))) == -1) {
            return null;
        }
        return new d(iC, i7, n(iD), iA);
    }

    public static int n(int i) {
        return o(m(i));
    }
}
