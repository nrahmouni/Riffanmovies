package j6;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: UPCEANReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class x extends q {
    public static final int[] d = {1, 1, 1};
    public static final int[] e = {1, 1, 1, 1, 1};
    public static final int[] f = {1, 1, 1, 1, 1, 1};
    public static final int[][] g;
    public static final int[][] h;
    public final StringBuilder a = new StringBuilder(20);
    public final w b = new w();
    public final l c = new l();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        g = iArr;
        int[][] iArr2 = new int[20][];
        h = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i = 10; i < 20; i++) {
            int[] iArr3 = g[i - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i3 = 0; i3 < iArr3.length; i3++) {
                iArr4[i3] = iArr3[(iArr3.length - i3) - 1];
            }
            h[i] = iArr4;
        }
    }

    public static int[] m(a6.a aVar, int i, boolean z, int[] iArr) throws NotFoundException {
        return n(aVar, i, z, iArr, new int[iArr.length]);
    }

    public abstract int k(a6.a aVar, int[] iArr, StringBuilder sb) throws NotFoundException;

    public w5.i l(int i, a6.a aVar, int[] iArr, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int length;
        String strC;
        w5.k kVar = map == null ? null : (w5.k) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        boolean z = true;
        if (kVar != null) {
            kVar.a(new w5.j((iArr[0] + iArr[1]) / 2.0f, i));
        }
        StringBuilder sb = this.a;
        sb.setLength(0);
        int iK = k(aVar, iArr, sb);
        if (kVar != null) {
            kVar.a(new w5.j(iK, i));
        }
        int[] iArrJ = j(aVar, iK);
        if (kVar != null) {
            kVar.a(new w5.j((iArrJ[0] + iArrJ[1]) / 2.0f, i));
        }
        int i3 = iArrJ[1];
        int i4 = (i3 - iArrJ[0]) + i3;
        if (i4 >= aVar.l() || !aVar.n(i3, i4, false)) {
            throw NotFoundException.getNotFoundInstance();
        }
        String string = sb.toString();
        if (string.length() < 8) {
            throw FormatException.getFormatInstance();
        }
        if (!g(string)) {
            throw ChecksumException.getChecksumInstance();
        }
        float f2 = (iArr[1] + iArr[0]) / 2.0f;
        float f3 = (iArrJ[1] + iArrJ[0]) / 2.0f;
        BarcodeFormat barcodeFormatP = p();
        float f4 = i;
        w5.i iVar = new w5.i(string, null, new w5.j[]{new w5.j(f2, f4), new w5.j(f3, f4)}, barcodeFormatP);
        try {
            w5.i iVarA = this.b.a(i, aVar, iArrJ[1]);
            iVar.h(ResultMetadataType.UPC_EAN_EXTENSION, iVarA.f());
            iVar.g(iVarA.d());
            iVar.a(iVarA.e());
            length = iVarA.f().length();
        } catch (ReaderException unused) {
            length = 0;
        }
        int[] iArr2 = map != null ? (int[]) map.get(DecodeHintType.ALLOWED_EAN_EXTENSIONS) : null;
        if (iArr2 != null) {
            int length2 = iArr2.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length2) {
                    z = false;
                    break;
                }
                if (length == iArr2[i5]) {
                    break;
                }
                i5++;
            }
            if (!z) {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        if ((barcodeFormatP == BarcodeFormat.EAN_13 || barcodeFormatP == BarcodeFormat.UPC_A) && (strC = this.c.c(string)) != null) {
            iVar.h(ResultMetadataType.POSSIBLE_COUNTRY, strC);
        }
        return iVar;
    }

    public abstract BarcodeFormat p();

    public static int[] o(a6.a aVar) throws NotFoundException {
        int[] iArr = new int[d.length];
        int[] iArrN = null;
        boolean zN = false;
        int i = 0;
        while (!zN) {
            int[] iArr2 = d;
            Arrays.fill(iArr, 0, iArr2.length, 0);
            iArrN = n(aVar, i, false, iArr2, iArr);
            int i3 = iArrN[0];
            int i4 = iArrN[1];
            int i5 = i3 - (i4 - i3);
            if (i5 >= 0) {
                zN = aVar.n(i5, i3, false);
            }
            i = i4;
        }
        return iArrN;
    }

    public int[] j(a6.a aVar, int i) throws NotFoundException {
        return m(aVar, i, false, d);
    }

    public static boolean h(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i = length - 1;
        if (q(charSequence.subSequence(0, i)) != Character.digit(charSequence.charAt(i), 10)) {
            return false;
        }
        return true;
    }

    public static int i(a6.a aVar, int[] iArr, int i, int[][] iArr2) throws NotFoundException {
        q.e(aVar, i, iArr);
        int length = iArr2.length;
        float f2 = 0.48f;
        int i3 = -1;
        for (int i4 = 0; i4 < length; i4++) {
            float fD = q.d(iArr, iArr2[i4], 0.7f);
            if (fD < f2) {
                i3 = i4;
                f2 = fD;
            }
        }
        if (i3 >= 0) {
            return i3;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static int[] n(a6.a aVar, int i, boolean z, int[] iArr, int[] iArr2) throws NotFoundException {
        int iJ;
        int iL = aVar.l();
        if (z) {
            iJ = aVar.k(i);
        } else {
            iJ = aVar.j(i);
        }
        int length = iArr.length;
        boolean z2 = z;
        int i3 = 0;
        int i4 = iJ;
        while (iJ < iL) {
            if (aVar.g(iJ) != z2) {
                iArr2[i3] = iArr2[i3] + 1;
            } else {
                if (i3 == length - 1) {
                    if (q.d(iArr2, iArr, 0.7f) < 0.48f) {
                        return new int[]{i4, iJ};
                    }
                    i4 += iArr2[0] + iArr2[1];
                    int i5 = i3 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i5);
                    iArr2[i5] = 0;
                    iArr2[i3] = 0;
                    i3--;
                } else {
                    i3++;
                }
                iArr2[i3] = 1;
                z2 = !z2;
            }
            iJ++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static int q(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        int i = 0;
        for (int i3 = length - 1; i3 >= 0; i3 -= 2) {
            int iCharAt = charSequence.charAt(i3) - '0';
            if (iCharAt >= 0 && iCharAt <= 9) {
                i += iCharAt;
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        int i4 = i * 3;
        for (int i5 = length - 2; i5 >= 0; i5 -= 2) {
            int iCharAt2 = charSequence.charAt(i5) - '0';
            if (iCharAt2 >= 0 && iCharAt2 <= 9) {
                i4 += iCharAt2;
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        return (1000 - i4) % 10;
    }

    @Override // j6.q
    public w5.i b(int i, a6.a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        return l(i, aVar, o(aVar), map);
    }

    public boolean g(String str) throws FormatException {
        return h(str);
    }
}
