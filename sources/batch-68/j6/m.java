package j6;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import java.util.Map;

/* JADX INFO: compiled from: ITFReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class m extends q {
    public static final int[] b = {6, 8, 10, 12, 14};
    public static final int[] c = {1, 1, 1, 1};
    public static final int[][] d = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};
    public static final int[][] e = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};
    public int a = -1;

    public static int[] k(a6.a aVar, int i, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int iL = aVar.l();
        int i3 = i;
        boolean z = false;
        int i4 = 0;
        while (i < iL) {
            if (aVar.g(i) != z) {
                iArr2[i4] = iArr2[i4] + 1;
            } else {
                if (i4 != length - 1) {
                    i4++;
                } else {
                    if (q.d(iArr2, iArr, 0.5f) < 0.38f) {
                        return new int[]{i3, i};
                    }
                    i3 += iArr2[0] + iArr2[1];
                    int i5 = i4 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i5);
                    iArr2[i5] = 0;
                    iArr2[i4] = 0;
                    i4--;
                }
                iArr2[i4] = 1;
                z = !z;
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static int g(int[] iArr) throws NotFoundException {
        int length = e.length;
        float f = 0.38f;
        int i = -1;
        for (int i3 = 0; i3 < length; i3++) {
            float fD = q.d(iArr, e[i3], 0.5f);
            if (fD < f) {
                i = i3;
                f = fD;
            } else if (fD == f) {
                i = -1;
            }
        }
        if (i >= 0) {
            return i % 10;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static void i(a6.a aVar, int i, int i3, StringBuilder sb) throws NotFoundException {
        int[] iArr = new int[10];
        int[] iArr2 = new int[5];
        int[] iArr3 = new int[5];
        while (i < i3) {
            q.e(aVar, i, iArr);
            for (int i4 = 0; i4 < 5; i4++) {
                int i5 = i4 * 2;
                iArr2[i4] = iArr[i5];
                iArr3[i4] = iArr[i5 + 1];
            }
            sb.append((char) (g(iArr2) + 48));
            sb.append((char) (g(iArr3) + 48));
            for (int i6 = 0; i6 < 10; i6++) {
                i += iArr[i6];
            }
        }
    }

    public final void m(a6.a aVar, int i) throws NotFoundException {
        int iMin = Math.min(this.a * 10, i);
        for (int i3 = i - 1; iMin > 0 && i3 >= 0 && !aVar.g(i3); i3--) {
            iMin--;
        }
        if (iMin != 0) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    public static int l(a6.a aVar) throws NotFoundException {
        int iL = aVar.l();
        int iJ = aVar.j(0);
        if (iJ != iL) {
            return iJ;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // j6.q
    public w5.i b(int i, a6.a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        int[] iArr;
        boolean z;
        int[] iArrJ = j(aVar);
        int[] iArrH = h(aVar);
        StringBuilder sb = new StringBuilder(20);
        i(aVar, iArrJ[1], iArrH[0], sb);
        String string = sb.toString();
        if (map != null) {
            iArr = (int[]) map.get(DecodeHintType.ALLOWED_LENGTHS);
        } else {
            iArr = null;
        }
        if (iArr == null) {
            iArr = b;
        }
        int length = string.length();
        int length2 = iArr.length;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 < length2) {
                int i5 = iArr[i3];
                if (length == i5) {
                    z = true;
                    break;
                }
                if (i5 > i4) {
                    i4 = i5;
                }
                i3++;
            } else {
                z = false;
                break;
            }
        }
        if (!z && length > i4) {
            z = true;
        }
        if (z) {
            float f = i;
            return new w5.i(string, null, new w5.j[]{new w5.j(iArrJ[1], f), new w5.j(iArrH[0], f)}, BarcodeFormat.ITF);
        }
        throw FormatException.getFormatInstance();
    }

    public final int[] h(a6.a aVar) throws NotFoundException {
        int[] iArrK;
        aVar.p();
        try {
            int iL = l(aVar);
            try {
                iArrK = k(aVar, iL, d[0]);
            } catch (NotFoundException unused) {
                iArrK = k(aVar, iL, d[1]);
            }
            m(aVar, iArrK[0]);
            int i = iArrK[0];
            iArrK[0] = aVar.l() - iArrK[1];
            iArrK[1] = aVar.l() - i;
            aVar.p();
            return iArrK;
        } catch (Throwable th) {
            aVar.p();
            throw th;
        }
    }

    public final int[] j(a6.a aVar) throws NotFoundException {
        int[] iArrK = k(aVar, l(aVar), c);
        int i = iArrK[1];
        int i3 = iArrK[0];
        this.a = (i - i3) / 4;
        m(aVar, i3);
        return iArrK;
    }
}
