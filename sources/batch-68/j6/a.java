package j6;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: CodaBarReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class a extends q {
    public static final char[] d = "0123456789-$:/.+ABCD".toCharArray();
    public static final int[] e = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};
    public static final char[] f = {'A', 'B', 'C', 'D'};
    public final StringBuilder a = new StringBuilder(20);
    public int[] b = new int[80];
    public int c = 0;

    public static boolean g(char[] cArr, char c) {
        if (cArr != null) {
            for (char c2 : cArr) {
                if (c2 == c) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int i() throws NotFoundException {
        for (int i = 1; i < this.c; i += 2) {
            int iK = k(i);
            if (iK != -1 && g(f, d[iK])) {
                int i3 = 0;
                for (int i4 = i; i4 < i + 7; i4++) {
                    i3 += this.b[i4];
                }
                if (i == 1 || this.b[i - 1] >= i3 / 2) {
                    return i;
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final void j(a6.a aVar) throws NotFoundException {
        int i = 0;
        this.c = 0;
        int iK = aVar.k(0);
        int iL = aVar.l();
        if (iK >= iL) {
            throw NotFoundException.getNotFoundInstance();
        }
        boolean z = true;
        while (iK < iL) {
            if (aVar.g(iK) != z) {
                i++;
            } else {
                h(i);
                z = !z;
                i = 1;
            }
            iK++;
        }
        h(i);
    }

    public final void l(int i) throws NotFoundException {
        int[] iArr = {0, 0, 0, 0};
        int[] iArr2 = {0, 0, 0, 0};
        int length = this.a.length() - 1;
        int i3 = 0;
        int i4 = i;
        int i5 = 0;
        while (true) {
            int i6 = e[this.a.charAt(i5)];
            for (int i7 = 6; i7 >= 0; i7--) {
                int i8 = (i7 & 1) + ((i6 & 1) << 1);
                iArr[i8] = iArr[i8] + this.b[i4 + i7];
                iArr2[i8] = iArr2[i8] + 1;
                i6 >>= 1;
            }
            if (i5 >= length) {
                break;
            }
            i4 += 8;
            i5++;
        }
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        for (int i9 = 0; i9 < 2; i9++) {
            fArr2[i9] = 0.0f;
            int i10 = i9 + 2;
            float f2 = iArr[i9] / iArr2[i9];
            int i11 = iArr[i10];
            int i12 = iArr2[i10];
            float f3 = (f2 + (i11 / i12)) / 2.0f;
            fArr2[i10] = f3;
            fArr[i9] = f3;
            fArr[i10] = ((i11 * 2.0f) + 1.5f) / i12;
        }
        loop3: while (true) {
            int i13 = e[this.a.charAt(i3)];
            for (int i14 = 6; i14 >= 0; i14--) {
                int i15 = (i14 & 1) + ((i13 & 1) << 1);
                float f4 = this.b[i + i14];
                if (f4 < fArr2[i15] || f4 > fArr[i15]) {
                    break loop3;
                }
                i13 >>= 1;
            }
            if (i3 >= length) {
                return;
            }
            i += 8;
            i3++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // j6.q
    public w5.i b(int i, a6.a aVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        Arrays.fill(this.b, 0);
        j(aVar);
        int i3 = i();
        this.a.setLength(0);
        int i4 = i3;
        do {
            int iK = k(i4);
            if (iK == -1) {
                throw NotFoundException.getNotFoundInstance();
            }
            this.a.append((char) iK);
            i4 += 8;
            if (this.a.length() > 1 && g(f, d[iK])) {
                break;
            }
        } while (i4 < this.c);
        int i5 = i4 - 1;
        int i6 = this.b[i5];
        int i7 = 0;
        for (int i8 = -8; i8 < -1; i8++) {
            i7 += this.b[i4 + i8];
        }
        if (i4 < this.c && i6 < i7 / 2) {
            throw NotFoundException.getNotFoundInstance();
        }
        l(i3);
        for (int i9 = 0; i9 < this.a.length(); i9++) {
            StringBuilder sb = this.a;
            sb.setCharAt(i9, d[sb.charAt(i9)]);
        }
        char cCharAt = this.a.charAt(0);
        char[] cArr = f;
        if (!g(cArr, cCharAt)) {
            throw NotFoundException.getNotFoundInstance();
        }
        StringBuilder sb2 = this.a;
        if (!g(cArr, sb2.charAt(sb2.length() - 1))) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (this.a.length() <= 3) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (map == null || !map.containsKey(DecodeHintType.RETURN_CODABAR_START_END)) {
            StringBuilder sb3 = this.a;
            sb3.deleteCharAt(sb3.length() - 1);
            this.a.deleteCharAt(0);
        }
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            i10 += this.b[i11];
        }
        float f2 = i10;
        while (i3 < i5) {
            i10 += this.b[i3];
            i3++;
        }
        float f3 = i;
        return new w5.i(this.a.toString(), null, new w5.j[]{new w5.j(f2, f3), new w5.j(i10, f3)}, BarcodeFormat.CODABAR);
    }

    public final void h(int i) {
        int[] iArr = this.b;
        int i3 = this.c;
        iArr[i3] = i;
        int i4 = i3 + 1;
        this.c = i4;
        if (i4 >= iArr.length) {
            int[] iArr2 = new int[i4 << 1];
            System.arraycopy(iArr, 0, iArr2, 0, i4);
            this.b = iArr2;
        }
    }

    public final int k(int i) {
        int i3 = i + 7;
        if (i3 >= this.c) {
            return -1;
        }
        int[] iArr = this.b;
        int i4 = Integer.MAX_VALUE;
        int i5 = 0;
        int i6 = Integer.MAX_VALUE;
        int i7 = 0;
        for (int i8 = i; i8 < i3; i8 += 2) {
            int i9 = iArr[i8];
            if (i9 < i6) {
                i6 = i9;
            }
            if (i9 > i7) {
                i7 = i9;
            }
        }
        int i10 = (i6 + i7) / 2;
        int i11 = 0;
        for (int i12 = i + 1; i12 < i3; i12 += 2) {
            int i13 = iArr[i12];
            if (i13 < i4) {
                i4 = i13;
            }
            if (i13 > i11) {
                i11 = i13;
            }
        }
        int i14 = (i4 + i11) / 2;
        int i15 = 128;
        int i16 = 0;
        for (int i17 = 0; i17 < 7; i17++) {
            i15 >>= 1;
            if (iArr[i + i17] > ((i17 & 1) == 0 ? i10 : i14)) {
                i16 |= i15;
            }
        }
        while (true) {
            int[] iArr2 = e;
            if (i5 >= iArr2.length) {
                return -1;
            }
            if (iArr2[i5] == i16) {
                return i5;
            }
            i5++;
        }
    }
}
