package j6;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;

/* JADX INFO: compiled from: EAN13Reader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class h extends x {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f40j = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};
    public final int[] i = new int[4];

    public static void r(StringBuilder sb, int i) throws NotFoundException {
        for (int i3 = 0; i3 < 10; i3++) {
            if (i == f40j[i3]) {
                sb.insert(0, (char) (i3 + 48));
                return;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // j6.x
    public int k(a6.a aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iL = aVar.l();
        int i = iArr[1];
        int i3 = 0;
        for (int i4 = 0; i4 < 6 && i < iL; i4++) {
            int i5 = x.i(aVar, iArr2, i, x.h);
            sb.append((char) ((i5 % 10) + 48));
            for (int i6 : iArr2) {
                i += i6;
            }
            if (i5 >= 10) {
                i3 |= 1 << (5 - i4);
            }
        }
        r(sb, i3);
        int i7 = x.m(aVar, i, true, x.e)[1];
        for (int i8 = 0; i8 < 6 && i7 < iL; i8++) {
            sb.append((char) (x.i(aVar, iArr2, i7, x.g) + 48));
            for (int i9 : iArr2) {
                i7 += i9;
            }
        }
        return i7;
    }

    @Override // j6.x
    public BarcodeFormat p() {
        return BarcodeFormat.EAN_13;
    }
}
