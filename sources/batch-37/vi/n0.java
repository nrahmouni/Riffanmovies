package vi;

import java.util.Arrays;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class n0 extends n1<int[]> {
    public int[] a;
    public int b;

    public final void e(int i) {
        n1.c(this, 0, 1, null);
        int[] iArr = this.a;
        int iD = d();
        this.b = iD + 1;
        iArr[iD] = i;
    }

    public n0(int[] iArr) {
        wh.p.g(iArr, "bufferWithData");
        this.a = iArr;
        this.b = iArr.length;
        b(10);
    }

    @Override // vi.n1
    public void b(int i) {
        int[] iArr = this.a;
        if (iArr.length < i) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, ci.i.b(i, iArr.length * 2));
            wh.p.f(iArrCopyOf, "copyOf(this, newSize)");
            this.a = iArrCopyOf;
        }
    }

    @Override // vi.n1
    public int d() {
        return this.b;
    }

    @Override // vi.n1
    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public int[] a() {
        int[] iArrCopyOf = Arrays.copyOf(this.a, d());
        wh.p.f(iArrCopyOf, "copyOf(this, newSize)");
        return iArrCopyOf;
    }
}
