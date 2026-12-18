package ng;

import lg.d;

/* JADX INFO: compiled from: ObjectHelper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class a {
    public static final d<Object, Object> a = new C0012a();

    public static int a(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i > i2 ? 1 : 0;
    }

    public static int b(long j2, long j5) {
        if (j2 < j5) {
            return -1;
        }
        return j2 > j5 ? 1 : 0;
    }

    /* JADX INFO: renamed from: ng.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ObjectHelper.java */
    public static final class C0012a implements d<Object, Object> {
        public boolean test(Object obj, Object obj2) {
            return a.c(obj, obj2);
        }
    }

    public static boolean c(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static <T> d<T, T> d() {
        return (d<T, T>) a;
    }

    public static <T> T e(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    public static int f(int i, String str) {
        if (i > 0) {
            return i;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + i);
    }

    public static long g(long j2, String str) {
        if (j2 > 0) {
            return j2;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + j2);
    }
}
