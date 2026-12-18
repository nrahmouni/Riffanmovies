package vi;

import java.util.Arrays;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class d0 extends n1<float[]> {
    public float[] a;
    public int b;

    public final void e(float f) {
        n1.c(this, 0, 1, null);
        float[] fArr = this.a;
        int iD = d();
        this.b = iD + 1;
        fArr[iD] = f;
    }

    public d0(float[] fArr) {
        wh.p.g(fArr, "bufferWithData");
        this.a = fArr;
        this.b = fArr.length;
        b(10);
    }

    public void b(int i) {
        float[] fArr = this.a;
        if (fArr.length < i) {
            float[] fArrCopyOf = Arrays.copyOf(fArr, ci.i.b(i, fArr.length * 2));
            wh.p.f(fArrCopyOf, "copyOf(this, newSize)");
            this.a = fArrCopyOf;
        }
    }

    public int d() {
        return this.b;
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public float[] a() {
        float[] fArrCopyOf = Arrays.copyOf(this.a, d());
        wh.p.f(fArrCopyOf, "copyOf(this, newSize)");
        return fArrCopyOf;
    }
}
