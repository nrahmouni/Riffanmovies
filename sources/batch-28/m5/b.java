package m5;

import java.math.RoundingMode;

/* JADX INFO: compiled from: DoubleMath.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class b {
    public static final double a = Math.log(2.0d);
    public static final double[] b = {1.0d, 2.0922789888E13d, 2.631308369336935E35d, 1.2413915592536073E61d, 1.2688693218588417E89d, 7.156945704626381E118d, 9.916779348709496E149d, 1.974506857221074E182d, 3.856204823625804E215d, 5.5502938327393044E249d, 4.7147236359920616E284d};

    /* JADX INFO: compiled from: DoubleMath.java */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            a = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RoundingMode.FLOOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RoundingMode.CEILING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[RoundingMode.DOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[RoundingMode.UP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[RoundingMode.HALF_EVEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[RoundingMode.HALF_DOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static boolean a(double d) {
        if (c.b(d) && (d == 0.0d || 52 - Long.numberOfTrailingZeros(c.a(d)) <= Math.getExponent(d))) {
            return true;
        }
        return false;
    }

    public static double b(double d, RoundingMode roundingMode) {
        int i;
        if (c.b(d)) {
            switch (a.a[roundingMode.ordinal()]) {
                case 1:
                    f.f(a(d));
                    return d;
                case 2:
                    if (d < 0.0d && !a(d)) {
                        return ((long) d) - 1;
                    }
                    return d;
                case 3:
                    if (d > 0.0d && !a(d)) {
                        return ((long) d) + 1;
                    }
                    return d;
                case 4:
                    return d;
                case 5:
                    if (a(d)) {
                        return d;
                    }
                    long j = (long) d;
                    if (d > 0.0d) {
                        i = 1;
                    } else {
                        i = -1;
                    }
                    return j + ((long) i);
                case 6:
                    return Math.rint(d);
                case 7:
                    double dRint = Math.rint(d);
                    if (Math.abs(d - dRint) == 0.5d) {
                        return d + Math.copySign(0.5d, d);
                    }
                    return dRint;
                case 8:
                    double dRint2 = Math.rint(d);
                    if (Math.abs(d - dRint2) == 0.5d) {
                        return d;
                    }
                    return dRint2;
                default:
                    throw new AssertionError();
            }
        }
        throw new ArithmeticException("input is infinite or NaN");
    }

    public static long c(double d, RoundingMode roundingMode) {
        boolean z;
        double dB = b(d, roundingMode);
        boolean z2 = true;
        if ((-9.223372036854776E18d) - dB < 1.0d) {
            z = true;
        } else {
            z = false;
        }
        if (dB >= 9.223372036854776E18d) {
            z2 = false;
        }
        f.a(z & z2, d, roundingMode);
        return (long) dB;
    }
}
