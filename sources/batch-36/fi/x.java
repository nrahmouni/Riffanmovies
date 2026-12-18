package fi;

/* JADX INFO: compiled from: StringNumberConversions.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class x extends w {
    public static final Void p(String str) {
        wh.p.g(str, "input");
        throw new NumberFormatException("Invalid number format: '" + str + '\'');
    }

    public static final Integer q(String str) {
        wh.p.g(str, "<this>");
        return r(str, 10);
    }

    public static final Integer r(String str, int i) {
        boolean z;
        int i2;
        wh.p.g(str, "<this>");
        a.a(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char cCharAt = str.charAt(0);
        int i5 = -2147483647;
        int i6 = 1;
        if (wh.p.i(cCharAt, 48) >= 0) {
            z = false;
            i6 = 0;
        } else {
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i5 = Integer.MIN_VALUE;
                z = true;
            }
        }
        int i7 = -59652323;
        while (i6 < length) {
            int iB = a.b(str.charAt(i6), i);
            if (iB < 0) {
                return null;
            }
            if ((i3 < i7 && (i7 != -59652323 || i3 < (i7 = i5 / i))) || (i2 = i3 * i) < i5 + iB) {
                return null;
            }
            i3 = i2 - iB;
            i6++;
        }
        return z ? Integer.valueOf(i3) : Integer.valueOf(-i3);
    }

    public static final Long s(String str) {
        wh.p.g(str, "<this>");
        return t(str, 10);
    }

    public static final Long t(String str, int i) {
        wh.p.g(str, "<this>");
        a.a(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        long j2 = -9223372036854775807L;
        boolean z = true;
        if (wh.p.i(cCharAt, 48) >= 0) {
            z = false;
        } else {
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z = false;
                i2 = 1;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j2 = Long.MIN_VALUE;
                i2 = 1;
            }
        }
        long j4 = -256204778801521550L;
        long j5 = 0;
        long j6 = -256204778801521550L;
        while (i2 < length) {
            int iB = a.b(str.charAt(i2), i);
            if (iB < 0) {
                return null;
            }
            if (j5 < j6) {
                if (j6 == j4) {
                    j6 = j2 / ((long) i);
                    if (j5 < j6) {
                    }
                }
                return null;
            }
            long j9 = j5 * ((long) i);
            long j10 = iB;
            if (j9 < j2 + j10) {
                return null;
            }
            j5 = j9 - j10;
            i2++;
            j4 = -256204778801521550L;
        }
        return z ? Long.valueOf(j5) : Long.valueOf(-j5);
    }
}
