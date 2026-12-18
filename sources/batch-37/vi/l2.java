package vi;

import java.util.Arrays;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class l2 extends n1<ih.r> {
    public short[] a;
    public int b;

    public l2(short[] sArr) {
        this.a = sArr;
        this.b = ih.r.o(sArr);
        b(10);
    }

    public /* synthetic */ l2(short[] sArr, wh.i iVar) {
        this(sArr);
    }

    public final void e(short s) {
        n1.c(this, 0, 1, null);
        short[] sArr = this.a;
        int iD = d();
        this.b = iD + 1;
        ih.r.s(sArr, iD, s);
    }

    @Override // vi.n1
    public void b(int i) {
        if (ih.r.o(this.a) < i) {
            short[] sArr = this.a;
            short[] sArrCopyOf = Arrays.copyOf(sArr, ci.i.b(i, ih.r.o(sArr) * 2));
            wh.p.f(sArrCopyOf, "copyOf(this, newSize)");
            this.a = ih.r.g(sArrCopyOf);
        }
    }

    @Override // vi.n1
    public int d() {
        return this.b;
    }

    public short[] f() {
        short[] sArrCopyOf = Arrays.copyOf(this.a, d());
        wh.p.f(sArrCopyOf, "copyOf(this, newSize)");
        return ih.r.g(sArrCopyOf);
    }

    @Override // vi.n1
    public /* bridge */ /* synthetic */ ih.r a() {
        return ih.r.e(f());
    }
}
