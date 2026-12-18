package i4;

import androidx.annotation.Nullable;
import j3.u0;

/* JADX INFO: compiled from: SinglePeriodTimeline.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class l0 extends u0 {
    public static final Object m = new Object();
    public final long b;
    public final long c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f63e;
    public final long f;
    public final long g;
    public final boolean h;
    public final boolean i;
    public final boolean j;

    @Nullable
    public final Object k;

    @Nullable
    public final Object l;

    public l0(long j, boolean z, boolean z2, boolean z3, @Nullable Object obj, @Nullable Object obj2) {
        this(j, j, 0L, 0L, z, z2, z3, obj, obj2);
    }

    public u0.b g(int i, u0.b bVar, boolean z) {
        e5.a.c(i, 0, 1);
        return bVar.o(null, z ? m : null, 0, this.d, -this.f);
    }

    public int i() {
        return 1;
    }

    public Object m(int i) {
        e5.a.c(i, 0, 1);
        return m;
    }

    public int p() {
        return 1;
    }

    public l0(long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, @Nullable Object obj, @Nullable Object obj2) {
        this(-9223372036854775807L, -9223372036854775807L, j, j2, j3, j4, z, z2, z3, obj, obj2);
    }

    public int b(Object obj) {
        return m.equals(obj) ? 0 : -1;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029 */
    public u0.c o(int i, u0.c cVar, long j) {
        long j2;
        e5.a.c(i, 0, 1);
        long j3 = this.g;
        boolean z = this.i;
        if (!z || j == 0) {
            j2 = j3;
        } else {
            long j4 = this.f63e;
            if (j4 != -9223372036854775807L) {
                j3 += j;
                if (j3 <= j4) {
                    j2 = j3;
                }
            }
            j2 = -9223372036854775807L;
        }
        return cVar.e(u0.c.n, this.k, this.l, this.b, this.c, this.h, z, this.j, j2, this.f63e, 0, 0, this.f);
    }

    public l0(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, @Nullable Object obj, @Nullable Object obj2) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.f63e = j4;
        this.f = j5;
        this.g = j6;
        this.h = z;
        this.i = z2;
        this.j = z3;
        this.l = obj;
        this.k = obj2;
    }
}
