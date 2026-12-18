package vi;

import java.util.Arrays;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class x0 extends n1<long[]> {
    public long[] a;
    public int b;

    public final void e(long j) {
        n1.c(this, 0, 1, null);
        long[] jArr = this.a;
        int iD = d();
        this.b = iD + 1;
        jArr[iD] = j;
    }

    public x0(long[] jArr) {
        wh.p.g(jArr, "bufferWithData");
        this.a = jArr;
        this.b = jArr.length;
        b(10);
    }

    public void b(int i) {
        long[] jArr = this.a;
        if (jArr.length < i) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, ci.i.b(i, jArr.length * 2));
            wh.p.f(jArrCopyOf, "copyOf(this, newSize)");
            this.a = jArrCopyOf;
        }
    }

    public int d() {
        return this.b;
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public long[] a() {
        long[] jArrCopyOf = Arrays.copyOf(this.a, d());
        wh.p.f(jArrCopyOf, "copyOf(this, newSize)");
        return jArrCopyOf;
    }
}
