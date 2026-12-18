package t6;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

/* JADX INFO: compiled from: DataBlock.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class a {
    public final int a;
    public final byte[] b;

    public static a[] b(byte[] bArr, f fVar, ErrorCorrectionLevel errorCorrectionLevel) {
        if (bArr.length != fVar.h()) {
            throw new IllegalArgumentException();
        }
        f.b bVarF = fVar.f(errorCorrectionLevel);
        f.a[] aVarArrA = bVarF.a();
        int iA = 0;
        for (f.a aVar : aVarArrA) {
            iA += aVar.a();
        }
        a[] aVarArr = new a[iA];
        int i = 0;
        for (f.a aVar2 : aVarArrA) {
            int i2 = 0;
            while (i2 < aVar2.a()) {
                int iB = aVar2.b();
                aVarArr[i] = new a(iB, new byte[bVarF.b() + iB]);
                i2++;
                i++;
            }
        }
        int length = aVarArr[0].b.length;
        int i3 = iA - 1;
        while (i3 >= 0 && aVarArr[i3].b.length != length) {
            i3--;
        }
        int i4 = i3 + 1;
        int iB2 = length - bVarF.b();
        int i5 = 0;
        for (int i6 = 0; i6 < iB2; i6++) {
            int i7 = 0;
            while (i7 < i) {
                aVarArr[i7].b[i6] = bArr[i5];
                i7++;
                i5++;
            }
        }
        int i8 = i4;
        while (i8 < i) {
            aVarArr[i8].b[iB2] = bArr[i5];
            i8++;
            i5++;
        }
        int length2 = aVarArr[0].b.length;
        while (iB2 < length2) {
            int i9 = 0;
            while (i9 < i) {
                aVarArr[i9].b[i9 < i4 ? iB2 : iB2 + 1] = bArr[i5];
                i9++;
                i5++;
            }
            iB2++;
        }
        return aVarArr;
    }

    public byte[] a() {
        return this.b;
    }

    public int c() {
        return this.a;
    }

    public a(int i, byte[] bArr) {
        this.a = i;
        this.b = bArr;
    }
}
