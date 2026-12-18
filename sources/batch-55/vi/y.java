package vi;

import java.util.Arrays;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class y extends n1<double[]> {
    public double[] a;
    public int b;

    public final void e(double d) {
        n1.c(this, 0, 1, null);
        double[] dArr = this.a;
        int iD = d();
        this.b = iD + 1;
        dArr[iD] = d;
    }

    public y(double[] dArr) {
        wh.p.g(dArr, "bufferWithData");
        this.a = dArr;
        this.b = dArr.length;
        b(10);
    }

    public void b(int i) {
        double[] dArr = this.a;
        if (dArr.length < i) {
            double[] dArrCopyOf = Arrays.copyOf(dArr, ci.i.b(i, dArr.length * 2));
            wh.p.f(dArrCopyOf, "copyOf(this, newSize)");
            this.a = dArrCopyOf;
        }
    }

    public int d() {
        return this.b;
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public double[] a() {
        double[] dArrCopyOf = Arrays.copyOf(this.a, d());
        wh.p.f(dArrCopyOf, "copyOf(this, newSize)");
        return dArrCopyOf;
    }
}
