package com.google.zxing.qrcode.decoder;

import a6.b;
import com.google.zxing.FormatException;
import t6.d;
import t6.f;

/* JADX INFO: compiled from: BitMatrixParser.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f280a;
    public f b;
    public d c;
    public boolean d;

    public void b() {
        int i = 0;
        while (i < this.f280a.j()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.f280a.g(); i3++) {
                if (this.f280a.d(i, i3) != this.f280a.d(i3, i)) {
                    this.f280a.c(i3, i);
                    this.f280a.c(i, i3);
                }
            }
            i = i2;
        }
    }

    public void g(boolean z) {
        this.b = null;
        this.c = null;
        this.d = z;
    }

    public final int a(int i, int i2, int i3) {
        return this.d ? this.f280a.d(i2, i) : this.f280a.d(i, i2) ? (i3 << 1) | 1 : i3 << 1;
    }

    public byte[] c() throws FormatException {
        d dVarD = d();
        f fVarE = e();
        DataMask dataMask = DataMask.values()[dVarD.c()];
        int iG = this.f280a.g();
        dataMask.unmaskBitMatrix(this.f280a, iG);
        b bVarA = fVarE.a();
        byte[] bArr = new byte[fVarE.h()];
        int i = iG - 1;
        boolean z = true;
        int i2 = i;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i2 > 0) {
            if (i2 == 6) {
                i2--;
            }
            for (int i6 = 0; i6 < iG; i6++) {
                int i7 = z ? i - i6 : i6;
                for (int i8 = 0; i8 < 2; i8++) {
                    int i9 = i2 - i8;
                    if (!bVarA.d(i9, i7)) {
                        i4++;
                        i5 <<= 1;
                        if (this.f280a.d(i9, i7)) {
                            i5 |= 1;
                        }
                        if (i4 == 8) {
                            bArr[i3] = (byte) i5;
                            i3++;
                            i4 = 0;
                            i5 = 0;
                        }
                    }
                }
            }
            z = !z;
            i2 -= 2;
        }
        if (i3 == fVarE.h()) {
            return bArr;
        }
        throw FormatException.getFormatInstance();
    }

    public d d() throws FormatException {
        d dVar = this.c;
        if (dVar != null) {
            return dVar;
        }
        int iA = 0;
        int iA2 = 0;
        for (int i = 0; i < 6; i++) {
            iA2 = a(i, 8, iA2);
        }
        int iA3 = a(8, 7, a(8, 8, a(7, 8, iA2)));
        for (int i2 = 5; i2 >= 0; i2--) {
            iA3 = a(8, i2, iA3);
        }
        int iG = this.f280a.g();
        int i3 = iG - 7;
        for (int i4 = iG - 1; i4 >= i3; i4--) {
            iA = a(8, i4, iA);
        }
        for (int i5 = iG - 8; i5 < iG; i5++) {
            iA = a(i5, 8, iA);
        }
        d dVarA = d.a(iA3, iA);
        this.c = dVarA;
        if (dVarA != null) {
            return dVarA;
        }
        throw FormatException.getFormatInstance();
    }

    public f e() throws FormatException {
        f fVar = this.b;
        if (fVar != null) {
            return fVar;
        }
        int iG = this.f280a.g();
        int i = (iG - 17) / 4;
        if (i <= 6) {
            return f.i(i);
        }
        int i2 = iG - 11;
        int iA = 0;
        int iA2 = 0;
        for (int i3 = 5; i3 >= 0; i3--) {
            for (int i4 = iG - 9; i4 >= i2; i4--) {
                iA2 = a(i4, i3, iA2);
            }
        }
        f fVarC = f.c(iA2);
        if (fVarC != null && fVarC.e() == iG) {
            this.b = fVarC;
            return fVarC;
        }
        for (int i5 = 5; i5 >= 0; i5--) {
            for (int i6 = iG - 9; i6 >= i2; i6--) {
                iA = a(i5, i6, iA);
            }
        }
        f fVarC2 = f.c(iA);
        if (fVarC2 == null || fVarC2.e() != iG) {
            throw FormatException.getFormatInstance();
        }
        this.b = fVarC2;
        return fVarC2;
    }

    public void f() {
        if (this.c == null) {
            return;
        }
        DataMask.values()[this.c.c()].unmaskBitMatrix(this.f280a, this.f280a.g());
    }

    public a(b bVar) throws FormatException {
        int iG = bVar.g();
        if (iG >= 21 && (iG & 3) == 1) {
            this.f280a = bVar;
            return;
        }
        throw FormatException.getFormatInstance();
    }
}
