package k4;

import i4.h0;
import o3.u;

/* JADX INFO: compiled from: BaseMediaChunkOutput.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c implements e.b {
    public final int[] a;
    public final h0[] b;

    @Override // k4.e.b
    public u track(int i, int i2) {
        int i3 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i3 >= iArr.length) {
                e5.k.c("BaseMediaChunkOutput", "Unmatched track of type: " + i2);
                return new o3.f();
            }
            if (i2 == iArr[i3]) {
                return this.b[i3];
            }
            i3++;
        }
    }

    public int[] a() {
        int[] iArr = new int[this.b.length];
        int i = 0;
        while (true) {
            h0[] h0VarArr = this.b;
            if (i >= h0VarArr.length) {
                return iArr;
            }
            h0 h0Var = h0VarArr[i];
            if (h0Var != null) {
                iArr[i] = h0Var.A();
            }
            i++;
        }
    }

    public void b(long j) {
        for (h0 h0Var : this.b) {
            if (h0Var != null) {
                h0Var.T(j);
            }
        }
    }

    public c(int[] iArr, h0[] h0VarArr) {
        this.a = iArr;
        this.b = h0VarArr;
    }
}
