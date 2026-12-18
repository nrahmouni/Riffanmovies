package j6;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;

/* JADX INFO: compiled from: EAN8Reader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class j extends x {
    public final int[] i = new int[4];

    @Override // j6.x
    public int k(a6.a aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iL = aVar.l();
        int i = iArr[1];
        for (int i3 = 0; i3 < 4 && i < iL; i3++) {
            sb.append((char) (x.i(aVar, iArr2, i, x.g) + 48));
            for (int i4 : iArr2) {
                i += i4;
            }
        }
        int i5 = x.m(aVar, i, true, x.e)[1];
        for (int i6 = 0; i6 < 4 && i5 < iL; i6++) {
            sb.append((char) (x.i(aVar, iArr2, i5, x.g) + 48));
            for (int i7 : iArr2) {
                i5 += i7;
            }
        }
        return i5;
    }

    @Override // j6.x
    public BarcodeFormat p() {
        return BarcodeFormat.EAN_8;
    }
}
