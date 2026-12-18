package com.fyber.inneractive.sdk.protobuf;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class J {
    public static void a(C c, Map.Entry entry) {
        X x = (X) entry.getKey();
        if (x.d) {
            switch (I.a[x.c.ordinal()]) {
                case 1:
                    V0.b(x.b, (List) entry.getValue(), c, x.e);
                    break;
                case 2:
                    V0.f(x.b, (List) entry.getValue(), c, x.e);
                    break;
                case 3:
                    V0.h(x.b, (List) entry.getValue(), c, x.e);
                    break;
                case 4:
                    V0.n(x.b, (List) entry.getValue(), c, x.e);
                    break;
                case 5:
                    V0.g(x.b, (List) entry.getValue(), c, x.e);
                    break;
                case 6:
                    V0.e(x.b, (List) entry.getValue(), c, x.e);
                    break;
                case 7:
                    V0.d(x.b, (List) entry.getValue(), c, x.e);
                    break;
                case 8:
                    V0.a(x.b, (List) entry.getValue(), c, x.e);
                    break;
                case 9:
                    V0.m(x.b, (List) entry.getValue(), c, x.e);
                    break;
                case 10:
                    V0.i(x.b, (List) entry.getValue(), c, x.e);
                    break;
                case 11:
                    V0.j(x.b, (List) entry.getValue(), c, x.e);
                    break;
                case 12:
                    V0.k(x.b, (List) entry.getValue(), c, x.e);
                    break;
                case 13:
                    V0.l(x.b, (List) entry.getValue(), c, x.e);
                    break;
                case 14:
                    V0.g(x.b, (List) entry.getValue(), c, x.e);
                    break;
                case 15:
                    V0.a(x.b, (List) entry.getValue(), c);
                    break;
                case 16:
                    V0.b(x.b, (List) entry.getValue(), c);
                    break;
                case 17:
                    List list = (List) entry.getValue();
                    if (list != null && !list.isEmpty()) {
                        V0.a(x.b, (List) entry.getValue(), c, Q0.c.a(list.get(0).getClass()));
                        break;
                    }
                    break;
                case 18:
                    List list2 = (List) entry.getValue();
                    if (list2 != null && !list2.isEmpty()) {
                        V0.b(x.b, (List) entry.getValue(), c, Q0.c.a(list2.get(0).getClass()));
                        break;
                    }
                    break;
            }
        }
        switch (I.a[x.c.ordinal()]) {
            case 1:
                c.a(x.b, ((Double) entry.getValue()).doubleValue());
                break;
            case 2:
                c.a(x.b, ((Float) entry.getValue()).floatValue());
                break;
            case 3:
                c.a.b(x.b, ((Long) entry.getValue()).longValue());
                break;
            case 4:
                c.a.b(x.b, ((Long) entry.getValue()).longValue());
                break;
            case 5:
                c.a.b(x.b, ((Integer) entry.getValue()).intValue());
                break;
            case 6:
                c.a.a(x.b, ((Long) entry.getValue()).longValue());
                break;
            case 7:
                c.a.a(x.b, ((Integer) entry.getValue()).intValue());
                break;
            case 8:
                c.a.a(x.b, ((Boolean) entry.getValue()).booleanValue());
                break;
            case 9:
                c.a.d(x.b, ((Integer) entry.getValue()).intValue());
                break;
            case 10:
                c.a.a(x.b, ((Integer) entry.getValue()).intValue());
                break;
            case 11:
                c.a.a(x.b, ((Long) entry.getValue()).longValue());
                break;
            case 12:
                c.a(x.b, ((Integer) entry.getValue()).intValue());
                break;
            case 13:
                c.a(x.b, ((Long) entry.getValue()).longValue());
                break;
            case 14:
                c.a.b(x.b, ((Integer) entry.getValue()).intValue());
                break;
            case 15:
                c.a.a(x.b, (s) entry.getValue());
                break;
            case 16:
                int i = x.b;
                c.a.a((String) entry.getValue(), i);
                break;
            case 17:
                c.a(x.b, entry.getValue(), Q0.c.a(entry.getValue().getClass()));
                break;
            case 18:
                int i2 = x.b;
                Object value = entry.getValue();
                c.a.a(i2, (E0) value, Q0.c.a(entry.getValue().getClass()));
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0194 */
    /* JADX WARN: Code duplicated, block: B:58:0x0198 */
    /* JADX WARN: Code duplicated, block: B:63:0x01ab */
    /* JADX WARN: Code duplicated, block: B:65:0x01b5 */
    public static Object a(T0 t0, Y y, H h, N n, Object obj, p1 p1Var) {
        Object objValueOf;
        X x;
        int i;
        Object obj2;
        ArrayList arrayList;
        X x2 = y.d;
        int i2 = x2.b;
        if (x2.d && x2.e) {
            switch (I.a[x2.c.ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    t0.j(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    t0.d(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    t0.k(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    t0.a(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    t0.o(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    t0.n(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    t0.e(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    t0.l(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    t0.i(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    t0.f(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    t0.m(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    t0.c(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    t0.g(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    t0.p(arrayList);
                    obj = V0.a(i2, arrayList, y.d.a, obj, p1Var);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + y.d.c);
            }
            n.c(y.d, arrayList);
        } else {
            Object objA = null;
            K1 k1 = x2.c;
            if (k1 == K1.ENUM) {
                int iD = t0.d();
                if (y.d.a.a(iD) == null) {
                    return V0.a(i2, iD, obj, p1Var);
                }
                objValueOf = Integer.valueOf(iD);
            } else {
                switch (I.a[k1.ordinal()]) {
                    case 1:
                        objValueOf = Double.valueOf(t0.h());
                        break;
                    case 2:
                        objValueOf = Float.valueOf(t0.k());
                        break;
                    case 3:
                        objValueOf = Long.valueOf(t0.o());
                        break;
                    case 4:
                        objValueOf = Long.valueOf(t0.f());
                        break;
                    case 5:
                        objValueOf = Integer.valueOf(t0.d());
                        break;
                    case 6:
                        objValueOf = Long.valueOf(t0.g());
                        break;
                    case 7:
                        objValueOf = Integer.valueOf(t0.q());
                        break;
                    case 8:
                        objValueOf = Boolean.valueOf(t0.r());
                        break;
                    case 9:
                        objValueOf = Integer.valueOf(t0.c());
                        break;
                    case 10:
                        objValueOf = Integer.valueOf(t0.m());
                        break;
                    case 11:
                        objValueOf = Long.valueOf(t0.t());
                        break;
                    case 12:
                        objValueOf = Integer.valueOf(t0.j());
                        break;
                    case 13:
                        objValueOf = Long.valueOf(t0.l());
                        break;
                    case 14:
                        throw new IllegalStateException("Shouldn't reach here.");
                    case 15:
                        objValueOf = t0.a();
                        break;
                    case 16:
                        objValueOf = t0.n();
                        break;
                    case 17:
                        objValueOf = t0.a(y.c.getClass(), h);
                        break;
                    case 18:
                        objValueOf = t0.b(y.c.getClass(), h);
                        break;
                    default:
                        x = y.d;
                        if (x.d) {
                            n.a(x, objA);
                        } else {
                            i = I.a[x.c.ordinal()];
                            if (i != 17 || i == 18) {
                                obj2 = n.a.get(y.d);
                                if (obj2 != null) {
                                    objA = m0.a(obj2, objA);
                                }
                            }
                            n.c(y.d, objA);
                        }
                        break;
                }
            }
            objA = objValueOf;
            x = y.d;
            if (x.d) {
                n.a(x, objA);
            } else {
                i = I.a[x.c.ordinal()];
                if (i != 17) {
                    obj2 = n.a.get(y.d);
                    if (obj2 != null) {
                        objA = m0.a(obj2, objA);
                    }
                } else {
                    obj2 = n.a.get(y.d);
                    if (obj2 != null) {
                        objA = m0.a(obj2, objA);
                    }
                }
                n.c(y.d, objA);
            }
        }
        return obj;
    }
}
