package com.google.common.collect;

import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Iterables.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class y1 {
    public static <T> boolean l(List<T> list, k5.m<? super T> mVar) {
        int i = 0;
        int i2 = 0;
        while (i < list.size()) {
            T t = list.get(i);
            if (!mVar.apply(t)) {
                if (i > i2) {
                    try {
                        list.set(i2, t);
                    } catch (IllegalArgumentException unused) {
                        m(list, mVar, i2, i);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        m(list, mVar, i2, i);
                        return true;
                    }
                }
                i2++;
            }
            i++;
        }
        list.subList(i2, list.size()).clear();
        return i != i2;
    }

    public static <T> boolean a(Collection<T> collection, Iterable<? extends T> iterable) {
        return iterable instanceof Collection ? collection.addAll((Collection) iterable) : Iterators.a(collection, ((Iterable) k5.l.m(iterable)).iterator());
    }

    public static <E> Collection<E> c(Iterable<E> iterable) {
        return iterable instanceof Collection ? (Collection) iterable : Lists.k(iterable.iterator());
    }

    public static <T> T f(Iterable<T> iterable) {
        if (!(iterable instanceof List)) {
            return (T) Iterators.l(iterable.iterator());
        }
        List list = (List) iterable;
        if (list.isEmpty()) {
            throw new NoSuchElementException();
        }
        return (T) h(list);
    }

    public static <T> T g(Iterable<? extends T> iterable, T t) {
        if (iterable instanceof Collection) {
            if (((Collection) iterable).isEmpty()) {
                return t;
            }
            if (iterable instanceof List) {
                return (T) h(Lists.b(iterable));
            }
        }
        return (T) Iterators.m(iterable.iterator(), t);
    }

    public static boolean j(Iterable<?> iterable) {
        return iterable instanceof Collection ? ((Collection) iterable).isEmpty() : !iterable.iterator().hasNext();
    }

    public static <T> boolean k(Iterable<T> iterable, k5.m<? super T> mVar) {
        return ((iterable instanceof RandomAccess) && (iterable instanceof List)) ? l((List) iterable, (k5.m) k5.l.m(mVar)) : Iterators.t(iterable.iterator(), mVar);
    }

    public static <T> boolean b(Iterable<T> iterable, k5.m<? super T> mVar) {
        return Iterators.b(iterable.iterator(), mVar);
    }

    public static <T> Iterable<T> d(Iterable<? extends T> iterable, Iterable<? extends T> iterable2) {
        return n1.c(iterable, iterable2);
    }

    public static <T> T e(Iterable<? extends T> iterable, T t) {
        return (T) Iterators.n(iterable.iterator(), t);
    }

    public static <T> T h(List<T> list) {
        return list.get(list.size() - 1);
    }

    public static <T> T i(Iterable<T> iterable) {
        return (T) Iterators.o(iterable.iterator());
    }

    public static <T> void m(List<T> list, k5.m<? super T> mVar, int i, int i2) {
        for (int size = list.size() - 1; size > i2; size--) {
            if (mVar.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            list.remove(i3);
        }
    }

    public static Object[] n(Iterable<?> iterable) {
        return c(iterable).toArray();
    }

    public static <T> T[] o(Iterable<? extends T> iterable, T[] tArr) {
        return (T[]) c(iterable).toArray(tArr);
    }

    public static String p(Iterable<?> iterable) {
        return Iterators.x(iterable.iterator());
    }
}
