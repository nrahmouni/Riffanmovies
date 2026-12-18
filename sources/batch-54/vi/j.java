package vi;

import java.util.Arrays;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class j extends n1<byte[]> {
    public byte[] a;
    public int b;

    public final void e(byte b) {
        n1.c(this, 0, 1, null);
        byte[] bArr = this.a;
        int iD = d();
        this.b = iD + 1;
        bArr[iD] = b;
    }

    public j(byte[] bArr) {
        wh.p.g(bArr, "bufferWithData");
        this.a = bArr;
        this.b = bArr.length;
        b(10);
    }

    public void b(int i) {
        byte[] bArr = this.a;
        if (bArr.length < i) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, ci.i.b(i, bArr.length * 2));
            wh.p.f(bArrCopyOf, "copyOf(this, newSize)");
            this.a = bArrCopyOf;
        }
    }

    public int d() {
        return this.b;
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public byte[] a() {
        byte[] bArrCopyOf = Arrays.copyOf(this.a, d());
        wh.p.f(bArrCopyOf, "copyOf(this, newSize)");
        return bArrCopyOf;
    }
}
