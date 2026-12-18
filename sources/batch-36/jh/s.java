package jh;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: Collections.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class s extends r {
    public static final <T> ArrayList<T> d(T... tArr) {
        wh.p.g(tArr, "elements");
        return tArr.length == 0 ? new ArrayList<>() : new ArrayList<>(new h(tArr, true));
    }

    public static final <T> Collection<T> e(T[] tArr) {
        wh.p.g(tArr, "<this>");
        return new h(tArr, false);
    }

    public static final <T extends Comparable<? super T>> int f(List<? extends T> list, T t, int i, int i2) {
        wh.p.g(list, "<this>");
        o(list.size(), i, i2);
        int i3 = i2 - 1;
        while (i <= i3) {
            int i5 = (i + i3) >>> 1;
            int iA = lh.a.a(list.get(i5), t);
            if (iA < 0) {
                i = i5 + 1;
            } else {
                if (iA <= 0) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return -(i + 1);
    }

    public static /* synthetic */ int g(List list, Comparable comparable, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = list.size();
        }
        return f(list, comparable, i, i2);
    }

    public static final <T> List<T> h() {
        return EmptyList.INSTANCE;
    }

    public static final ci.g i(Collection<?> collection) {
        wh.p.g(collection, "<this>");
        return new ci.g(0, collection.size() - 1);
    }

    public static final <T> int j(List<? extends T> list) {
        wh.p.g(list, "<this>");
        return list.size() - 1;
    }

    public static final <T> List<T> k(T... tArr) {
        wh.p.g(tArr, "elements");
        return tArr.length > 0 ? l.d(tArr) : h();
    }

    public static final <T> List<T> l(T... tArr) {
        wh.p.g(tArr, "elements");
        return n.y(tArr);
    }

    public static final <T> List<T> m(T... tArr) {
        wh.p.g(tArr, "elements");
        return tArr.length == 0 ? new ArrayList() : new ArrayList(new h(tArr, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> List<T> n(List<? extends T> list) {
        wh.p.g(list, "<this>");
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : r.b(list.get(0));
        }
        return h();
    }

    public static final void o(int i, int i2, int i3) {
        if (i2 > i3) {
            throw new IllegalArgumentException("fromIndex (" + i2 + ") is greater than toIndex (" + i3 + ").");
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i2 + ") is less than zero.");
        }
        if (i3 <= i) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i3 + ") is greater than size (" + i + ").");
    }

    public static final void p() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static final void q() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
