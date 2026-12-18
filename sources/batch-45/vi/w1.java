package vi;

import java.util.Arrays;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class w1 extends n1<short[]> {
    public short[] a;
    public int b;

    public final void e(short s) {
        n1.c(this, 0, 1, null);
        short[] sArr = this.a;
        int iD = d();
        this.b = iD + 1;
        sArr[iD] = s;
    }

    public w1(short[] sArr) {
        wh.p.g(sArr, "bufferWithData");
        this.a = sArr;
        this.b = sArr.length;
        b(10);
    }

    public void b(int i) {
        short[] sArr = this.a;
        if (sArr.length < i) {
            short[] sArrCopyOf = Arrays.copyOf(sArr, ci.i.b(i, sArr.length * 2));
            wh.p.f(sArrCopyOf, "copyOf(this, newSize)");
            this.a = sArrCopyOf;
        }
    }

    public int d() {
        return this.b;
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public short[] a() {
        short[] sArrCopyOf = Arrays.copyOf(this.a, d());
        wh.p.f(sArrCopyOf, "copyOf(this, newSize)");
        return sArrCopyOf;
    }
}
