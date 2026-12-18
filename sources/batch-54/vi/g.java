package vi;

import java.util.Arrays;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class g extends n1<boolean[]> {
    public boolean[] a;
    public int b;

    public final void e(boolean z) {
        n1.c(this, 0, 1, null);
        boolean[] zArr = this.a;
        int iD = d();
        this.b = iD + 1;
        zArr[iD] = z;
    }

    public g(boolean[] zArr) {
        wh.p.g(zArr, "bufferWithData");
        this.a = zArr;
        this.b = zArr.length;
        b(10);
    }

    public void b(int i) {
        boolean[] zArr = this.a;
        if (zArr.length < i) {
            boolean[] zArrCopyOf = Arrays.copyOf(zArr, ci.i.b(i, zArr.length * 2));
            wh.p.f(zArrCopyOf, "copyOf(this, newSize)");
            this.a = zArrCopyOf;
        }
    }

    public int d() {
        return this.b;
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public boolean[] a() {
        boolean[] zArrCopyOf = Arrays.copyOf(this.a, d());
        wh.p.f(zArrCopyOf, "copyOf(this, newSize)");
        return zArrCopyOf;
    }
}
