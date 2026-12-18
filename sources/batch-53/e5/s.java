package e5;

import io.bidmachine.media3.extractor.ts.TsExtractor;

/* JADX INFO: compiled from: ParsableNalUnitBitArray.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class s {
    public byte[] a;
    public int b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f88d;

    public final int f() {
        int i = 0;
        while (!d()) {
            i++;
        }
        return ((1 << i) - 1) + (i > 0 ? e(i) : 0);
    }

    public final boolean j(int i) {
        if (2 <= i && i < this.b) {
            byte[] bArr = this.a;
            if (bArr[i] == 3 && bArr[i - 2] == 0 && bArr[i - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    public final void a() {
        int i;
        int i2 = this.c;
        a.f(i2 >= 0 && (i2 < (i = this.b) || (i2 == i && this.f88d == 0)));
    }

    public boolean b(int i) {
        int i2 = this.c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        int i5 = (this.f88d + i) - (i3 * 8);
        if (i5 > 7) {
            i4++;
            i5 -= 8;
        }
        while (true) {
            i2++;
            if (i2 > i4 || i4 >= this.b) {
                break;
            }
            if (j(i2)) {
                i4++;
                i2 += 2;
            }
        }
        int i6 = this.b;
        if (i4 >= i6) {
            return i4 == i6 && i5 == 0;
        }
        return true;
    }

    public boolean c() {
        int i = this.c;
        int i2 = this.f88d;
        int i3 = 0;
        while (this.c < this.b && !d()) {
            i3++;
        }
        boolean z = this.c == this.b;
        this.c = i;
        this.f88d = i2;
        return !z && b((i3 * 2) + 1);
    }

    public boolean d() {
        boolean z = (this.a[this.c] & (TsExtractor.TS_STREAM_TYPE_DC2_H262 >> this.f88d)) != 0;
        k();
        return z;
    }

    public int e(int i) {
        int i2;
        this.f88d += i;
        int i3 = 0;
        while (true) {
            i2 = this.f88d;
            int i4 = 2;
            if (i2 <= 8) {
                break;
            }
            int i5 = i2 - 8;
            this.f88d = i5;
            byte[] bArr = this.a;
            int i6 = this.c;
            i3 |= (bArr[i6] & 255) << i5;
            if (!j(i6 + 1)) {
                i4 = 1;
            }
            this.c = i6 + i4;
        }
        byte[] bArr2 = this.a;
        int i8 = this.c;
        int i10 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i8] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.f88d = 0;
            this.c = i8 + (j(i8 + 1) ? 2 : 1);
        }
        a();
        return i10;
    }

    public void i(byte[] bArr, int i, int i2) {
        this.a = bArr;
        this.c = i;
        this.b = i2;
        this.f88d = 0;
        a();
    }

    public void k() {
        int i = this.f88d + 1;
        this.f88d = i;
        if (i == 8) {
            this.f88d = 0;
            int i2 = this.c;
            this.c = i2 + (j(i2 + 1) ? 2 : 1);
        }
        a();
    }

    public void l(int i) {
        int i2 = this.c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        this.c = i4;
        int i5 = this.f88d + (i - (i3 * 8));
        this.f88d = i5;
        if (i5 > 7) {
            this.c = i4 + 1;
            this.f88d = i5 - 8;
        }
        while (true) {
            i2++;
            if (i2 > this.c) {
                a();
                return;
            } else if (j(i2)) {
                this.c++;
                i2 += 2;
            }
        }
    }

    public s(byte[] bArr, int i, int i2) {
        i(bArr, i, i2);
    }

    public int g() {
        int i;
        int iF = f();
        if (iF % 2 == 0) {
            i = -1;
        } else {
            i = 1;
        }
        return i * ((iF + 1) / 2);
    }

    public int h() {
        return f();
    }
}
