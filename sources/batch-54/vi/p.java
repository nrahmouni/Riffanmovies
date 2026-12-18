package vi;

import java.util.Arrays;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class p extends n1<char[]> {
    public char[] a;
    public int b;

    public final void e(char c) {
        n1.c(this, 0, 1, null);
        char[] cArr = this.a;
        int iD = d();
        this.b = iD + 1;
        cArr[iD] = c;
    }

    public p(char[] cArr) {
        wh.p.g(cArr, "bufferWithData");
        this.a = cArr;
        this.b = cArr.length;
        b(10);
    }

    public void b(int i) {
        char[] cArr = this.a;
        if (cArr.length < i) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, ci.i.b(i, cArr.length * 2));
            wh.p.f(cArrCopyOf, "copyOf(this, newSize)");
            this.a = cArrCopyOf;
        }
    }

    public int d() {
        return this.b;
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public char[] a() {
        char[] cArrCopyOf = Arrays.copyOf(this.a, d());
        wh.p.f(cArrCopyOf, "copyOf(this, newSize)");
        return cArrCopyOf;
    }
}
