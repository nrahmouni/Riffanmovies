package wh;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: TypeIntrinsics.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class w {
    public static Collection a(Object obj) {
        if ((obj instanceof xh.a) && !(obj instanceof xh.b)) {
            m(obj, "kotlin.collections.MutableCollection");
        }
        return e(obj);
    }

    public static List b(Object obj) {
        if ((obj instanceof xh.a) && !(obj instanceof xh.c)) {
            m(obj, "kotlin.collections.MutableList");
        }
        return f(obj);
    }

    public static Map c(Object obj) {
        if ((obj instanceof xh.a) && !(obj instanceof xh.d)) {
            m(obj, "kotlin.collections.MutableMap");
        }
        return g(obj);
    }

    public static Object d(Object obj, int i) {
        if (obj != null && !i(obj, i)) {
            m(obj, "kotlin.jvm.functions.Function" + i);
        }
        return obj;
    }

    public static Collection e(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e) {
            throw l(e);
        }
    }

    public static List f(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e) {
            throw l(e);
        }
    }

    public static Map g(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e) {
            throw l(e);
        }
    }

    public static int h(Object obj) {
        if (obj instanceof m) {
            return ((m) obj).getArity();
        }
        if (obj instanceof vh.a) {
            return 0;
        }
        if (obj instanceof vh.l) {
            return 1;
        }
        if (obj instanceof vh.p) {
            return 2;
        }
        if (obj instanceof vh.q) {
            return 3;
        }
        if (obj instanceof vh.r) {
            return 4;
        }
        if (obj instanceof vh.s) {
            return 5;
        }
        if (obj instanceof vh.t) {
            return 6;
        }
        if (obj instanceof vh.u) {
            return 7;
        }
        if (obj instanceof vh.v) {
            return 8;
        }
        if (obj instanceof vh.w) {
            return 9;
        }
        if (obj instanceof vh.b) {
            return 10;
        }
        if (obj instanceof vh.c) {
            return 11;
        }
        if (obj instanceof vh.d) {
            return 12;
        }
        if (obj instanceof vh.e) {
            return 13;
        }
        if (obj instanceof vh.f) {
            return 14;
        }
        if (obj instanceof vh.g) {
            return 15;
        }
        if (obj instanceof vh.h) {
            return 16;
        }
        if (obj instanceof vh.i) {
            return 17;
        }
        if (obj instanceof vh.j) {
            return 18;
        }
        if (obj instanceof vh.k) {
            return 19;
        }
        if (obj instanceof vh.m) {
            return 20;
        }
        if (obj instanceof vh.n) {
            return 21;
        }
        return obj instanceof vh.o ? 22 : -1;
    }

    public static boolean i(Object obj, int i) {
        return (obj instanceof ih.e) && h(obj) == i;
    }

    public static boolean j(Object obj) {
        return (obj instanceof List) && (!(obj instanceof xh.a) || (obj instanceof xh.c));
    }

    public static <T extends Throwable> T k(T t) {
        return (T) p.o(t, w.class.getName());
    }

    public static void m(Object obj, String str) {
        n((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    public static void n(String str) {
        throw l(new ClassCastException(str));
    }

    public static ClassCastException l(ClassCastException classCastException) {
        throw ((ClassCastException) k(classCastException));
    }
}
