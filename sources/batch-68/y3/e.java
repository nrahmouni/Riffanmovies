package y3;

import e5.h0;
import o3.s;
import o3.t;

/* JADX INFO: compiled from: WavSeekMap.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class e implements s {
    public final c a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public boolean isSeekable() {
        return true;
    }

    public final long a(long j2) {
        return h0.r0(j2 * ((long) this.b), 1000000L, this.a.c);
    }

    public long getDurationUs() {
        return this.e;
    }

    public s.a getSeekPoints(long j2) {
        long jR = h0.r((((long) this.a.c) * j2) / (((long) this.b) * 1000000), 0L, this.d - 1);
        long j3 = this.c + (((long) this.a.e) * jR);
        long jA = a(jR);
        t tVar = new t(jA, j3);
        if (jA >= j2 || jR == this.d - 1) {
            return new s.a(tVar);
        }
        long j4 = jR + 1;
        return new s.a(tVar, new t(a(j4), this.c + (((long) this.a.e) * j4)));
    }

    public e(c cVar, int i, long j2, long j3) {
        this.a = cVar;
        this.b = i;
        this.c = j2;
        long j4 = (j3 - j2) / ((long) cVar.e);
        this.d = j4;
        this.e = a(j4);
    }
}
