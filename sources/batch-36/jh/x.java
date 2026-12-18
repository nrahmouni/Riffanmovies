package jh;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MutableCollections.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class x extends w {
    public static final <T> boolean A(Iterable<? extends T> iterable, vh.l<? super T, Boolean> lVar) {
        wh.p.g(iterable, "<this>");
        wh.p.g(lVar, "predicate");
        return z(iterable, lVar, true);
    }

    public static final <T> T B(List<T> list) {
        wh.p.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(0);
    }

    public static final <T> T C(List<T> list) {
        wh.p.g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(0);
    }

    public static final <T> T D(List<T> list) {
        wh.p.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(s.j(list));
    }

    public static final <T> T E(List<T> list) {
        wh.p.g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(s.j(list));
    }

    public static final <T> boolean F(Iterable<? extends T> iterable, vh.l<? super T, Boolean> lVar) {
        wh.p.g(iterable, "<this>");
        wh.p.g(lVar, "predicate");
        return z(iterable, lVar, false);
    }

    public static final <T> boolean G(Collection<? super T> collection, Iterable<? extends T> iterable) {
        wh.p.g(collection, "<this>");
        wh.p.g(iterable, "elements");
        return collection.retainAll(y(iterable));
    }

    public static final <T> boolean w(Collection<? super T> collection, Iterable<? extends T> iterable) {
        wh.p.g(collection, "<this>");
        wh.p.g(iterable, "elements");
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        boolean z = false;
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z = true;
            }
        }
        return z;
    }

    public static final <T> boolean x(Collection<? super T> collection, T[] tArr) {
        wh.p.g(collection, "<this>");
        wh.p.g(tArr, "elements");
        return collection.addAll(l.d(tArr));
    }

    public static final <T> Collection<T> y(Iterable<? extends T> iterable) {
        wh.p.g(iterable, "<this>");
        return iterable instanceof Collection ? (Collection) iterable : b0.B0(iterable);
    }

    public static final <T> boolean z(Iterable<? extends T> iterable, vh.l<? super T, Boolean> lVar, boolean z) {
        Iterator<? extends T> it = iterable.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (((Boolean) lVar.invoke(it.next())).booleanValue() == z) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }
}
