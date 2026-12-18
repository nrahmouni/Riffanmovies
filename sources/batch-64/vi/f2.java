package vi;

import java.util.Arrays;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class f2 extends n1<ih.m> {
    public int[] a;
    public int b;

    public f2(int[] iArr) {
        this.a = iArr;
        this.b = ih.m.o(iArr);
        b(10);
    }

    public /* synthetic */ f2(int[] iArr, wh.i iVar) {
        this(iArr);
    }

    public final void e(int i) {
        n1.c(this, 0, 1, null);
        int[] iArr = this.a;
        int iD = d();
        this.b = iD + 1;
        ih.m.s(iArr, iD, i);
    }

    public void b(int i) {
        if (ih.m.o(this.a) < i) {
            int[] iArr = this.a;
            int[] iArrCopyOf = Arrays.copyOf(iArr, ci.i.b(i, ih.m.o(iArr) * 2));
            wh.p.f(iArrCopyOf, "copyOf(this, newSize)");
            this.a = ih.m.g(iArrCopyOf);
        }
    }

    public int d() {
        return this.b;
    }

    public int[] f() {
        int[] iArrCopyOf = Arrays.copyOf(this.a, d());
        wh.p.f(iArrCopyOf, "copyOf(this, newSize)");
        return ih.m.g(iArrCopyOf);
    }

    public /* bridge */ /* synthetic */ Object a() {
        return ih.m.e(f());
    }
}
