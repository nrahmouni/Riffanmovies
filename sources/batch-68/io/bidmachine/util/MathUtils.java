package io.bidmachine.util;

/* JADX INFO: compiled from: MathUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class MathUtils {
    public static final MathUtils INSTANCE = new MathUtils();
    public static final float SIN_PI_4 = 0.70710677f;
    public static final float SIN_PI_6 = 0.5f;

    private MathUtils() {
    }

    public static final Integer max(Integer num, Integer num2) {
        if (num == null) {
            return num2;
        }
        num.intValue();
        if (num2 == null) {
            return num;
        }
        num2.intValue();
        return Integer.valueOf(Math.max(num.intValue(), num2.intValue()));
    }

    public static final Integer min(Integer num, Integer num2) {
        if (num == null) {
            return num2;
        }
        num.intValue();
        if (num2 == null) {
            return num;
        }
        num2.intValue();
        return Integer.valueOf(Math.min(num.intValue(), num2.intValue()));
    }

    public static final Long max(Long l, Long l2) {
        if (l == null) {
            return l2;
        }
        l.longValue();
        if (l2 == null) {
            return l;
        }
        l2.longValue();
        return Long.valueOf(Math.max(l.longValue(), l2.longValue()));
    }

    public static final Long min(Long l, Long l2) {
        if (l == null) {
            return l2;
        }
        l.longValue();
        if (l2 == null) {
            return l;
        }
        l2.longValue();
        return Long.valueOf(Math.min(l.longValue(), l2.longValue()));
    }

    public static final Float max(Float f, Float f2) {
        if (f == null) {
            return f2;
        }
        f.floatValue();
        if (f2 == null) {
            return f;
        }
        f2.floatValue();
        return Float.valueOf(Math.max(f.floatValue(), f2.floatValue()));
    }

    public static final Float min(Float f, Float f2) {
        if (f == null) {
            return f2;
        }
        f.floatValue();
        if (f2 == null) {
            return f;
        }
        f2.floatValue();
        return Float.valueOf(Math.min(f.floatValue(), f2.floatValue()));
    }

    public static final Double max(Double d, Double d2) {
        if (d == null) {
            return d2;
        }
        d.doubleValue();
        if (d2 == null) {
            return d;
        }
        d2.doubleValue();
        return Double.valueOf(Math.max(d.doubleValue(), d2.doubleValue()));
    }

    public static final Double min(Double d, Double d2) {
        if (d == null) {
            return d2;
        }
        d.doubleValue();
        if (d2 == null) {
            return d;
        }
        d2.doubleValue();
        return Double.valueOf(Math.min(d.doubleValue(), d2.doubleValue()));
    }
}
