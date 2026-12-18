package vi;

import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: Primitives.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class r1 {
    public static final Map<di.c<? extends Object>, ri.b<? extends Object>> a = kotlin.collections.a.k(new Pair[]{ih.i.a(wh.s.b(String.class), si.a.H(wh.v.a)), ih.i.a(wh.s.b(Character.TYPE), si.a.B(wh.e.a)), ih.i.a(wh.s.b(char[].class), si.a.d()), ih.i.a(wh.s.b(Double.TYPE), si.a.C(wh.j.a)), ih.i.a(wh.s.b(double[].class), si.a.e()), ih.i.a(wh.s.b(Float.TYPE), si.a.D(wh.k.a)), ih.i.a(wh.s.b(float[].class), si.a.f()), ih.i.a(wh.s.b(Long.TYPE), si.a.F(wh.q.a)), ih.i.a(wh.s.b(long[].class), si.a.i()), ih.i.a(wh.s.b(ih.n.class), si.a.w(ih.n.b)), ih.i.a(wh.s.b(ih.o.class), si.a.q()), ih.i.a(wh.s.b(Integer.TYPE), si.a.E(wh.o.a)), ih.i.a(wh.s.b(int[].class), si.a.g()), ih.i.a(wh.s.b(ih.l.class), si.a.v(ih.l.b)), ih.i.a(wh.s.b(ih.m.class), si.a.p()), ih.i.a(wh.s.b(Short.TYPE), si.a.G(wh.u.a)), ih.i.a(wh.s.b(short[].class), si.a.m()), ih.i.a(wh.s.b(ih.q.class), si.a.x(ih.q.b)), ih.i.a(wh.s.b(ih.r.class), si.a.r()), ih.i.a(wh.s.b(Byte.TYPE), si.a.A(wh.d.a)), ih.i.a(wh.s.b(byte[].class), si.a.c()), ih.i.a(wh.s.b(ih.j.class), si.a.u(ih.j.b)), ih.i.a(wh.s.b(ih.k.class), si.a.o()), ih.i.a(wh.s.b(Boolean.TYPE), si.a.z(wh.c.a)), ih.i.a(wh.s.b(boolean[].class), si.a.b()), ih.i.a(wh.s.b(ih.s.class), si.a.y(ih.s.a)), ih.i.a(wh.s.b(gi.b.class), si.a.t(gi.b.b))});

    public static final ti.f a(String str, ti.e eVar) {
        wh.p.g(str, "serialName");
        wh.p.g(eVar, "kind");
        d(str);
        return new q1(str, eVar);
    }

    public static final <T> ri.b<T> b(di.c<T> cVar) {
        wh.p.g(cVar, "<this>");
        return (ri.b) a.get(cVar);
    }

    public static final void d(String str) {
        Iterator<di.c<? extends Object>> it = a.keySet().iterator();
        while (it.hasNext()) {
            String strF = it.next().f();
            wh.p.d(strF);
            String strC = c(strF);
            if (fi.y.B(str, "kotlin." + strC, true) || fi.y.B(str, strC, true)) {
                throw new IllegalArgumentException(fi.r.j("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name " + str + " there already exist " + c(strC) + "Serializer.\n                Please refer to SerialDescriptor documentation for additional information.\n            "));
            }
        }
    }

    public static final String c(String str) {
        boolean z;
        String strValueOf;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = new StringBuilder();
            char cCharAt = str.charAt(0);
            if (Character.isLowerCase(cCharAt)) {
                strValueOf = fi.b.g(cCharAt);
            } else {
                strValueOf = String.valueOf(cCharAt);
            }
            sb.append((Object) strValueOf);
            String strSubstring = str.substring(1);
            wh.p.f(strSubstring, "this as java.lang.String).substring(startIndex)");
            sb.append(strSubstring);
            return sb.toString();
        }
        return str;
    }
}
