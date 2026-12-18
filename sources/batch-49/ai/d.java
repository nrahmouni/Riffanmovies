package ai;

import ci.g;
import kotlin.random.Random;
import wh.p;

/* JADX INFO: compiled from: Random.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class d {
    public static final int g(int i, int i2) {
        return (i >>> (32 - i2)) & ((-i2) >> 31);
    }

    public static final String a(Object obj, Object obj2) {
        p.g(obj, "from");
        p.g(obj2, "until");
        return "Random range is empty: [" + obj + ", " + obj2 + ").";
    }

    public static final void b(double d, double d2) {
        if (!(d2 > d)) {
            throw new IllegalArgumentException(a(Double.valueOf(d), Double.valueOf(d2)).toString());
        }
    }

    public static final void c(int i, int i2) {
        if (!(i2 > i)) {
            throw new IllegalArgumentException(a(Integer.valueOf(i), Integer.valueOf(i2)).toString());
        }
    }

    public static final void d(long j, long j2) {
        if (!(j2 > j)) {
            throw new IllegalArgumentException(a(Long.valueOf(j), Long.valueOf(j2)).toString());
        }
    }

    public static final int f(Random random, g gVar) {
        p.g(random, "<this>");
        p.g(gVar, "range");
        if (!gVar.isEmpty()) {
            if (gVar.f() < Integer.MAX_VALUE) {
                return random.nextInt(gVar.e(), gVar.f() + 1);
            }
            return gVar.e() > Integer.MIN_VALUE ? random.nextInt(gVar.e() - 1, gVar.f()) + 1 : random.nextInt();
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + gVar);
    }

    public static final int e(int i) {
        return 31 - Integer.numberOfLeadingZeros(i);
    }
}
