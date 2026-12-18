package gi;

import fi.b0;
import fi.d0;
import fi.y;
import java.util.Collection;
import java.util.Iterator;
import jh.g0;
import kotlin.time.DurationUnit;
import wh.p;

/* JADX INFO: compiled from: Duration.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class d {
    public static final long i(long j, int i) {
        return b.i((j << 1) + ((long) i));
    }

    public static final long j(long j) {
        return b.i((j << 1) + 1);
    }

    public static final long l(long j) {
        return b.i(j << 1);
    }

    public static final long n(long j) {
        return j * ((long) 1000000);
    }

    public static final long p(String str, boolean z) {
        String str2 = str;
        int length = str.length();
        if (length == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        b.a aVar = b.b;
        long jC = aVar.c();
        char cCharAt = str2.charAt(0);
        boolean z2 = true;
        int length2 = (cCharAt == '+' || cCharAt == '-') ? 1 : 0;
        boolean z3 = length2 > 0;
        boolean z4 = z3 && b0.N0(str2, '-', false, 2, null);
        if (length <= length2) {
            throw new IllegalArgumentException("No components");
        }
        char c = ':';
        char c2 = '0';
        if (str2.charAt(length2) == 'P') {
            int i = length2 + 1;
            if (i == length) {
                throw new IllegalArgumentException();
            }
            DurationUnit durationUnit = null;
            boolean z5 = false;
            while (i < length) {
                if (str2.charAt(i) != 'T') {
                    int i2 = i;
                    while (i2 < str.length()) {
                        char cCharAt2 = str2.charAt(i2);
                        if (!(((c2 > cCharAt2 || cCharAt2 >= c) ? false : z2) || b0.T("+-.", cCharAt2, false, 2, null))) {
                            break;
                        }
                        i2++;
                        c = ':';
                        c2 = '0';
                        z2 = true;
                    }
                    p.e(str2, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring = str2.substring(i, i2);
                    p.f(strSubstring, "substring(...)");
                    if (strSubstring.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    int length3 = i + strSubstring.length();
                    if (!(length3 >= 0 && length3 < str.length())) {
                        throw new IllegalArgumentException("Missing unit for value " + strSubstring);
                    }
                    char cCharAt3 = str2.charAt(length3);
                    i = length3 + 1;
                    DurationUnit durationUnitD = f.d(cCharAt3, z5);
                    if (durationUnit != null && durationUnit.compareTo(durationUnitD) <= 0) {
                        throw new IllegalArgumentException("Unexpected order of duration components");
                    }
                    int iH0 = b0.h0(strSubstring, '.', 0, false, 6, null);
                    if (durationUnitD != DurationUnit.SECONDS || iH0 <= 0) {
                        jC = b.E(jC, t(q(strSubstring), durationUnitD));
                    } else {
                        p.e(strSubstring, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring2 = strSubstring.substring(0, iH0);
                        p.f(strSubstring2, "substring(...)");
                        long jE = b.E(jC, t(q(strSubstring2), durationUnitD));
                        p.e(strSubstring, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring3 = strSubstring.substring(iH0);
                        p.f(strSubstring3, "substring(...)");
                        jC = b.E(jE, r(Double.parseDouble(strSubstring3), durationUnitD));
                    }
                    durationUnit = durationUnitD;
                    c = ':';
                    c2 = '0';
                    z2 = true;
                    str2 = str;
                } else {
                    if (z5 || (i = i + 1) == length) {
                        throw new IllegalArgumentException();
                    }
                    z5 = z2;
                }
            }
        } else {
            if (z) {
                throw new IllegalArgumentException();
            }
            String str3 = "Unexpected order of duration components";
            if (y.E(str, length2, "Infinity", 0, Math.max(length - length2, 8), true)) {
                jC = aVar.a();
            } else {
                boolean z6 = !z3;
                if (z3 && str.charAt(length2) == '(' && d0.h1(str) == ')') {
                    length2++;
                    length--;
                    if (length2 == length) {
                        throw new IllegalArgumentException("No components");
                    }
                    z6 = true;
                }
                boolean z7 = false;
                DurationUnit durationUnit2 = null;
                while (length2 < length) {
                    if (z7 && z6) {
                        while (length2 < str.length()) {
                            if (!(str.charAt(length2) == ' ')) {
                                break;
                            }
                            length2++;
                        }
                    }
                    int i3 = length2;
                    while (i3 < str.length()) {
                        char cCharAt4 = str.charAt(i3);
                        if (!(('0' <= cCharAt4 && cCharAt4 < ':') || cCharAt4 == '.')) {
                            break;
                        }
                        i3++;
                    }
                    p.e(str, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring4 = str.substring(length2, i3);
                    p.f(strSubstring4, "substring(...)");
                    if (strSubstring4.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    int length4 = length2 + strSubstring4.length();
                    int i5 = length4;
                    while (i5 < str.length()) {
                        char cCharAt5 = str.charAt(i5);
                        if (!('a' <= cCharAt5 && cCharAt5 < '{')) {
                            break;
                        }
                        i5++;
                    }
                    p.e(str, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring5 = str.substring(length4, i5);
                    p.f(strSubstring5, "substring(...)");
                    length2 = length4 + strSubstring5.length();
                    DurationUnit durationUnitE = f.e(strSubstring5);
                    if (durationUnit2 != null && durationUnit2.compareTo(durationUnitE) <= 0) {
                        throw new IllegalArgumentException(str3);
                    }
                    String str4 = str3;
                    int iH1 = b0.h0(strSubstring4, '.', 0, false, 6, null);
                    if (iH1 > 0) {
                        p.e(strSubstring4, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring6 = strSubstring4.substring(0, iH1);
                        p.f(strSubstring6, "substring(...)");
                        long jE2 = b.E(jC, t(Long.parseLong(strSubstring6), durationUnitE));
                        p.e(strSubstring4, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring7 = strSubstring4.substring(iH1);
                        p.f(strSubstring7, "substring(...)");
                        jC = b.E(jE2, r(Double.parseDouble(strSubstring7), durationUnitE));
                        if (length2 < length) {
                            throw new IllegalArgumentException("Fractional component must be last");
                        }
                    } else {
                        jC = b.E(jC, t(Long.parseLong(strSubstring4), durationUnitE));
                    }
                    durationUnit2 = durationUnitE;
                    str3 = str4;
                    z7 = true;
                }
            }
        }
        return z4 ? b.J(jC) : jC;
    }

    public static final long r(double d2, DurationUnit durationUnit) {
        p.g(durationUnit, "unit");
        double dA = e.a(d2, durationUnit, DurationUnit.NANOSECONDS);
        if (!(!Double.isNaN(dA))) {
            throw new IllegalArgumentException("Duration value cannot be NaN.".toString());
        }
        long jC = yh.b.c(dA);
        return -4611686018426999999L <= jC && jC < 4611686018427000000L ? l(jC) : k(yh.b.c(e.a(d2, durationUnit, DurationUnit.MILLISECONDS)));
    }

    public static final long s(int i, DurationUnit durationUnit) {
        p.g(durationUnit, "unit");
        return durationUnit.compareTo(DurationUnit.SECONDS) <= 0 ? l(e.c(i, durationUnit, DurationUnit.NANOSECONDS)) : t(i, durationUnit);
    }

    public static final long t(long j, DurationUnit durationUnit) {
        p.g(durationUnit, "unit");
        DurationUnit durationUnit2 = DurationUnit.NANOSECONDS;
        long jC = e.c(4611686018426999999L, durationUnit2, durationUnit);
        boolean z = false;
        if ((-jC) <= j && j <= jC) {
            z = true;
        }
        return z ? l(e.c(j, durationUnit, durationUnit2)) : j(ci.i.g(e.b(j, durationUnit, DurationUnit.MILLISECONDS), -4611686018427387903L, 4611686018427387903L));
    }

    public static final long o(long j) {
        return j / ((long) 1000000);
    }

    public static final long q(String str) {
        int i;
        boolean z;
        boolean z2;
        int length = str.length();
        if (length > 0 && b0.T("+-", str.charAt(0), false, 2, null)) {
            i = 1;
        } else {
            i = 0;
        }
        if (length - i > 16) {
            Iterable gVar = new ci.g(i, b0.c0(str));
            if ((gVar instanceof Collection) && ((Collection) gVar).isEmpty()) {
                z2 = true;
                break;
            }
            Iterator it = gVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z2 = true;
                    break;
                }
                char cCharAt = str.charAt(((g0) it).nextInt());
                if ('0' <= cCharAt && cCharAt < ':') {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    z2 = false;
                    break;
                }
            }
            if (z2) {
                if (str.charAt(0) == '-') {
                    return Long.MIN_VALUE;
                }
                return Long.MAX_VALUE;
            }
        }
        if (y.O(str, "+", false, 2, null)) {
            str = d0.g1(str, 1);
        }
        return Long.parseLong(str);
    }

    public static final long k(long j) {
        boolean z = false;
        if (-4611686018426L <= j && j < 4611686018427L) {
            z = true;
        }
        if (z) {
            return l(n(j));
        }
        return j(ci.i.g(j, -4611686018427387903L, 4611686018427387903L));
    }

    public static final long m(long j) {
        boolean z = false;
        if (-4611686018426999999L <= j && j < 4611686018427000000L) {
            z = true;
        }
        if (z) {
            return l(j);
        }
        return j(o(j));
    }
}
