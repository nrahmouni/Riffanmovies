package o3;

import e5.h0;

/* JADX INFO: compiled from: ConstantBitrateSeekMap.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class c implements s {
    public final long a;
    public final long b;
    public final int c;
    public final long d;
    public final int e;
    public final long f;

    public static long c(long j4, long j5, int i) {
        return ((Math.max(0L, j4 - j5) * 8) * 1000000) / ((long) i);
    }

    public final long a(long j4) {
        long j5 = (j4 * ((long) this.e)) / 8000000;
        int i = this.c;
        return this.b + h0.r((j5 / ((long) i)) * ((long) i), 0L, this.d - ((long) i));
    }

    public long b(long j4) {
        return c(j4, this.b, this.e);
    }

    @Override // o3.s
    public long getDurationUs() {
        return this.f;
    }

    @Override // o3.s
    public s.a getSeekPoints(long j4) {
        if (this.d == -1) {
            return new s.a(new t(0L, this.b));
        }
        long jA = a(j4);
        long jB = b(jA);
        t tVar = new t(jB, jA);
        if (jB < j4) {
            int i = this.c;
            if (((long) i) + jA < this.a) {
                long j5 = jA + ((long) i);
                return new s.a(tVar, new t(b(j5), j5));
            }
        }
        return new s.a(tVar);
    }

    @Override // o3.s
    public boolean isSeekable() {
        return this.d != -1;
    }

    public c(long j4, long j5, int i, int i2) {
        this.a = j4;
        this.b = j5;
        this.c = i2 == -1 ? 1 : i2;
        this.e = i;
        if (j4 == -1) {
            this.d = -1L;
            this.f = -9223372036854775807L;
        } else {
            this.d = j4 - j5;
            this.f = c(j4, j5, i);
        }
    }
}
