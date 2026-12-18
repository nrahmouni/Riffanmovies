package k5;

/* JADX INFO: compiled from: Preconditions.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class l {
    public static String a(int i, int i2, String str) {
        if (i < 0) {
            return o.b("%s (%s) must not be negative", new Object[]{str, Integer.valueOf(i)});
        }
        if (i2 >= 0) {
            return o.b("%s (%s) must be less than size (%s)", new Object[]{str, Integer.valueOf(i), Integer.valueOf(i2)});
        }
        throw new IllegalArgumentException("negative size: " + i2);
    }

    public static String b(int i, int i2, String str) {
        if (i < 0) {
            return o.b("%s (%s) must not be negative", new Object[]{str, Integer.valueOf(i)});
        }
        if (i2 >= 0) {
            return o.b("%s (%s) must not be greater than size (%s)", new Object[]{str, Integer.valueOf(i), Integer.valueOf(i2)});
        }
        throw new IllegalArgumentException("negative size: " + i2);
    }

    public static String c(int i, int i2, int i3) {
        if (i < 0 || i > i3) {
            return b(i, i3, "start index");
        }
        return (i2 < 0 || i2 > i3) ? b(i2, i3, "end index") : o.b("end index (%s) must not be less than start index (%s)", new Object[]{Integer.valueOf(i2), Integer.valueOf(i)});
    }

    public static void d(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static void e(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static void f(boolean z, String str, int i) {
        if (!z) {
            throw new IllegalArgumentException(o.b(str, new Object[]{Integer.valueOf(i)}));
        }
    }

    public static void g(boolean z, String str, int i, int i2) {
        if (!z) {
            throw new IllegalArgumentException(o.b(str, new Object[]{Integer.valueOf(i), Integer.valueOf(i2)}));
        }
    }

    public static void h(boolean z, String str, long j) {
        if (!z) {
            throw new IllegalArgumentException(o.b(str, new Object[]{Long.valueOf(j)}));
        }
    }

    public static void i(boolean z, String str, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(o.b(str, new Object[]{obj}));
        }
    }

    public static void j(boolean z, String str, Object obj, Object obj2) {
        if (!z) {
            throw new IllegalArgumentException(o.b(str, new Object[]{obj, obj2}));
        }
    }

    public static int k(int i, int i2) {
        return l(i, i2, "index");
    }

    public static int l(int i, int i2, String str) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(a(i, i2, str));
        }
        return i;
    }

    public static <T> T n(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    public static int o(int i, int i2) {
        return p(i, i2, "index");
    }

    public static int p(int i, int i2, String str) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(b(i, i2, str));
        }
        return i;
    }

    public static void q(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException(c(i, i2, i3));
        }
    }

    public static void r(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    public static void s(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static void t(boolean z, String str, int i) {
        if (!z) {
            throw new IllegalStateException(o.b(str, new Object[]{Integer.valueOf(i)}));
        }
    }

    public static void u(boolean z, String str, Object obj) {
        if (!z) {
            throw new IllegalStateException(o.b(str, new Object[]{obj}));
        }
    }

    public static <T> T m(T t) {
        t.getClass();
        return t;
    }
}
