package mi;

/* JADX INFO: compiled from: SystemProps.common.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class g0 {
    public static final int a(String str, int i, int i2, int i3) {
        return (int) e0.c(str, i, i2, i3);
    }

    public static /* synthetic */ int e(String str, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 1;
        }
        if ((i4 & 8) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        return e0.b(str, i, i2, i3);
    }

    public static /* synthetic */ long f(String str, long j2, long j4, long j5, int i, Object obj) {
        if ((i & 4) != 0) {
            j4 = 1;
        }
        long j6 = j4;
        if ((i & 8) != 0) {
            j5 = Long.MAX_VALUE;
        }
        return e0.c(str, j2, j6, j5);
    }

    public static final long b(String str, long j2, long j4, long j5) {
        String strD = e0.d(str);
        if (strD == null) {
            return j2;
        }
        Long lS = fi.x.s(strD);
        if (lS != null) {
            long jLongValue = lS.longValue();
            boolean z = false;
            if (j4 <= jLongValue && jLongValue <= j5) {
                z = true;
            }
            if (z) {
                return jLongValue;
            }
            throw new IllegalStateException(("System property '" + str + "' should be in range " + j4 + ".." + j5 + ", but is '" + jLongValue + '\'').toString());
        }
        throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + strD + '\'').toString());
    }

    public static final String c(String str, String str2) {
        String strD = e0.d(str);
        if (strD != null) {
            return strD;
        }
        return str2;
    }

    public static final boolean d(String str, boolean z) {
        String strD = e0.d(str);
        if (strD != null) {
            return Boolean.parseBoolean(strD);
        }
        return z;
    }
}
