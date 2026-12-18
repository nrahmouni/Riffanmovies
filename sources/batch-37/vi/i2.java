package vi;

import java.util.Arrays;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class i2 extends n1<ih.o> {
    public long[] a;
    public int b;

    public i2(long[] jArr) {
        this.a = jArr;
        this.b = ih.o.o(jArr);
        b(10);
    }

    public /* synthetic */ i2(long[] jArr, wh.i iVar) {
        this(jArr);
    }

    public final void e(long j) {
        n1.c(this, 0, 1, null);
        long[] jArr = this.a;
        int iD = d();
        this.b = iD + 1;
        ih.o.s(jArr, iD, j);
    }

    @Override // vi.n1
    public void b(int i) {
        if (ih.o.o(this.a) < i) {
            long[] jArr = this.a;
            long[] jArrCopyOf = Arrays.copyOf(jArr, ci.i.b(i, ih.o.o(jArr) * 2));
            wh.p.f(jArrCopyOf, "copyOf(this, newSize)");
            this.a = ih.o.g(jArrCopyOf);
        }
    }

    @Override // vi.n1
    public int d() {
        return this.b;
    }

    public long[] f() {
        long[] jArrCopyOf = Arrays.copyOf(this.a, d());
        wh.p.f(jArrCopyOf, "copyOf(this, newSize)");
        return ih.o.g(jArrCopyOf);
    }

    @Override // vi.n1
    public /* bridge */ /* synthetic */ ih.o a() {
        return ih.o.e(f());
    }
}
