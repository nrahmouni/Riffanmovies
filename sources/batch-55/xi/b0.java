package xi;

import java.util.Arrays;

/* JADX INFO: compiled from: JsonToStringWriter.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b0 implements h0 {
    public char[] a = h.a.b();
    public int b;

    @Override // xi.h0
    public void a(char c) {
        e(1);
        char[] cArr = this.a;
        int i = this.b;
        this.b = i + 1;
        cArr[i] = c;
    }

    public final int f(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = this.a;
        if (cArr.length <= i3) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, ci.i.b(i3, i * 2));
            wh.p.f(cArrCopyOf, "copyOf(this, newSize)");
            this.a = cArrCopyOf;
        }
        return i;
    }

    @Override // xi.h0
    public void b(String str) {
        wh.p.g(str, "text");
        e(str.length() + 2);
        char[] cArr = this.a;
        int i = this.b;
        int i2 = i + 1;
        cArr[i] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i2);
        int i3 = length + i2;
        for (int i4 = i2; i4 < i3; i4++) {
            char c = cArr[i4];
            if (c < o0.a().length && o0.a()[c] != 0) {
                d(i4 - i2, i4, str);
                return;
            }
        }
        cArr[i3] = '\"';
        this.b = i3 + 1;
    }

    @Override // xi.h0
    public void c(String str) {
        wh.p.g(str, "text");
        int length = str.length();
        if (length == 0) {
            return;
        }
        e(length);
        str.getChars(0, str.length(), this.a, this.b);
        this.b += length;
    }

    public final void e(int i) {
        f(this.b, i);
    }

    public void g() {
        h.a.a(this.a);
    }

    public String toString() {
        return new String(this.a, 0, this.b);
    }

    public final void d(int i, int i2, String str) {
        byte b;
        int length = str.length();
        while (i < length) {
            int iF = f(i2, 2);
            char cCharAt = str.charAt(i);
            if (cCharAt >= o0.a().length || (b = o0.a()[cCharAt]) == 0) {
                int i3 = iF + 1;
                this.a[iF] = cCharAt;
                i2 = i3;
            } else if (b == 1) {
                String str2 = o0.b()[cCharAt];
                wh.p.d(str2);
                int iF2 = f(iF, str2.length());
                str2.getChars(0, str2.length(), this.a, iF2);
                i2 = iF2 + str2.length();
                this.b = i2;
            } else {
                char[] cArr = this.a;
                cArr[iF] = '\\';
                cArr[iF + 1] = (char) b;
                i2 = iF + 2;
                this.b = i2;
            }
            i++;
        }
        int iF3 = f(i2, 1);
        this.a[iF3] = '\"';
        this.b = iF3 + 1;
    }

    @Override // xi.h0
    public void writeLong(long j) {
        c(String.valueOf(j));
    }
}
