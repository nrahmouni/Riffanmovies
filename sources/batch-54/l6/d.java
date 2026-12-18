package l6;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import j6.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k6.f;
import m6.j;
import me.goldze.mvvmhabit.R$styleable;
import w5.i;

/* JADX INFO: compiled from: RSSExpandedReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class d extends k6.a {
    public static final int[] k = {7, 5, 4, 3, 1};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f23l = {4, 20, 52, 104, 204};
    public static final int[] m = {0, 348, 1388, 2948, 3988};
    public static final int[][] n = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};
    public static final int[][] o = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, 143, 7, 21, 63}, new int[]{189, 145, 13, 39, 117, 140, 209, 205}, new int[]{193, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, 186, 136, 197, 169, 85, 44, 132}, new int[]{185, 133, 188, 142, 4, 12, 36, 108}, new int[]{113, 128, 173, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, 158, 52, 156}, new int[]{46, 138, 203, 187, 139, 206, 196, 166}, new int[]{76, 17, 51, 153, 37, 111, 122, 155}, new int[]{43, 129, 176, 106, 107, 110, 119, 146}, new int[]{16, 48, 144, 10, 30, 90, 59, 177}, new int[]{109, 116, 137, 200, 178, 112, R$styleable.AppCompatTheme_windowMinWidthMinor, 164}, new int[]{70, 210, 208, 202, 184, 130, 179, 115}, new int[]{134, 191, 151, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, 198, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, 154, 40}, new int[]{120, 149, 25, 75, 14, 42, R$styleable.AppCompatTheme_windowNoTitle, 167}, new int[]{79, 26, 78, 23, 69, 207, 199, 175}, new int[]{103, 98, 83, 38, 114, 131, 182, R$styleable.AppCompatTheme_windowMinWidthMajor}, new int[]{161, 61, 183, 127, 170, 88, 53, 159}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, 135, 194, 160, 58, 174, 100, 89}};
    public static final int[][] p = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};
    public final List<b> g = new ArrayList(11);
    public final List<c> h = new ArrayList();
    public final int[] i = new int[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f24j;

    public static void F(int[] iArr) {
        int length = iArr.length;
        for (int i = 0; i < length / 2; i++) {
            int i2 = iArr[i];
            int i3 = (length - i) - 1;
            iArr[i] = iArr[i3];
            iArr[i3] = i2;
        }
    }

    public final k6.c C(a6.a aVar, int i, boolean z) {
        int i2;
        int i3;
        int i4;
        if (z) {
            int i5 = this.i[0] - 1;
            while (i5 >= 0 && !aVar.g(i5)) {
                i5--;
            }
            int i6 = i5 + 1;
            int[] iArr = this.i;
            i4 = iArr[0] - i6;
            i2 = iArr[1];
            i3 = i6;
        } else {
            int[] iArr2 = this.i;
            int i7 = iArr2[0];
            int iK = aVar.k(iArr2[1] + 1);
            i2 = iK;
            i3 = i7;
            i4 = iK - this.i[1];
        }
        int[] iArrI = i();
        System.arraycopy(iArrI, 0, iArrI, 1, iArrI.length - 1);
        iArrI[0] = i4;
        try {
            return new k6.c(k6.a.p(iArrI, n), new int[]{i3, i2}, i3, i2, i);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    public final void G(int i) {
        boolean zC;
        int i2 = 0;
        boolean zC2 = false;
        while (true) {
            if (i2 >= this.h.size()) {
                zC = false;
                break;
            }
            c cVar = this.h.get(i2);
            if (cVar.b() > i) {
                zC = cVar.c(this.g);
                break;
            } else {
                zC2 = cVar.c(this.g);
                i2++;
            }
        }
        if (zC || zC2 || A(this.g, this.h)) {
            return;
        }
        this.h.add(i2, new c(this.g, i, false));
        D(this.g, this.h);
    }

    public k6.b v(a6.a aVar, k6.c cVar, boolean z, boolean z2) throws NotFoundException {
        int[] iArrH = h();
        Arrays.fill(iArrH, 0);
        if (z2) {
            q.f(aVar, cVar.b()[0], iArrH);
        } else {
            q.e(aVar, cVar.b()[1], iArrH);
            int i = 0;
            for (int length = iArrH.length - 1; i < length; length--) {
                int i2 = iArrH[i];
                iArrH[i] = iArrH[length];
                iArrH[length] = i2;
                i++;
            }
        }
        float fD = b6.a.d(iArrH) / 17.0f;
        float f = (cVar.b()[1] - cVar.b()[0]) / 15.0f;
        if (Math.abs(fD - f) / f > 0.3f) {
            throw NotFoundException.getNotFoundInstance();
        }
        int[] iArrL = l();
        int[] iArrJ = j();
        float[] fArrM = m();
        float[] fArrK = k();
        for (int i3 = 0; i3 < iArrH.length; i3++) {
            float f2 = (iArrH[i3] * 1.0f) / fD;
            int i4 = (int) (0.5f + f2);
            if (i4 <= 0) {
                if (f2 < 0.3f) {
                    throw NotFoundException.getNotFoundInstance();
                }
                i4 = 1;
            } else if (i4 > 8) {
                if (f2 > 8.7f) {
                    throw NotFoundException.getNotFoundInstance();
                }
                i4 = 8;
            }
            int i5 = i3 / 2;
            if ((i3 & 1) == 0) {
                iArrL[i5] = i4;
                fArrM[i5] = f2 - i4;
            } else {
                iArrJ[i5] = i4;
                fArrK[i5] = f2 - i4;
            }
        }
        q(17);
        int iC = (((cVar.c() * 4) + (z ? 0 : 2)) + (!z2 ? 1 : 0)) - 1;
        int i6 = 0;
        int i7 = 0;
        for (int length2 = iArrL.length - 1; length2 >= 0; length2--) {
            if (z(cVar, z, z2)) {
                i6 += iArrL[length2] * o[iC][length2 * 2];
            }
            i7 += iArrL[length2];
        }
        int i8 = 0;
        for (int length3 = iArrJ.length - 1; length3 >= 0; length3--) {
            if (z(cVar, z, z2)) {
                i8 += iArrJ[length3] * o[iC][(length3 * 2) + 1];
            }
        }
        int i9 = i6 + i8;
        if ((i7 & 1) != 0 || i7 > 13 || i7 < 4) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i10 = (13 - i7) / 2;
        int i11 = k[i10];
        return new k6.b((f.b(iArrL, i11, true) * f23l[i10]) + f.b(iArrJ, 9 - i11, false) + m[i10], i9);
    }

    public List<b> w(int i, a6.a aVar) throws NotFoundException {
        boolean z = false;
        while (!z) {
            try {
                List<b> list = this.g;
                list.add(E(aVar, list, i));
            } catch (NotFoundException e) {
                if (this.g.isEmpty()) {
                    throw e;
                }
                z = true;
            }
        }
        if (r()) {
            return this.g;
        }
        boolean z2 = !this.h.isEmpty();
        G(i);
        if (z2) {
            List<b> listT = t(false);
            if (listT != null) {
                return listT;
            }
            List<b> listT2 = t(true);
            if (listT2 != null) {
                return listT2;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static boolean B(List<b> list) {
        boolean z;
        for (int[] iArr : p) {
            if (list.size() <= iArr.length) {
                int i = 0;
                while (true) {
                    if (i >= list.size()) {
                        z = true;
                        break;
                    }
                    if (list.get(i).a().c() != iArr[i]) {
                        z = false;
                        break;
                    }
                    i++;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    public i b(int i, a6.a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        this.g.clear();
        this.f24j = false;
        try {
            return u(w(i, aVar));
        } catch (NotFoundException unused) {
            this.g.clear();
            this.f24j = true;
            return u(w(i, aVar));
        }
    }

    public final boolean r() {
        b bVar = this.g.get(0);
        k6.b bVarB = bVar.b();
        k6.b bVarC = bVar.c();
        if (bVarC == null) {
            return false;
        }
        int iA = bVarC.a();
        int i = 2;
        for (int i2 = 1; i2 < this.g.size(); i2++) {
            b bVar2 = this.g.get(i2);
            iA += bVar2.b().a();
            i++;
            k6.b bVarC2 = bVar2.c();
            if (bVarC2 != null) {
                iA += bVarC2.a();
                i++;
            }
        }
        return ((i + (-4)) * 211) + (iA % 211) == bVarB.b();
    }

    public void reset() {
        this.g.clear();
        this.h.clear();
    }

    public final List<b> s(List<c> list, int i) throws NotFoundException {
        while (i < this.h.size()) {
            c cVar = this.h.get(i);
            this.g.clear();
            Iterator<c> it = list.iterator();
            while (it.hasNext()) {
                this.g.addAll(it.next().a());
            }
            this.g.addAll(cVar.a());
            if (B(this.g)) {
                if (r()) {
                    return this.g;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.add(cVar);
                try {
                    return s(arrayList, i + 1);
                } catch (NotFoundException unused) {
                    continue;
                }
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final List<b> t(boolean z) {
        List<b> listS = null;
        if (this.h.size() > 25) {
            this.h.clear();
            return null;
        }
        this.g.clear();
        if (z) {
            Collections.reverse(this.h);
        }
        try {
            listS = s(new ArrayList(), 0);
        } catch (NotFoundException unused) {
        }
        if (z) {
            Collections.reverse(this.h);
        }
        return listS;
    }

    public static boolean A(Iterable<b> iterable, Iterable<c> iterable2) {
        boolean z;
        boolean z2;
        Iterator<c> it = iterable2.iterator();
        do {
            z = false;
            if (!it.hasNext()) {
                return false;
            }
            c next = it.next();
            Iterator<b> it2 = iterable.iterator();
            do {
                if (it2.hasNext()) {
                    b next2 = it2.next();
                    Iterator<b> it3 = next.a().iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (next2.equals(it3.next())) {
                                z2 = true;
                                break;
                            }
                        } else {
                            z2 = false;
                            break;
                        }
                    }
                } else {
                    z = true;
                    break;
                }
            } while (z2);
        } while (!z);
        return true;
    }

    public static void D(Collection<b> collection, Collection<c> collection2) {
        Iterator<c> it = collection2.iterator();
        while (it.hasNext()) {
            c next = it.next();
            if (next.a().size() != collection.size()) {
                boolean z = true;
                Iterator<b> it2 = next.a().iterator();
                while (it2.hasNext()) {
                    if (!collection.contains(it2.next())) {
                        z = false;
                        break;
                    }
                }
                if (z) {
                    it.remove();
                }
            }
        }
    }

    public static i u(List<b> list) throws NotFoundException, FormatException {
        String strD = j.a(a.a(list)).d();
        w5.j[] jVarArrA = list.get(0).a().a();
        w5.j[] jVarArrA2 = list.get(list.size() - 1).a().a();
        return new i(strD, null, new w5.j[]{jVarArrA[0], jVarArrA[1], jVarArrA2[0], jVarArrA2[1]}, BarcodeFormat.RSS_EXPANDED);
    }

    public static int y(a6.a aVar, int i) {
        if (aVar.g(i)) {
            return aVar.j(aVar.k(i));
        }
        return aVar.k(aVar.j(i));
    }

    public static boolean z(k6.c cVar, boolean z, boolean z2) {
        if (cVar.c() == 0 && z && z2) {
            return false;
        }
        return true;
    }

    public b E(a6.a aVar, List<b> list, int i) throws NotFoundException {
        boolean z;
        k6.c cVarC;
        k6.b bVarV;
        if (list.size() % 2 == 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.f24j) {
            z = !z;
        }
        int iY = -1;
        boolean z2 = true;
        do {
            x(aVar, list, iY);
            cVarC = C(aVar, i, z);
            if (cVarC == null) {
                iY = y(aVar, this.i[0]);
            } else {
                z2 = false;
            }
        } while (z2);
        k6.b bVarV2 = v(aVar, cVarC, z, true);
        if (!list.isEmpty() && list.get(list.size() - 1).d()) {
            throw NotFoundException.getNotFoundInstance();
        }
        try {
            bVarV = v(aVar, cVarC, z, false);
        } catch (NotFoundException unused) {
            bVarV = null;
        }
        return new b(bVarV2, bVarV, cVarC);
    }

    public final void q(int i) throws NotFoundException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int iD = b6.a.d(l());
        int iD2 = b6.a.d(j());
        boolean z6 = false;
        boolean z7 = true;
        if (iD > 13) {
            z = false;
            z2 = true;
        } else if (iD < 4) {
            z2 = false;
            z = true;
        } else {
            z = false;
            z2 = false;
        }
        if (iD2 > 13) {
            z3 = false;
            z4 = true;
        } else if (iD2 < 4) {
            z4 = false;
            z3 = true;
        } else {
            z3 = false;
            z4 = false;
        }
        int i2 = (iD + iD2) - i;
        if ((iD & 1) == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        if ((iD2 & 1) == 0) {
            z6 = true;
        }
        if (i2 != -1) {
            if (i2 != 0) {
                if (i2 == 1) {
                    if (z5) {
                        if (!z6) {
                            z2 = true;
                        } else {
                            throw NotFoundException.getNotFoundInstance();
                        }
                    } else if (z6) {
                        z4 = true;
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                } else {
                    throw NotFoundException.getNotFoundInstance();
                }
            } else if (z5) {
                if (z6) {
                    if (iD < iD2) {
                        z4 = true;
                    } else {
                        z3 = true;
                        z2 = true;
                    }
                } else {
                    throw NotFoundException.getNotFoundInstance();
                }
            } else if (z6) {
                throw NotFoundException.getNotFoundInstance();
            }
            z7 = z;
        } else if (z5) {
            if (z6) {
                throw NotFoundException.getNotFoundInstance();
            }
        } else if (z6) {
            z3 = true;
            z7 = z;
        } else {
            throw NotFoundException.getNotFoundInstance();
        }
        if (z7) {
            if (!z2) {
                k6.a.n(l(), m());
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        if (z2) {
            k6.a.g(l(), m());
        }
        if (z3) {
            if (!z4) {
                k6.a.n(j(), m());
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        if (z4) {
            k6.a.g(j(), k());
        }
    }

    public final void x(a6.a aVar, List<b> list, int i) throws NotFoundException {
        boolean z;
        int[] iArrI = i();
        iArrI[0] = 0;
        iArrI[1] = 0;
        iArrI[2] = 0;
        iArrI[3] = 0;
        int iL = aVar.l();
        if (i < 0) {
            if (list.isEmpty()) {
                i = 0;
            } else {
                i = list.get(list.size() - 1).a().b()[1];
            }
        }
        if (list.size() % 2 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.f24j) {
            z = !z;
        }
        boolean z2 = false;
        while (i < iL) {
            z2 = !aVar.g(i);
            if (!z2) {
                break;
            } else {
                i++;
            }
        }
        int i2 = 0;
        boolean z3 = z2;
        int i3 = i;
        while (i < iL) {
            if (aVar.g(i) != z3) {
                iArrI[i2] = iArrI[i2] + 1;
            } else {
                if (i2 == 3) {
                    if (z) {
                        F(iArrI);
                    }
                    if (k6.a.o(iArrI)) {
                        int[] iArr = this.i;
                        iArr[0] = i3;
                        iArr[1] = i;
                        return;
                    }
                    if (z) {
                        F(iArrI);
                    }
                    i3 += iArrI[0] + iArrI[1];
                    iArrI[0] = iArrI[2];
                    iArrI[1] = iArrI[3];
                    iArrI[2] = 0;
                    iArrI[3] = 0;
                    i2--;
                } else {
                    i2++;
                }
                iArrI[i2] = 1;
                z3 = !z3;
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
