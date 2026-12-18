package q6;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import w5.j;

/* JADX INFO: compiled from: Detector.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a {
    public static final int[] a = {0, 4, 1, 5};
    public static final int[] b = {6, 2, 7, 3};
    public static final int[] c = {8, 1, 1, 1, 1, 1, 1, 3};
    public static final int[] d = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    public static void a(j[] jVarArr, j[] jVarArr2, int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            jVarArr[iArr[i]] = jVarArr2[i];
        }
    }

    public static int[] d(a6.b bVar, int i, int i2, int i3, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i4 = 0;
        while (bVar.d(i, i2) && i > 0) {
            int i5 = i4 + 1;
            if (i4 >= 3) {
                break;
            }
            i--;
            i4 = i5;
        }
        int length = iArr.length;
        int i6 = i;
        int i7 = 0;
        boolean z = false;
        while (i < i3) {
            if (bVar.d(i, i2) != z) {
                iArr2[i7] = iArr2[i7] + 1;
            } else {
                if (i7 != length - 1) {
                    i7++;
                } else {
                    if (g(iArr2, iArr) < 0.42f) {
                        return new int[]{i6, i};
                    }
                    i6 += iArr2[0] + iArr2[1];
                    int i8 = i7 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i8);
                    iArr2[i8] = 0;
                    iArr2[i7] = 0;
                    i7--;
                }
                iArr2[i7] = 1;
                z = !z;
            }
            i++;
        }
        if (i7 != length - 1 || g(iArr2, iArr) >= 0.42f) {
            return null;
        }
        return new int[]{i6, i - 1};
    }

    public static float g(int[] iArr, int[] iArr2) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i < i2) {
            return Float.POSITIVE_INFINITY;
        }
        float f = i;
        float f2 = f / i2;
        float f3 = 0.8f * f2;
        float f4 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            float f5 = iArr2[i4] * f2;
            float f6 = i5;
            float f7 = f6 > f5 ? f6 - f5 : f5 - f6;
            if (f7 > f3) {
                return Float.POSITIVE_INFINITY;
            }
            f4 += f7;
        }
        return f4 / f;
    }

    public static List<j[]> b(boolean z, a6.b bVar) {
        int iC;
        float fD;
        ArrayList<j[]> arrayList = new ArrayList();
        int i = 0;
        int iMax = 0;
        loop0: while (true) {
            boolean z2 = false;
            while (iMax < bVar.g()) {
                j[] jVarArrF = f(bVar, iMax, i);
                if (jVarArrF[0] == null && jVarArrF[3] == null) {
                    if (!z2) {
                        break;
                    }
                    for (j[] jVarArr : arrayList) {
                        j jVar = jVarArr[1];
                        if (jVar != null) {
                            iMax = (int) Math.max(iMax, jVar.d());
                        }
                        j jVar2 = jVarArr[3];
                        if (jVar2 != null) {
                            iMax = Math.max(iMax, (int) jVar2.d());
                        }
                    }
                    iMax += 5;
                } else {
                    arrayList.add(jVarArrF);
                    if (!z) {
                        break loop0;
                    }
                    j jVar3 = jVarArrF[2];
                    if (jVar3 != null) {
                        iC = (int) jVar3.c();
                        fD = jVarArrF[2].d();
                    } else {
                        iC = (int) jVarArrF[4].c();
                        fD = jVarArrF[4].d();
                    }
                    iMax = (int) fD;
                    i = iC;
                    z2 = true;
                }
            }
            break loop0;
        }
        return arrayList;
    }

    public static j[] e(a6.b bVar, int i, int i2, int i3, int i4, int[] iArr) {
        boolean z;
        int i5;
        int i6;
        j[] jVarArr = new j[4];
        int[] iArr2 = new int[iArr.length];
        int i7 = i3;
        while (true) {
            if (i7 >= i) {
                z = false;
                break;
            }
            int[] iArrD = d(bVar, i4, i7, i2, iArr, iArr2);
            if (iArrD != null) {
                int i8 = i7;
                int[] iArr3 = iArrD;
                int i9 = i8;
                while (true) {
                    if (i9 <= 0) {
                        i6 = i9;
                        break;
                    }
                    int i10 = i9 - 1;
                    int[] iArrD2 = d(bVar, i4, i10, i2, iArr, iArr2);
                    if (iArrD2 == null) {
                        i6 = i10 + 1;
                        break;
                    }
                    iArr3 = iArrD2;
                    i9 = i10;
                }
                float f = i6;
                jVarArr[0] = new j(iArr3[0], f);
                jVarArr[1] = new j(iArr3[1], f);
                z = true;
                i7 = i6;
                break;
            }
            i7 += 5;
        }
        int i11 = i7 + 1;
        if (z) {
            int[] iArr4 = {(int) jVarArr[0].c(), (int) jVarArr[1].c()};
            int i12 = i11;
            int i13 = 0;
            while (true) {
                if (i12 >= i) {
                    i5 = i13;
                    break;
                }
                i5 = i13;
                int[] iArrD3 = d(bVar, iArr4[0], i12, i2, iArr, iArr2);
                if (iArrD3 != null && Math.abs(iArr4[0] - iArrD3[0]) < 5 && Math.abs(iArr4[1] - iArrD3[1]) < 5) {
                    iArr4 = iArrD3;
                    i13 = 0;
                } else {
                    if (i5 > 25) {
                        break;
                    }
                    i13 = i5 + 1;
                }
                i12++;
            }
            i11 = i12 - (i5 + 1);
            float f2 = i11;
            jVarArr[2] = new j(iArr4[0], f2);
            jVarArr[3] = new j(iArr4[1], f2);
        }
        if (i11 - i7 < 10) {
            Arrays.fill(jVarArr, (Object) null);
        }
        return jVarArr;
    }

    public static b c(w5.b bVar, Map<DecodeHintType, ?> map, boolean z) throws NotFoundException {
        a6.b bVarA = bVar.a();
        List<j[]> listB = b(z, bVarA);
        if (listB.isEmpty()) {
            bVarA = bVarA.b();
            bVarA.k();
            listB = b(z, bVarA);
        }
        return new b(bVarA, listB);
    }

    public static j[] f(a6.b bVar, int i, int i2) {
        int iG = bVar.g();
        int iJ = bVar.j();
        j[] jVarArr = new j[8];
        a(jVarArr, e(bVar, iG, iJ, i, i2, c), a);
        j jVar = jVarArr[4];
        if (jVar != null) {
            i2 = (int) jVar.c();
            i = (int) jVarArr[4].d();
        }
        a(jVarArr, e(bVar, iG, iJ, i, i2, d), b);
        return jVarArr;
    }
}
