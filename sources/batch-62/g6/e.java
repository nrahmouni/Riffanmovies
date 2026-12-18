package g6;

import java.util.Arrays;

/* JADX INFO: compiled from: DefaultPlacement.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class e {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final byte[] d;

    public final void h() {
        int i2;
        int i4;
        int i5 = 0;
        int i7 = 0;
        int i8 = 4;
        while (true) {
            if (i8 == this.b && i5 == 0) {
                a(i7);
                i7++;
            }
            if (i8 == this.b - 2 && i5 == 0 && this.c % 4 != 0) {
                b(i7);
                i7++;
            }
            if (i8 == this.b - 2 && i5 == 0 && this.c % 8 == 4) {
                c(i7);
                i7++;
            }
            if (i8 == this.b + 4 && i5 == 2 && this.c % 8 == 0) {
                d(i7);
                i7++;
            }
            do {
                if (i8 < this.b && i5 >= 0 && g(i5, i8)) {
                    j(i8, i5, i7);
                    i7++;
                }
                i8 -= 2;
                i5 += 2;
                if (i8 < 0) {
                    break;
                }
            } while (i5 < this.c);
            int i9 = i8 + 1;
            int i10 = i5 + 3;
            do {
                if (i9 >= 0 && i10 < this.c && g(i10, i9)) {
                    j(i9, i10, i7);
                    i7++;
                }
                i9 += 2;
                i10 -= 2;
                i2 = this.b;
                if (i9 >= i2) {
                    break;
                }
            } while (i10 >= 0);
            i8 = i9 + 3;
            i5 = i10 + 1;
            if (i8 >= i2 && i5 >= (i4 = this.c)) {
                break;
            }
        }
        if (g(i4 - 1, i2 - 1)) {
            i(this.c - 1, this.b - 1, true);
            i(this.c - 2, this.b - 2, true);
        }
    }

    public final void a(int i2) {
        f(this.b - 1, 0, i2, 1);
        f(this.b - 1, 1, i2, 2);
        f(this.b - 1, 2, i2, 3);
        f(0, this.c - 2, i2, 4);
        f(0, this.c - 1, i2, 5);
        f(1, this.c - 1, i2, 6);
        f(2, this.c - 1, i2, 7);
        f(3, this.c - 1, i2, 8);
    }

    public final void b(int i2) {
        f(this.b - 3, 0, i2, 1);
        f(this.b - 2, 0, i2, 2);
        f(this.b - 1, 0, i2, 3);
        f(0, this.c - 4, i2, 4);
        f(0, this.c - 3, i2, 5);
        f(0, this.c - 2, i2, 6);
        f(0, this.c - 1, i2, 7);
        f(1, this.c - 1, i2, 8);
    }

    public final void c(int i2) {
        f(this.b - 3, 0, i2, 1);
        f(this.b - 2, 0, i2, 2);
        f(this.b - 1, 0, i2, 3);
        f(0, this.c - 2, i2, 4);
        f(0, this.c - 1, i2, 5);
        f(1, this.c - 1, i2, 6);
        f(2, this.c - 1, i2, 7);
        f(3, this.c - 1, i2, 8);
    }

    public final void d(int i2) {
        f(this.b - 1, 0, i2, 1);
        f(this.b - 1, this.c - 1, i2, 2);
        f(0, this.c - 3, i2, 3);
        f(0, this.c - 2, i2, 4);
        f(0, this.c - 1, i2, 5);
        f(1, this.c - 3, i2, 6);
        f(1, this.c - 2, i2, 7);
        f(1, this.c - 1, i2, 8);
    }

    public final boolean e(int i2, int i4) {
        return this.d[(i4 * this.c) + i2] == 1;
    }

    public final void f(int i2, int i4, int i5, int i7) {
        if (i2 < 0) {
            int i8 = this.b;
            i2 += i8;
            i4 += 4 - ((i8 + 4) % 8);
        }
        if (i4 < 0) {
            int i9 = this.c;
            i4 += i9;
            i2 += 4 - ((i9 + 4) % 8);
        }
        i(i4, i2, (this.a.charAt(i5) & (1 << (8 - i7))) != 0);
    }

    public final boolean g(int i2, int i4) {
        return this.d[(i4 * this.c) + i2] < 0;
    }

    public final void i(int i2, int i4, boolean z) {
        this.d[(i4 * this.c) + i2] = z ? (byte) 1 : (byte) 0;
    }

    public final void j(int i2, int i4, int i5) {
        int i7 = i2 - 2;
        int i8 = i4 - 2;
        f(i7, i8, i5, 1);
        int i9 = i4 - 1;
        f(i7, i9, i5, 2);
        int i10 = i2 - 1;
        f(i10, i8, i5, 3);
        f(i10, i9, i5, 4);
        f(i10, i4, i5, 5);
        f(i2, i8, i5, 6);
        f(i2, i9, i5, 7);
        f(i2, i4, i5, 8);
    }

    public e(CharSequence charSequence, int i2, int i4) {
        this.a = charSequence;
        this.c = i2;
        this.b = i4;
        byte[] bArr = new byte[i2 * i4];
        this.d = bArr;
        Arrays.fill(bArr, (byte) -1);
    }
}
