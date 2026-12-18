package e6;

import com.google.zxing.FormatException;

/* JADX INFO: compiled from: BitMatrixParser.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a {
    public final a6.b a;
    public final a6.b b;
    public final d c;

    public final a6.b a(a6.b bVar) {
        int iF = this.c.f();
        int iE = this.c.e();
        if (bVar.g() != iF) {
            throw new IllegalArgumentException("Dimension of bitMatrix must match the version size");
        }
        int iC = this.c.c();
        int iB = this.c.b();
        int i = iF / iC;
        int i2 = iE / iB;
        a6.b bVar2 = new a6.b(i2 * iB, i * iC);
        for (int i3 = 0; i3 < i; i3++) {
            int i5 = i3 * iC;
            for (int i6 = 0; i6 < i2; i6++) {
                int i8 = i6 * iB;
                for (int i10 = 0; i10 < iC; i10++) {
                    int i11 = ((iC + 2) * i3) + 1 + i10;
                    int i12 = i5 + i10;
                    for (int i13 = 0; i13 < iB; i13++) {
                        if (bVar.d(((iB + 2) * i6) + 1 + i13, i11)) {
                            bVar2.l(i8 + i13, i12);
                        }
                    }
                }
            }
        }
        return bVar2;
    }

    public d b() {
        return this.c;
    }

    public byte[] c() throws FormatException {
        byte[] bArr = new byte[this.c.g()];
        int iG = this.a.g();
        int iJ = this.a.j();
        int i = 0;
        int i2 = 4;
        boolean z = false;
        int i3 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        while (true) {
            if (i2 == iG && i == 0 && !z) {
                bArr[i3] = (byte) d(iG, iJ);
                i2 -= 2;
                i += 2;
                i3++;
                z = true;
            } else {
                int i5 = iG - 2;
                if (i2 == i5 && i == 0 && (iJ & 3) != 0 && !z2) {
                    bArr[i3] = (byte) e(iG, iJ);
                    i2 -= 2;
                    i += 2;
                    i3++;
                    z2 = true;
                } else if (i2 == iG + 4 && i == 2 && (iJ & 7) == 0 && !z3) {
                    bArr[i3] = (byte) f(iG, iJ);
                    i2 -= 2;
                    i += 2;
                    i3++;
                    z3 = true;
                } else if (i2 == i5 && i == 0 && (iJ & 7) == 4 && !z4) {
                    bArr[i3] = (byte) g(iG, iJ);
                    i2 -= 2;
                    i += 2;
                    i3++;
                    z4 = true;
                } else {
                    do {
                        if (i2 < iG && i >= 0 && !this.b.d(i, i2)) {
                            bArr[i3] = (byte) i(i2, i, iG, iJ);
                            i3++;
                        }
                        i2 -= 2;
                        i += 2;
                        if (i2 < 0) {
                            break;
                        }
                    } while (i < iJ);
                    int i6 = i2 + 1;
                    int i8 = i + 3;
                    do {
                        if (i6 >= 0 && i8 < iJ && !this.b.d(i8, i6)) {
                            bArr[i3] = (byte) i(i6, i8, iG, iJ);
                            i3++;
                        }
                        i6 += 2;
                        i8 -= 2;
                        if (i6 >= iG) {
                            break;
                        }
                    } while (i8 >= 0);
                    i2 = i6 + 3;
                    i = i8 + 1;
                }
            }
            if (i2 >= iG && i >= iJ) {
                break;
            }
        }
        if (i3 == this.c.g()) {
            return bArr;
        }
        throw FormatException.getFormatInstance();
    }

    public final int d(int i, int i2) {
        int i3 = i - 1;
        int i5 = (h(i3, 0, i, i2) ? 1 : 0) << 1;
        if (h(i3, 1, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        if (h(i3, 2, i, i2)) {
            i6 |= 1;
        }
        int i8 = i6 << 1;
        if (h(0, i2 - 2, i, i2)) {
            i8 |= 1;
        }
        int i10 = i8 << 1;
        int i11 = i2 - 1;
        if (h(0, i11, i, i2)) {
            i10 |= 1;
        }
        int i12 = i10 << 1;
        if (h(1, i11, i, i2)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        if (h(2, i11, i, i2)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        return h(3, i11, i, i2) ? i14 | 1 : i14;
    }

    public final int e(int i, int i2) {
        int i3 = (h(i + (-3), 0, i, i2) ? 1 : 0) << 1;
        if (h(i - 2, 0, i, i2)) {
            i3 |= 1;
        }
        int i5 = i3 << 1;
        if (h(i - 1, 0, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        if (h(0, i2 - 4, i, i2)) {
            i6 |= 1;
        }
        int i8 = i6 << 1;
        if (h(0, i2 - 3, i, i2)) {
            i8 |= 1;
        }
        int i10 = i8 << 1;
        if (h(0, i2 - 2, i, i2)) {
            i10 |= 1;
        }
        int i11 = i10 << 1;
        int i12 = i2 - 1;
        if (h(0, i12, i, i2)) {
            i11 |= 1;
        }
        int i13 = i11 << 1;
        return h(1, i12, i, i2) ? i13 | 1 : i13;
    }

    public final int f(int i, int i2) {
        int i3 = i - 1;
        int i5 = (h(i3, 0, i, i2) ? 1 : 0) << 1;
        int i6 = i2 - 1;
        if (h(i3, i6, i, i2)) {
            i5 |= 1;
        }
        int i8 = i5 << 1;
        int i10 = i2 - 3;
        if (h(0, i10, i, i2)) {
            i8 |= 1;
        }
        int i11 = i8 << 1;
        int i12 = i2 - 2;
        if (h(0, i12, i, i2)) {
            i11 |= 1;
        }
        int i13 = i11 << 1;
        if (h(0, i6, i, i2)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (h(1, i10, i, i2)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        if (h(1, i12, i, i2)) {
            i15 |= 1;
        }
        int i16 = i15 << 1;
        return h(1, i6, i, i2) ? i16 | 1 : i16;
    }

    public final int g(int i, int i2) {
        int i3 = (h(i + (-3), 0, i, i2) ? 1 : 0) << 1;
        if (h(i - 2, 0, i, i2)) {
            i3 |= 1;
        }
        int i5 = i3 << 1;
        if (h(i - 1, 0, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        if (h(0, i2 - 2, i, i2)) {
            i6 |= 1;
        }
        int i8 = i6 << 1;
        int i10 = i2 - 1;
        if (h(0, i10, i, i2)) {
            i8 |= 1;
        }
        int i11 = i8 << 1;
        if (h(1, i10, i, i2)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (h(2, i10, i, i2)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        return h(3, i10, i, i2) ? i13 | 1 : i13;
    }

    public final boolean h(int i, int i2, int i3, int i5) {
        if (i < 0) {
            i += i3;
            i2 += 4 - ((i3 + 4) & 7);
        }
        if (i2 < 0) {
            i2 += i5;
            i += 4 - ((i5 + 4) & 7);
        }
        this.b.l(i2, i);
        return this.a.d(i2, i);
    }

    public final int i(int i, int i2, int i3, int i5) {
        int i6 = i - 2;
        int i8 = i2 - 2;
        int i10 = (h(i6, i8, i3, i5) ? 1 : 0) << 1;
        int i11 = i2 - 1;
        if (h(i6, i11, i3, i5)) {
            i10 |= 1;
        }
        int i12 = i10 << 1;
        int i13 = i - 1;
        if (h(i13, i8, i3, i5)) {
            i12 |= 1;
        }
        int i14 = i12 << 1;
        if (h(i13, i11, i3, i5)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        if (h(i13, i2, i3, i5)) {
            i15 |= 1;
        }
        int i16 = i15 << 1;
        if (h(i, i8, i3, i5)) {
            i16 |= 1;
        }
        int i17 = i16 << 1;
        if (h(i, i11, i3, i5)) {
            i17 |= 1;
        }
        int i18 = i17 << 1;
        return h(i, i2, i3, i5) ? i18 | 1 : i18;
    }

    public a(a6.b bVar) throws FormatException {
        int iG = bVar.g();
        if (iG >= 8 && iG <= 144 && (iG & 1) == 0) {
            this.c = j(bVar);
            a6.b bVarA = a(bVar);
            this.a = bVarA;
            this.b = new a6.b(bVarA.j(), bVarA.g());
            return;
        }
        throw FormatException.getFormatInstance();
    }

    public static d j(a6.b bVar) throws FormatException {
        return d.h(bVar.g(), bVar.j());
    }
}
