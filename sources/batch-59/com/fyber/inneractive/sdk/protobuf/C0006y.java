package com.fyber.inneractive.sdk.protobuf;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.protobuf.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class C0006y extends B {
    public final byte[] d;
    public final int e;
    public int f;

    public final void a(int i, int i2) throws C0007z {
        c(i, 5);
        e(i2);
    }

    public final void b(int i, int i2) throws C0007z {
        c(i, 0);
        f(i2);
    }

    public final void c(int i, int i2) throws C0007z {
        g((i << 3) | i2);
    }

    public final void d(long j) throws C0007z {
        if (B.c && this.e - this.f >= 10) {
            while ((j & (-128)) != 0) {
                byte[] bArr = this.d;
                int i = this.f;
                this.f = i + 1;
                y1.c.a(bArr, y1.f + ((long) i), (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            byte[] bArr2 = this.d;
            int i2 = this.f;
            this.f = i2 + 1;
            y1.c.a(bArr2, y1.f + ((long) i2), (byte) j);
            return;
        }
        while ((j & (-128)) != 0) {
            try {
                byte[] bArr3 = this.d;
                int i3 = this.f;
                this.f = i3 + 1;
                bArr3[i3] = (byte) ((((int) j) & 127) | 128);
                j >>>= 7;
            } catch (IndexOutOfBoundsException e) {
                throw new C0007z(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
            }
        }
        byte[] bArr4 = this.d;
        int i4 = this.f;
        this.f = i4 + 1;
        bArr4[i4] = (byte) j;
    }

    public final void c(long j) throws C0007z {
        try {
            byte[] bArr = this.d;
            int i = this.f;
            bArr[i] = (byte) (((int) j) & 255);
            bArr[i + 1] = (byte) (((int) (j >> 8)) & 255);
            bArr[i + 2] = (byte) (((int) (j >> 16)) & 255);
            bArr[i + 3] = (byte) (((int) (j >> 24)) & 255);
            bArr[i + 4] = (byte) (((int) (j >> 32)) & 255);
            bArr[i + 5] = (byte) (((int) (j >> 40)) & 255);
            bArr[i + 6] = (byte) (((int) (j >> 48)) & 255);
            this.f = i + 8;
            bArr[i + 7] = (byte) (((int) (j >> 56)) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new C0007z(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    public final void e(int i) throws C0007z {
        try {
            byte[] bArr = this.d;
            int i2 = this.f;
            bArr[i2] = (byte) (i & 255);
            bArr[i2 + 1] = (byte) ((i >> 8) & 255);
            bArr[i2 + 2] = (byte) ((i >> 16) & 255);
            this.f = i2 + 4;
            bArr[i2 + 3] = (byte) ((i >> 24) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new C0007z(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    public final void f(int i) throws C0007z {
        if (i >= 0) {
            g(i);
        } else {
            d(i);
        }
    }

    public final void g(int i) throws C0007z {
        if (B.c && !d.a()) {
            int i2 = this.e;
            int i3 = this.f;
            if (i2 - i3 >= 5) {
                if ((i & (-128)) == 0) {
                    byte[] bArr = this.d;
                    this.f = i3 + 1;
                    y1.c.a(bArr, y1.f + ((long) i3), (byte) i);
                    return;
                }
                byte[] bArr2 = this.d;
                this.f = i3 + 1;
                x1 x1Var = y1.c;
                long j = y1.f;
                x1Var.a(bArr2, ((long) i3) + j, (byte) (i | 128));
                int i4 = i >>> 7;
                if ((i4 & (-128)) == 0) {
                    byte[] bArr3 = this.d;
                    int i5 = this.f;
                    this.f = i5 + 1;
                    x1Var.a(bArr3, j + ((long) i5), (byte) i4);
                    return;
                }
                byte[] bArr4 = this.d;
                int i6 = this.f;
                this.f = i6 + 1;
                x1Var.a(bArr4, ((long) i6) + j, (byte) (i4 | 128));
                int i7 = i >>> 14;
                if ((i7 & (-128)) == 0) {
                    byte[] bArr5 = this.d;
                    int i8 = this.f;
                    this.f = i8 + 1;
                    x1Var.a(bArr5, j + ((long) i8), (byte) i7);
                    return;
                }
                byte[] bArr6 = this.d;
                int i9 = this.f;
                this.f = i9 + 1;
                x1Var.a(bArr6, ((long) i9) + j, (byte) (i7 | 128));
                int i10 = i >>> 21;
                if ((i10 & (-128)) == 0) {
                    byte[] bArr7 = this.d;
                    int i11 = this.f;
                    this.f = i11 + 1;
                    x1Var.a(bArr7, j + ((long) i11), (byte) i10);
                    return;
                }
                byte[] bArr8 = this.d;
                int i12 = this.f;
                this.f = i12 + 1;
                x1Var.a(bArr8, ((long) i12) + j, (byte) (i10 | 128));
                byte[] bArr9 = this.d;
                int i13 = this.f;
                this.f = i13 + 1;
                x1Var.a(bArr9, j + ((long) i13), (byte) (i >>> 28));
                return;
            }
        }
        while ((i & (-128)) != 0) {
            try {
                byte[] bArr10 = this.d;
                int i14 = this.f;
                this.f = i14 + 1;
                bArr10[i14] = (byte) ((i & 127) | 128);
                i >>>= 7;
            } catch (IndexOutOfBoundsException e) {
                throw new C0007z(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
            }
        }
        byte[] bArr11 = this.d;
        int i15 = this.f;
        this.f = i15 + 1;
        bArr11[i15] = (byte) i;
    }

    public C0006y(int i, byte[] bArr) {
        if (((bArr.length - i) | i) >= 0) {
            this.d = bArr;
            this.f = 0;
            this.e = i;
            return;
        }
        throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i)));
    }

    public final void a(int i, long j) throws C0007z {
        c(i, 1);
        c(j);
    }

    public final void b(int i, long j) throws C0007z {
        c(i, 0);
        d(j);
    }

    public final void a(int i, boolean z) throws C0007z {
        c(i, 0);
        a(z ? (byte) 1 : (byte) 0);
    }

    public final void b(int i, AbstractC0001s abstractC0001s) throws C0007z {
        c(1, 3);
        c(2, 0);
        g(i);
        a(3, abstractC0001s);
        c(1, 4);
    }

    public final void a(String str, int i) throws C0007z {
        c(i, 2);
        b(str);
    }

    public final void a(int i, AbstractC0001s abstractC0001s) throws C0007z {
        c(i, 2);
        g(abstractC0001s.size());
        abstractC0001s.a(this);
    }

    public final void b(byte[] bArr, int i, int i2) throws C0007z {
        try {
            System.arraycopy(bArr, i, this.d, this.f, i2);
            this.f += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new C0007z(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), Integer.valueOf(i2)), e);
        }
    }

    public final void d(int i, int i2) throws C0007z {
        c(i, 0);
        g(i2);
    }

    public final void a(int i, E0 e0, U0 u0) throws C0007z {
        c(i, 2);
        g(((b) e0).getSerializedSize(u0));
        u0.a(e0, ((B) this).a);
    }

    public final void b(String str) throws C0007z {
        int i = this.f;
        try {
            int iC = B.c(str.length() * 3);
            int iC2 = B.c(str.length());
            if (iC2 == iC) {
                int i2 = i + iC2;
                this.f = i2;
                int iA = E1.a.a(str, this.d, i2, this.e - i2);
                this.f = i;
                g((iA - i) - iC2);
                this.f = iA;
            } else {
                g(E1.a(str));
                byte[] bArr = this.d;
                int i3 = this.f;
                this.f = E1.a.a(str, bArr, i3, this.e - i3);
            }
        } catch (C1 e) {
            this.f = i;
            a(str, e);
        } catch (IndexOutOfBoundsException e2) {
            throw new C0007z(e2);
        }
    }

    public final void a(int i, E0 e0) throws C0007z {
        c(1, 3);
        c(2, 0);
        g(i);
        c(3, 2);
        g(e0.getSerializedSize());
        e0.writeTo(this);
        c(1, 4);
    }

    public final void a(byte b) throws C0007z {
        try {
            byte[] bArr = this.d;
            int i = this.f;
            this.f = i + 1;
            bArr[i] = b;
        } catch (IndexOutOfBoundsException e) {
            throw new C0007z(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // com.fyber.inneractive.sdk.protobuf.k
    public final void a(byte[] bArr, int i, int i2) throws C0007z {
        b(bArr, i, i2);
    }

    public final int a() {
        return this.e - this.f;
    }
}
