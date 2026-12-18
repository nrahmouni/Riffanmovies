package e5;

import io.bidmachine.media3.extractor.ts.TsExtractor;

/* JADX INFO: compiled from: ParsableBitArray.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class q {
    public byte[] a;
    public int b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f87d;

    public q() {
        this.a = h0.f;
    }

    public void f(int i, int i2) {
        if (i2 < 32) {
            i &= (1 << i2) - 1;
        }
        int iMin = Math.min(8 - this.c, i2);
        int i3 = this.c;
        int i4 = (8 - i3) - iMin;
        byte[] bArr = this.a;
        int i5 = this.b;
        byte b = (byte) (((65280 >> i3) | ((1 << i4) - 1)) & bArr[i5]);
        bArr[i5] = b;
        int i6 = i2 - iMin;
        bArr[i5] = (byte) (b | ((i >>> i6) << i4));
        int i8 = i5 + 1;
        while (i6 > 8) {
            this.a[i8] = (byte) (i >>> (i6 - 8));
            i6 -= 8;
            i8++;
        }
        int i10 = 8 - i6;
        byte[] bArr2 = this.a;
        byte b2 = (byte) (bArr2[i8] & ((1 << i10) - 1));
        bArr2[i8] = b2;
        bArr2[i8] = (byte) (((i & ((1 << i6) - 1)) << i10) | b2);
        q(i2);
        a();
    }

    public int h(int i) {
        int i2;
        if (i == 0) {
            return 0;
        }
        this.c += i;
        int i3 = 0;
        while (true) {
            i2 = this.c;
            if (i2 <= 8) {
                break;
            }
            int i4 = i2 - 8;
            this.c = i4;
            byte[] bArr = this.a;
            int i5 = this.b;
            this.b = i5 + 1;
            i3 |= (bArr[i5] & 255) << i4;
        }
        byte[] bArr2 = this.a;
        int i6 = this.b;
        int i8 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i6] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.c = 0;
            this.b = i6 + 1;
        }
        a();
        return i8;
    }

    public void m(byte[] bArr) {
        n(bArr, bArr.length);
    }

    public final void a() {
        int i;
        int i2 = this.b;
        a.f(i2 >= 0 && (i2 < (i = this.f87d) || (i2 == i && this.c == 0)));
    }

    public int b() {
        return ((this.f87d - this.b) * 8) - this.c;
    }

    public void c() {
        if (this.c == 0) {
            return;
        }
        this.c = 0;
        this.b++;
        a();
    }

    public int d() {
        a.f(this.c == 0);
        return this.b;
    }

    public int e() {
        return (this.b * 8) + this.c;
    }

    public boolean g() {
        boolean z = (this.a[this.b] & (TsExtractor.TS_STREAM_TYPE_DC2_H262 >> this.c)) != 0;
        p();
        return z;
    }

    public void i(byte[] bArr, int i, int i2) {
        int i3 = (i2 >> 3) + i;
        while (i < i3) {
            byte[] bArr2 = this.a;
            int i4 = this.b;
            int i5 = i4 + 1;
            this.b = i5;
            byte b = bArr2[i4];
            int i6 = this.c;
            byte b2 = (byte) (b << i6);
            bArr[i] = b2;
            bArr[i] = (byte) (((255 & bArr2[i5]) >> (8 - i6)) | b2);
            i++;
        }
        int i8 = i2 & 7;
        if (i8 == 0) {
            return;
        }
        byte b3 = (byte) (bArr[i3] & (255 >> i8));
        bArr[i3] = b3;
        int i10 = this.c;
        if (i10 + i8 > 8) {
            byte[] bArr3 = this.a;
            int i11 = this.b;
            this.b = i11 + 1;
            bArr[i3] = (byte) (b3 | ((bArr3[i11] & 255) << i10));
            this.c = i10 - 8;
        }
        int i12 = this.c + i8;
        this.c = i12;
        byte[] bArr4 = this.a;
        int i13 = this.b;
        bArr[i3] = (byte) (((byte) (((255 & bArr4[i13]) >> (8 - i12)) << (8 - i8))) | bArr[i3]);
        if (i12 == 8) {
            this.c = 0;
            this.b = i13 + 1;
        }
        a();
    }

    public long j(int i) {
        return i <= 32 ? h0.C0(h(i)) : h0.A0(h(i - 32), h(32));
    }

    public void k(byte[] bArr, int i, int i2) {
        a.f(this.c == 0);
        System.arraycopy(this.a, this.b, bArr, i, i2);
        this.b += i2;
        a();
    }

    public void l(r rVar) {
        n(rVar.a, rVar.d());
        o(rVar.c() * 8);
    }

    public void n(byte[] bArr, int i) {
        this.a = bArr;
        this.b = 0;
        this.c = 0;
        this.f87d = i;
    }

    public void o(int i) {
        int i2 = i / 8;
        this.b = i2;
        this.c = i - (i2 * 8);
        a();
    }

    public void p() {
        int i = this.c + 1;
        this.c = i;
        if (i == 8) {
            this.c = 0;
            this.b++;
        }
        a();
    }

    public void q(int i) {
        int i2 = i / 8;
        int i3 = this.b + i2;
        this.b = i3;
        int i4 = this.c + (i - (i2 * 8));
        this.c = i4;
        if (i4 > 7) {
            this.b = i3 + 1;
            this.c = i4 - 8;
        }
        a();
    }

    public void r(int i) {
        a.f(this.c == 0);
        this.b += i;
        a();
    }

    public q(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public q(byte[] bArr, int i) {
        this.a = bArr;
        this.f87d = i;
    }
}
