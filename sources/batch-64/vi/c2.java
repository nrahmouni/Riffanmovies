package vi;

import java.util.Arrays;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class c2 extends n1<ih.k> {
    public byte[] a;
    public int b;

    public c2(byte[] bArr) {
        this.a = bArr;
        this.b = ih.k.o(bArr);
        b(10);
    }

    public /* synthetic */ c2(byte[] bArr, wh.i iVar) {
        this(bArr);
    }

    public final void e(byte b) {
        n1.c(this, 0, 1, null);
        byte[] bArr = this.a;
        int iD = d();
        this.b = iD + 1;
        ih.k.s(bArr, iD, b);
    }

    public void b(int i) {
        if (ih.k.o(this.a) < i) {
            byte[] bArr = this.a;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, ci.i.b(i, ih.k.o(bArr) * 2));
            wh.p.f(bArrCopyOf, "copyOf(this, newSize)");
            this.a = ih.k.g(bArrCopyOf);
        }
    }

    public int d() {
        return this.b;
    }

    public byte[] f() {
        byte[] bArrCopyOf = Arrays.copyOf(this.a, d());
        wh.p.f(bArrCopyOf, "copyOf(this, newSize)");
        return ih.k.g(bArrCopyOf);
    }

    public /* bridge */ /* synthetic */ Object a() {
        return ih.k.e(f());
    }
}
