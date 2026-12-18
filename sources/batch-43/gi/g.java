package gi;

import kotlin.time.DurationUnit;
import wh.p;

/* JADX INFO: compiled from: longSaturatedMath.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class g {
    public static final long a(long j) {
        return j < 0 ? b.b.b() : b.b.a();
    }

    public static final long b(long j, long j2, DurationUnit durationUnit) {
        p.g(durationUnit, "unit");
        return ((1 | (j2 - 1)) > Long.MAX_VALUE ? 1 : ((1 | (j2 - 1)) == Long.MAX_VALUE ? 0 : -1)) == 0 ? b.J(a(j2)) : c(j, j2, durationUnit);
    }

    public static final long c(long j, long j2, DurationUnit durationUnit) {
        long j4 = j - j2;
        if (((j4 ^ j) & (~(j4 ^ j2))) >= 0) {
            return d.t(j4, durationUnit);
        }
        DurationUnit durationUnit2 = DurationUnit.MILLISECONDS;
        if (durationUnit.compareTo(durationUnit2) >= 0) {
            return b.J(a(j4));
        }
        long jB = e.b(1L, durationUnit2, durationUnit);
        long j5 = (j / jB) - (j2 / jB);
        long j6 = (j % jB) - (j2 % jB);
        b.a aVar = b.b;
        return b.E(d.t(j5, durationUnit2), d.t(j6, durationUnit));
    }

    public static final long d(long j, long j2, DurationUnit durationUnit) {
        p.g(durationUnit, "unit");
        if (((j2 - 1) | 1) == Long.MAX_VALUE) {
            return j == j2 ? b.b.c() : b.J(a(j2));
        }
        return (1 | (j - 1)) == Long.MAX_VALUE ? a(j) : c(j, j2, durationUnit);
    }
}
