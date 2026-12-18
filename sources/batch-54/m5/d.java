package m5;

import com.google.common.primitives.Ints;
import java.math.RoundingMode;
import k5.l;

/* JADX INFO: compiled from: IntMath.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class d {
    public static final byte[] a = {9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0, 0};
    public static final int[] b = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};
    public static final int[] c = {3, 31, 316, 3162, 31622, 316227, 3162277, 31622776, 316227766, Integer.MAX_VALUE};
    public static final int[] d = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600};
    public static int[] e = {Integer.MAX_VALUE, Integer.MAX_VALUE, 65536, 2345, 477, 193, 110, 75, 58, 49, 43, 39, 37, 35, 34, 34, 33};

    public static int a(int i, int i2) {
        long j4 = ((long) i) + ((long) i2);
        int i3 = (int) j4;
        f.b(j4 == ((long) i3), "checkedAdd", i, i2);
        return i3;
    }

    public static int b(int i, int i2) {
        long j4 = ((long) i) * ((long) i2);
        int i3 = (int) j4;
        f.b(j4 == ((long) i3), "checkedMultiply", i, i2);
        return i3;
    }

    public static boolean d(int i) {
        return (i > 0) & ((i & (i + (-1))) == 0);
    }

    public static int e(int i, int i2) {
        return (~(~(i - i2))) >>> 31;
    }

    public static int g(int i, int i2) {
        return Ints.m(((long) i) + ((long) i2));
    }

    public static int h(int i, int i2) {
        return Ints.m(((long) i) * ((long) i2));
    }

    /* JADX INFO: compiled from: IntMath.java */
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
                a[RoundingMode.DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RoundingMode.FLOOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[RoundingMode.UP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[RoundingMode.CEILING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[RoundingMode.HALF_DOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[RoundingMode.HALF_EVEN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static int f(int i, RoundingMode roundingMode) {
        f.e("x", i);
        switch (a.a[roundingMode.ordinal()]) {
            case 1:
                f.f(d(i));
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i);
                return (31 - iNumberOfLeadingZeros) + e((-1257966797) >>> iNumberOfLeadingZeros, i);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x0057 */
    /* JADX WARN: Code duplicated, block: B:38:0x005a */
    /* JADX WARN: Code duplicated, block: B:42:? */
    public static int c(int i, int i2, RoundingMode roundingMode) {
        boolean z;
        boolean z2;
        l.m(roundingMode);
        if (i2 != 0) {
            int i3 = i / i2;
            int i4 = i - (i2 * i3);
            if (i4 == 0) {
                return i3;
            }
            boolean z3 = true;
            int i5 = ((i ^ i2) >> 31) | 1;
            switch (a.a[roundingMode.ordinal()]) {
                case 1:
                    if (i4 != 0) {
                        z3 = false;
                    }
                    f.f(z3);
                    z3 = false;
                    if (z3) {
                        return i3 + i5;
                    }
                    return i3;
                case 2:
                    z3 = false;
                    if (z3) {
                        return i3 + i5;
                    }
                    return i3;
                case 3:
                    if (i5 >= 0) {
                        z3 = false;
                    }
                    if (z3) {
                        return i3 + i5;
                    }
                    return i3;
                case 4:
                    if (z3) {
                        return i3 + i5;
                    }
                    return i3;
                case 5:
                    if (i5 <= 0) {
                        z3 = false;
                    }
                    if (z3) {
                        return i3 + i5;
                    }
                    return i3;
                case 6:
                case 7:
                case 8:
                    int iAbs = Math.abs(i4);
                    int iAbs2 = iAbs - (Math.abs(i2) - iAbs);
                    if (iAbs2 == 0) {
                        if (roundingMode != RoundingMode.HALF_UP) {
                            if (roundingMode == RoundingMode.HALF_EVEN) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ((i3 & 1) != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!(z & z2)) {
                                z3 = false;
                            }
                        }
                    } else if (iAbs2 <= 0) {
                        z3 = false;
                    }
                    if (z3) {
                        return i3 + i5;
                    }
                    return i3;
                default:
                    throw new AssertionError();
            }
        }
        throw new ArithmeticException("/ by zero");
    }
}
