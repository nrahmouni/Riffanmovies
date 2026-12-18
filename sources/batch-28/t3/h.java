package t3;

import androidx.annotation.Nullable;
import e5.h0;
import e5.k;
import e5.r;
import o3.q;
import o3.s;
import o3.t;

/* JADX INFO: compiled from: XingSeeker.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class h implements f {
    public final long a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    @Nullable
    public final long[] f;

    public h(long j, int i, long j2) {
        this(j, i, j2, -1L, null);
    }

    public h(long j, int i, long j2, long j3, @Nullable long[] jArr) {
        this.a = j;
        this.b = i;
        this.c = j2;
        this.f = jArr;
        this.d = j3;
        this.e = j3 != -1 ? j + j3 : -1L;
    }

    @Nullable
    public static h a(long j, long j2, q qVar, r rVar) {
        int iC;
        int i = qVar.g;
        int i2 = qVar.d;
        int iJ = rVar.j();
        if ((iJ & 1) != 1 || (iC = rVar.C()) == 0) {
            return null;
        }
        long jR0 = h0.r0(iC, ((long) i) * 1000000, i2);
        if ((iJ & 6) != 6) {
            return new h(j2, qVar.c, jR0);
        }
        long jA = rVar.A();
        long[] jArr = new long[100];
        for (int i3 = 0; i3 < 100; i3++) {
            jArr[i3] = rVar.y();
        }
        if (j != -1) {
            long j3 = j2 + jA;
            if (j != j3) {
                k.h("XingSeeker", "XING data size mismatch: " + j + ", " + j3);
            }
        }
        return new h(j2, qVar.c, jR0, jA, jArr);
    }

    public final long b(int i) {
        return (this.c * ((long) i)) / 100;
    }

    @Override // t3.f
    public long getDataEndPosition() {
        return this.e;
    }

    public long getDurationUs() {
        return this.c;
    }

    @Override // t3.f
    public long getTimeUs(long j) {
        long j2 = j - this.a;
        if (!isSeekable() || j2 <= this.b) {
            return 0L;
        }
        long[] jArr = (long[]) e5.a.e(this.f);
        double d = (j2 * 256.0d) / this.d;
        int iH = h0.h(jArr, (long) d, true, true);
        long jB = b(iH);
        long j3 = jArr[iH];
        int i = iH + 1;
        long jB2 = b(i);
        long j4 = iH == 99 ? 256L : jArr[i];
        return jB + Math.round((j3 == j4 ? 0.0d : (d - j3) / (j4 - j3)) * (jB2 - jB));
    }

    public boolean isSeekable() {
        return this.f != null;
    }

    public s.a getSeekPoints(long j) {
        double d;
        if (!isSeekable()) {
            return new s.a(new t(0L, this.a + ((long) this.b)));
        }
        long jR = h0.r(j, 0L, this.c);
        double d2 = (jR * 100.0d) / this.c;
        double d3 = 0.0d;
        if (d2 > 0.0d) {
            if (d2 >= 100.0d) {
                d3 = 256.0d;
            } else {
                int i = (int) d2;
                long[] jArr = (long[]) e5.a.e(this.f);
                double d4 = jArr[i];
                if (i == 99) {
                    d = 256.0d;
                } else {
                    d = jArr[i + 1];
                }
                d3 = d4 + ((d2 - ((double) i)) * (d - d4));
            }
        }
        return new s.a(new t(jR, this.a + h0.r(Math.round((d3 / 256.0d) * this.d), this.b, this.d - 1)));
    }
}
