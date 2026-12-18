package t3;

import androidx.annotation.Nullable;
import e5.h0;
import e5.k;
import e5.r;
import o3.q;
import o3.s;
import o3.t;

/* JADX INFO: compiled from: VbriSeeker.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class g implements f {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;

    public boolean isSeekable() {
        return true;
    }

    @Nullable
    public static g a(long j, long j2, q qVar, r rVar) {
        int iY;
        rVar.M(10);
        int iJ = rVar.j();
        if (iJ <= 0) {
            return null;
        }
        int i = qVar.d;
        long jR0 = h0.r0(iJ, 1000000 * ((long) (i >= 32000 ? 1152 : 576)), i);
        int iE = rVar.E();
        int iE2 = rVar.E();
        int iE3 = rVar.E();
        rVar.M(2);
        long j3 = j2 + ((long) qVar.c);
        long[] jArr = new long[iE];
        long[] jArr2 = new long[iE];
        int i2 = 0;
        long j4 = j2;
        while (i2 < iE) {
            int i3 = iE2;
            long j6 = j3;
            jArr[i2] = (((long) i2) * jR0) / ((long) iE);
            jArr2[i2] = Math.max(j4, j6);
            if (iE3 == 1) {
                iY = rVar.y();
            } else if (iE3 == 2) {
                iY = rVar.E();
            } else if (iE3 == 3) {
                iY = rVar.B();
            } else {
                if (iE3 != 4) {
                    return null;
                }
                iY = rVar.C();
            }
            j4 += (long) (iY * i3);
            i2++;
            j3 = j6;
            iE2 = i3;
        }
        if (j != -1 && j != j4) {
            k.h("VbriSeeker", "VBRI data size mismatch: " + j + ", " + j4);
        }
        return new g(jArr, jArr2, jR0, j4);
    }

    @Override // t3.f
    public long getDataEndPosition() {
        return this.d;
    }

    public long getDurationUs() {
        return this.c;
    }

    public s.a getSeekPoints(long j) {
        int iH = h0.h(this.a, j, true, true);
        t tVar = new t(this.a[iH], this.b[iH]);
        if (tVar.a >= j || iH == this.a.length - 1) {
            return new s.a(tVar);
        }
        int i = iH + 1;
        return new s.a(tVar, new t(this.a[i], this.b[i]));
    }

    @Override // t3.f
    public long getTimeUs(long j) {
        return this.a[h0.h(this.b, j, true, true)];
    }

    public g(long[] jArr, long[] jArr2, long j, long j2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
    }
}
