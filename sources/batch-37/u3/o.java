package u3;

import e5.h0;

/* JADX INFO: compiled from: TrackSampleTable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class o {
    public final l a;
    public final int b;
    public final long[] c;
    public final int[] d;
    public final int e;
    public final long[] f;
    public final int[] g;
    public final long h;

    public int a(long j) {
        for (int iH = h0.h(this.f, j, true, false); iH >= 0; iH--) {
            if ((this.g[iH] & 1) != 0) {
                return iH;
            }
        }
        return -1;
    }

    public int b(long j) {
        for (int iE = h0.e(this.f, j, true, false); iE < this.f.length; iE++) {
            if ((this.g[iE] & 1) != 0) {
                return iE;
            }
        }
        return -1;
    }

    public o(l lVar, long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
        boolean z;
        boolean z3;
        if (iArr.length == jArr2.length) {
            z = true;
        } else {
            z = false;
        }
        e5.a.a(z);
        if (jArr.length == jArr2.length) {
            z3 = true;
        } else {
            z3 = false;
        }
        e5.a.a(z3);
        e5.a.a(iArr2.length == jArr2.length);
        this.a = lVar;
        this.c = jArr;
        this.d = iArr;
        this.e = i;
        this.f = jArr2;
        this.g = iArr2;
        this.h = j;
        this.b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }
}
