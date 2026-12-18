package ci;

import java.util.NoSuchElementException;
import kotlin.random.Random;
import wh.p;

/* JADX INFO: compiled from: _Ranges.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class i extends h {
    public static final int b(int i, int i2) {
        return i < i2 ? i2 : i;
    }

    public static final long c(long j, long j2) {
        return j < j2 ? j2 : j;
    }

    public static final int d(int i, int i2) {
        return i > i2 ? i2 : i;
    }

    public static final long e(long j, long j2) {
        return j > j2 ? j2 : j;
    }

    public static final int f(int i, int i2, int i3) {
        if (i2 <= i3) {
            if (i < i2) {
                return i2;
            }
            return i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static final long g(long j, long j2, long j3) {
        if (j2 <= j3) {
            if (j < j2) {
                return j2;
            }
            return j > j3 ? j3 : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j3 + " is less than minimum " + j2 + '.');
    }

    public static final e h(int i, int i2) {
        return e.d.a(i, i2, -1);
    }

    public static final int i(g gVar, Random random) {
        p.g(gVar, "<this>");
        p.g(random, "random");
        try {
            return ai.d.f(random, gVar);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    public static final e j(e eVar, int i) {
        p.g(eVar, "<this>");
        h.a(i > 0, Integer.valueOf(i));
        e.a aVar = e.d;
        int iE = eVar.e();
        int iF = eVar.f();
        if (eVar.g() <= 0) {
            i = -i;
        }
        return aVar.a(iE, iF, i);
    }

    public static final g k(int i, int i2) {
        return i2 <= Integer.MIN_VALUE ? g.e.a() : new g(i, i2 - 1);
    }
}
