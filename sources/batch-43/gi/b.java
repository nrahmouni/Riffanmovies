package gi;

import com.squareup.picasso.Utils;
import fi.b0;
import kotlin.time.DurationUnit;
import wh.p;

/* JADX INFO: compiled from: Duration.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class b implements Comparable<b> {
    public static final a b = new a(null);
    public static final long c = i(0L);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f115d = d.j(4611686018427387903L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f116e = d.j(-4611686018427387903L);
    public final long a;

    /* JADX INFO: compiled from: Duration.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final long d(String str) {
            p.g(str, "value");
            try {
                return d.p(str, true);
            } catch (IllegalArgumentException e2) {
                throw new IllegalArgumentException("Invalid ISO duration string format: '" + str + "'.", e2);
            }
        }

        public final long a() {
            return b.f115d;
        }

        public final long b() {
            return b.f116e;
        }

        public final long c() {
            return b.c;
        }
    }

    public static final boolean A(long j) {
        return (((int) j) & 1) == 1;
    }

    public static final boolean B(long j) {
        return (((int) j) & 1) == 0;
    }

    public static final boolean D(long j) {
        return j < 0;
    }

    public static final /* synthetic */ b f(long j) {
        return new b(j);
    }

    public static boolean j(long j, Object obj) {
        return (obj instanceof b) && j == ((b) obj).K();
    }

    public static final boolean k(long j, long j2) {
        return j == j2;
    }

    public static final long x(long j) {
        return j >> 1;
    }

    public static int y(long j) {
        return Long.hashCode(j);
    }

    public final /* synthetic */ long K() {
        return this.a;
    }

    public boolean equals(Object obj) {
        return j(this.a, obj);
    }

    public int hashCode() {
        return y(this.a);
    }

    public static final boolean C(long j) {
        return j == f115d || j == f116e;
    }

    public static final double F(long j, DurationUnit durationUnit) {
        p.g(durationUnit, "unit");
        if (j == f115d) {
            return Double.POSITIVE_INFINITY;
        }
        if (j == f116e) {
            return Double.NEGATIVE_INFINITY;
        }
        return e.a(x(j), w(j), durationUnit);
    }

    public static final String G(long j) {
        StringBuilder sb = new StringBuilder();
        if (D(j)) {
            sb.append('-');
        }
        sb.append("PT");
        long jM = m(j);
        long jP = p(jM);
        int iT = t(jM);
        int iV = v(jM);
        int iU = u(jM);
        if (C(j)) {
            jP = 9999999999999L;
        }
        boolean z = true;
        boolean z2 = jP != 0;
        boolean z3 = (iV == 0 && iU == 0) ? false : true;
        if (iT == 0 && (!z3 || !z2)) {
            z = false;
        }
        if (z2) {
            sb.append(jP);
            sb.append('H');
        }
        if (z) {
            sb.append(iT);
            sb.append('M');
        }
        if (z3 || (!z2 && !z)) {
            e(j, sb, iV, iU, 9, "S", true);
        }
        return sb.toString();
    }

    public static final long H(long j, DurationUnit durationUnit) {
        p.g(durationUnit, "unit");
        if (j == f115d) {
            return Long.MAX_VALUE;
        }
        if (j == f116e) {
            return Long.MIN_VALUE;
        }
        return e.b(x(j), w(j), durationUnit);
    }

    public static String I(long j) {
        if (j == 0) {
            return "0s";
        }
        if (j == f115d) {
            return "Infinity";
        }
        if (j == f116e) {
            return "-Infinity";
        }
        boolean zD = D(j);
        StringBuilder sb = new StringBuilder();
        if (zD) {
            sb.append('-');
        }
        long jM = m(j);
        long jO = o(jM);
        int iN = n(jM);
        int iT = t(jM);
        int iV = v(jM);
        int iU = u(jM);
        int i = 0;
        boolean z = jO != 0;
        boolean z2 = iN != 0;
        boolean z3 = iT != 0;
        boolean z4 = (iV == 0 && iU == 0) ? false : true;
        if (z) {
            sb.append(jO);
            sb.append('d');
            i = 1;
        }
        if (z2 || (z && (z3 || z4))) {
            int i2 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iN);
            sb.append('h');
            i = i2;
        }
        if (z3 || (z4 && (z2 || z))) {
            int i3 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iT);
            sb.append('m');
            i = i3;
        }
        if (z4) {
            int i5 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            if (iV != 0 || z || z2 || z3) {
                e(j, sb, iV, iU, 9, "s", false);
            } else if (iU >= 1000000) {
                e(j, sb, iU / 1000000, iU % 1000000, 6, "ms", false);
            } else if (iU >= 1000) {
                e(j, sb, iU / Utils.THREAD_LEAK_CLEANING_MS, iU % Utils.THREAD_LEAK_CLEANING_MS, 3, "us", false);
            } else {
                sb.append(iU);
                sb.append("ns");
            }
            i = i5;
        }
        if (zD && i > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }

    public static int h(long j, long j2) {
        long j4 = j ^ j2;
        if (j4 < 0 || (((int) j4) & 1) == 0) {
            return p.j(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return D(j) ? -i : i;
    }

    public static final long o(long j) {
        return H(j, DurationUnit.DAYS);
    }

    public static final long p(long j) {
        return H(j, DurationUnit.HOURS);
    }

    public static final long r(long j) {
        return H(j, DurationUnit.MINUTES);
    }

    public static final long s(long j) {
        return H(j, DurationUnit.SECONDS);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(b bVar) {
        return g(bVar.K());
    }

    public int g(long j) {
        return h(this.a, j);
    }

    public String toString() {
        return I(this.a);
    }

    public /* synthetic */ b(long j) {
        this.a = j;
    }

    public static final long E(long j, long j2) {
        if (C(j)) {
            if (!z(j2) && (j2 ^ j) < 0) {
                throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
            }
            return j;
        }
        if (C(j2)) {
            return j2;
        }
        if ((((int) j) & 1) == (((int) j2) & 1)) {
            long jX = x(j) + x(j2);
            return B(j) ? d.m(jX) : d.k(jX);
        }
        if (A(j)) {
            return d(j, x(j), x(j2));
        }
        return d(j, x(j2), x(j));
    }

    public static final long J(long j) {
        return d.i(-x(j), ((int) j) & 1);
    }

    public static final long d(long j, long j2, long j4) {
        long jO = d.o(j4);
        long j5 = j2 + jO;
        boolean z = false;
        if (-4611686018426L <= j5 && j5 < 4611686018427L) {
            z = true;
        }
        if (!z) {
            return d.j(ci.i.g(j5, -4611686018427387903L, 4611686018427387903L));
        }
        return d.l(d.n(j5) + (j4 - d.n(jO)));
    }

    public static final void e(long j, StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        boolean z2;
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String strT0 = b0.t0(String.valueOf(i2), i3, '0');
            int i5 = -1;
            int length = strT0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i6 = length - 1;
                    if (strT0.charAt(length) != '0') {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        i5 = length;
                        break;
                    } else if (i6 < 0) {
                        break;
                    } else {
                        length = i6;
                    }
                }
            }
            int i7 = i5 + 1;
            if (!z && i7 < 3) {
                sb.append((CharSequence) strT0, 0, i7);
                p.f(sb, "append(...)");
            } else {
                sb.append((CharSequence) strT0, 0, ((i7 + 2) / 3) * 3);
                p.f(sb, "append(...)");
            }
        }
        sb.append(str);
    }

    public static long i(long j) {
        boolean z;
        if (c.a()) {
            boolean z2 = true;
            if (B(j)) {
                long jX = x(j);
                if (-4611686018426999999L > jX || jX >= 4611686018427000000L) {
                    z2 = false;
                }
                if (!z2) {
                    throw new AssertionError(x(j) + " ns is out of nanoseconds range");
                }
            } else {
                long jX2 = x(j);
                if (-4611686018427387903L <= jX2 && jX2 < 4611686018427387904L) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    long jX3 = x(j);
                    if (-4611686018426L > jX3 || jX3 >= 4611686018427L) {
                        z2 = false;
                    }
                    if (z2) {
                        throw new AssertionError(x(j) + " ms is denormalized");
                    }
                } else {
                    throw new AssertionError(x(j) + " ms is out of milliseconds range");
                }
            }
        }
        return j;
    }

    public static final long m(long j) {
        if (D(j)) {
            return J(j);
        }
        return j;
    }

    public static final int n(long j) {
        if (C(j)) {
            return 0;
        }
        return (int) (p(j) % ((long) 24));
    }

    public static final long q(long j) {
        if (A(j) && z(j)) {
            return x(j);
        }
        return H(j, DurationUnit.MILLISECONDS);
    }

    public static final int t(long j) {
        if (C(j)) {
            return 0;
        }
        return (int) (r(j) % ((long) 60));
    }

    public static final int u(long j) {
        long jX;
        if (C(j)) {
            return 0;
        }
        if (A(j)) {
            jX = d.n(x(j) % ((long) Utils.THREAD_LEAK_CLEANING_MS));
        } else {
            jX = x(j) % ((long) 1000000000);
        }
        return (int) jX;
    }

    public static final int v(long j) {
        if (C(j)) {
            return 0;
        }
        return (int) (s(j) % ((long) 60));
    }

    public static final DurationUnit w(long j) {
        if (B(j)) {
            return DurationUnit.NANOSECONDS;
        }
        return DurationUnit.MILLISECONDS;
    }

    public static final boolean z(long j) {
        return !C(j);
    }
}
