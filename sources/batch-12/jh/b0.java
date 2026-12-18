package jh;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.SlidingWindowKt;
import kotlin.random.Random;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: _Collections.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class b0 extends z {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Sequences.kt */
    public static final class a<T> implements ei.g<T> {
        public final /* synthetic */ Iterable a;

        public a(Iterable iterable) {
            this.a = iterable;
        }

        public Iterator<T> iterator() {
            return this.a.iterator();
        }
    }

    public static final int[] A0(Collection<Integer> collection) {
        wh.p.g(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = it.next().intValue();
            i++;
        }
        return iArr;
    }

    public static final <T> List<T> B0(Iterable<? extends T> iterable) {
        wh.p.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return s.n(C0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return s.h();
        }
        if (size != 1) {
            return D0(collection);
        }
        return r.b(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static final <T> List<T> C0(Iterable<? extends T> iterable) {
        wh.p.g(iterable, "<this>");
        return iterable instanceof Collection ? D0((Collection) iterable) : (List) y0(iterable, new ArrayList());
    }

    public static final <T> List<T> D0(Collection<? extends T> collection) {
        wh.p.g(collection, "<this>");
        return new ArrayList(collection);
    }

    public static final <T> Set<T> E0(Iterable<? extends T> iterable) {
        wh.p.g(iterable, "<this>");
        return iterable instanceof Collection ? new LinkedHashSet((Collection) iterable) : (Set) y0(iterable, new LinkedHashSet());
    }

    public static final <T> Set<T> F0(Iterable<? extends T> iterable) {
        wh.p.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return p0.e((Set) y0(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return p0.b();
        }
        if (size != 1) {
            return (Set) y0(iterable, new LinkedHashSet(k0.e(collection.size())));
        }
        return o0.a(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static final <T> List<List<T>> G0(Iterable<? extends T> iterable, int i, int i2, boolean z) {
        int iD;
        wh.p.g(iterable, "<this>");
        SlidingWindowKt.a(i, i2);
        if (!(iterable instanceof RandomAccess) || !(iterable instanceof List)) {
            ArrayList arrayList = new ArrayList();
            Iterator itB = SlidingWindowKt.b(iterable.iterator(), i, i2, z, false);
            while (itB.hasNext()) {
                arrayList.add((List) itB.next());
            }
            return arrayList;
        }
        List list = (List) iterable;
        int size = list.size();
        ArrayList arrayList2 = new ArrayList((size / i2) + (size % i2 == 0 ? 0 : 1));
        int i3 = 0;
        while (true) {
            if (!(i3 >= 0 && i3 < size) || ((iD = ci.i.d(i, size - i3)) < i && !z)) {
                break;
            }
            ArrayList arrayList3 = new ArrayList(iD);
            for (int i4 = 0; i4 < iD; i4++) {
                arrayList3.add(list.get(i4 + i3));
            }
            arrayList2.add(arrayList3);
            i3 += i2;
        }
        return arrayList2;
    }

    public static final <T, R> List<Pair<T, R>> H0(Iterable<? extends T> iterable, Iterable<? extends R> iterable2) {
        wh.p.g(iterable, "<this>");
        wh.p.g(iterable2, "other");
        Iterator<? extends T> it = iterable.iterator();
        Iterator<? extends R> it2 = iterable2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(t.r(iterable, 10), t.r(iterable2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(ih.i.a(it.next(), it2.next()));
        }
        return arrayList;
    }

    public static final <T> ei.g<T> J(Iterable<? extends T> iterable) {
        wh.p.g(iterable, "<this>");
        return new a(iterable);
    }

    public static final <T> List<List<T>> K(Iterable<? extends T> iterable, int i) {
        wh.p.g(iterable, "<this>");
        return G0(iterable, i, i, true);
    }

    public static final <T> boolean L(Iterable<? extends T> iterable, T t) {
        wh.p.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(t);
        }
        return Z(iterable, t) >= 0;
    }

    public static final <T> int M(Iterable<? extends T> iterable) {
        wh.p.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        int i = 0;
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            it.next();
            i++;
            if (i < 0) {
                s.p();
            }
        }
        return i;
    }

    public static final <T> List<T> N(Iterable<? extends T> iterable) {
        wh.p.g(iterable, "<this>");
        return B0(E0(iterable));
    }

    public static final <T> List<T> O(Iterable<? extends T> iterable, int i) {
        ArrayList arrayList;
        wh.p.g(iterable, "<this>");
        int i2 = 0;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return B0(iterable);
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size() - i;
            if (size <= 0) {
                return s.h();
            }
            if (size == 1) {
                return r.b(g0(iterable));
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    List list = (List) iterable;
                    int size2 = list.size();
                    while (i < size2) {
                        arrayList.add(list.get(i));
                        i++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        for (T t : iterable) {
            if (i2 >= i) {
                arrayList.add(t);
            } else {
                i2++;
            }
        }
        return s.n(arrayList);
    }

    public static final <T> List<T> P(List<? extends T> list, int i) {
        wh.p.g(list, "<this>");
        if (i >= 0) {
            return w0(list, ci.i.b(list.size() - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    public static final <T> T Q(Iterable<? extends T> iterable, int i) {
        wh.p.g(iterable, "<this>");
        return iterable instanceof List ? (T) ((List) iterable).get(i) : (T) S(iterable, i, new a0(i));
    }

    public static final Object R(int i, int i2) {
        throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + i + '.');
    }

    public static final <T> T S(Iterable<? extends T> iterable, int i, vh.l<? super Integer, ? extends T> lVar) {
        wh.p.g(iterable, "<this>");
        wh.p.g(lVar, "defaultValue");
        int i2 = 0;
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (i >= 0 && i < list.size()) {
                i2 = 1;
            }
            return i2 != 0 ? (T) list.get(i) : (T) lVar.invoke(Integer.valueOf(i));
        }
        if (i < 0) {
            return (T) lVar.invoke(Integer.valueOf(i));
        }
        for (T t : iterable) {
            int i3 = i2 + 1;
            if (i == i2) {
                return t;
            }
            i2 = i3;
        }
        return (T) lVar.invoke(Integer.valueOf(i));
    }

    public static final <T> List<T> T(Iterable<? extends T> iterable) {
        wh.p.g(iterable, "<this>");
        return (List) U(iterable, new ArrayList());
    }

    public static final <C extends Collection<? super T>, T> C U(Iterable<? extends T> iterable, C c) {
        wh.p.g(iterable, "<this>");
        wh.p.g(c, "destination");
        for (T t : iterable) {
            if (t != null) {
                c.add(t);
            }
        }
        return c;
    }

    public static final <T> T V(Iterable<? extends T> iterable) {
        wh.p.g(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) W((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static final <T> T W(List<? extends T> list) {
        wh.p.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static final <T> T X(List<? extends T> list) {
        wh.p.g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static final <T> T Y(List<? extends T> list, int i) {
        wh.p.g(list, "<this>");
        boolean z = false;
        if (i >= 0 && i < list.size()) {
            z = true;
        }
        if (z) {
            return list.get(i);
        }
        return null;
    }

    public static final <T> int Z(Iterable<? extends T> iterable, T t) {
        wh.p.g(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(t);
        }
        int i = 0;
        for (T t2 : iterable) {
            if (i < 0) {
                s.q();
            }
            if (wh.p.b(t, t2)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final <T> int a0(List<? extends T> list, T t) {
        wh.p.g(list, "<this>");
        return list.indexOf(t);
    }

    public static final <T> Set<T> b0(Iterable<? extends T> iterable, Iterable<? extends T> iterable2) {
        wh.p.g(iterable, "<this>");
        wh.p.g(iterable2, "other");
        Set<T> setE0 = E0(iterable);
        x.G(setE0, iterable2);
        return setE0;
    }

    public static final <T, A extends Appendable> A c0(Iterable<? extends T> iterable, A a2, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, vh.l<? super T, ? extends CharSequence> lVar) throws IOException {
        wh.p.g(iterable, "<this>");
        wh.p.g(a2, "buffer");
        wh.p.g(charSequence, "separator");
        wh.p.g(charSequence2, "prefix");
        wh.p.g(charSequence3, "postfix");
        wh.p.g(charSequence4, "truncated");
        a2.append(charSequence2);
        int i2 = 0;
        for (T t : iterable) {
            i2++;
            if (i2 > 1) {
                a2.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            fi.o.a(a2, t, lVar);
        }
        if (i >= 0 && i2 > i) {
            a2.append(charSequence4);
        }
        a2.append(charSequence3);
        return a2;
    }

    public static /* synthetic */ Appendable d0(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, vh.l lVar, int i2, Object obj) {
        CharSequence charSequence5 = (i2 & 2) != 0 ? ", " : charSequence;
        int i3 = i2 & 4;
        CharSequence charSequence6 = HttpUrl.FRAGMENT_ENCODE_SET;
        CharSequence charSequence7 = i3 != 0 ? HttpUrl.FRAGMENT_ENCODE_SET : charSequence2;
        if ((i2 & 8) == 0) {
            charSequence6 = charSequence3;
        }
        return c0(iterable, appendable, charSequence5, charSequence7, charSequence6, (i2 & 16) != 0 ? -1 : i, (i2 & 32) != 0 ? "..." : charSequence4, (i2 & 64) != 0 ? null : lVar);
    }

    public static final <T> String e0(Iterable<? extends T> iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, vh.l<? super T, ? extends CharSequence> lVar) {
        wh.p.g(iterable, "<this>");
        wh.p.g(charSequence, "separator");
        wh.p.g(charSequence2, "prefix");
        wh.p.g(charSequence3, "postfix");
        wh.p.g(charSequence4, "truncated");
        return ((StringBuilder) c0(iterable, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, lVar)).toString();
    }

    public static /* synthetic */ String f0(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, vh.l lVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        int i3 = i2 & 2;
        CharSequence charSequence5 = HttpUrl.FRAGMENT_ENCODE_SET;
        CharSequence charSequence6 = i3 != 0 ? HttpUrl.FRAGMENT_ENCODE_SET : charSequence2;
        if ((i2 & 4) == 0) {
            charSequence5 = charSequence3;
        }
        if ((i2 & 8) != 0) {
            i = -1;
        }
        int i4 = i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            lVar = null;
        }
        return e0(iterable, charSequence, charSequence6, charSequence5, i4, charSequence7, lVar);
    }

    public static final <T> T g0(Iterable<? extends T> iterable) {
        wh.p.g(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) h0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static final <T> T h0(List<? extends T> list) {
        wh.p.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(s.j(list));
    }

    public static final <T> T i0(List<? extends T> list) {
        wh.p.g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static final <T extends Comparable<? super T>> T j0(Iterable<? extends T> iterable) {
        wh.p.g(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    public static final <T extends Comparable<? super T>> T k0(Iterable<? extends T> iterable) {
        wh.p.g(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    public static final <T> List<T> l0(Iterable<? extends T> iterable, T t) {
        wh.p.g(iterable, "<this>");
        ArrayList arrayList = new ArrayList(t.r(iterable, 10));
        boolean z = false;
        for (T t2 : iterable) {
            boolean z2 = true;
            if (!z && wh.p.b(t2, t)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                arrayList.add(t2);
            }
        }
        return arrayList;
    }

    public static final <T> List<T> m0(Iterable<? extends T> iterable, Iterable<? extends T> iterable2) {
        wh.p.g(iterable, "<this>");
        wh.p.g(iterable2, "elements");
        if (iterable instanceof Collection) {
            return n0((Collection) iterable, iterable2);
        }
        ArrayList arrayList = new ArrayList();
        x.w(arrayList, iterable);
        x.w(arrayList, iterable2);
        return arrayList;
    }

    public static final <T> List<T> n0(Collection<? extends T> collection, Iterable<? extends T> iterable) {
        wh.p.g(collection, "<this>");
        wh.p.g(iterable, "elements");
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            x.w(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static final <T> List<T> o0(Collection<? extends T> collection, T t) {
        wh.p.g(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(t);
        return arrayList;
    }

    public static final <T> T p0(Collection<? extends T> collection, Random random) {
        wh.p.g(collection, "<this>");
        wh.p.g(random, "random");
        if (collection.isEmpty()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        return (T) Q(collection, random.nextInt(collection.size()));
    }

    public static final <T> List<T> q0(Iterable<? extends T> iterable) {
        wh.p.g(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return B0(iterable);
        }
        List<T> listC0 = C0(iterable);
        z.H(listC0);
        return listC0;
    }

    public static final <T> T r0(Iterable<? extends T> iterable) {
        wh.p.g(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) s0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    public static final <T> T s0(List<? extends T> list) {
        wh.p.g(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    public static final <T> T t0(List<? extends T> list) {
        wh.p.g(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    public static final <T> List<T> u0(List<? extends T> list, ci.g gVar) {
        wh.p.g(list, "<this>");
        wh.p.g(gVar, "indices");
        return gVar.isEmpty() ? s.h() : B0(list.subList(gVar.m().intValue(), gVar.l().intValue() + 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> List<T> v0(Iterable<? extends T> iterable, Comparator<? super T> comparator) {
        wh.p.g(iterable, "<this>");
        wh.p.g(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List<T> listC0 = C0(iterable);
            w.v(listC0, comparator);
            return listC0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return B0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        l.p(array, comparator);
        return l.d(array);
    }

    public static final <T> List<T> w0(Iterable<? extends T> iterable, int i) {
        wh.p.g(iterable, "<this>");
        int i2 = 0;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return s.h();
        }
        if (iterable instanceof Collection) {
            if (i >= ((Collection) iterable).size()) {
                return B0(iterable);
            }
            if (i == 1) {
                return r.b(V(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return s.n(arrayList);
    }

    public static final boolean[] x0(Collection<Boolean> collection) {
        wh.p.g(collection, "<this>");
        boolean[] zArr = new boolean[collection.size()];
        Iterator<Boolean> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            zArr[i] = it.next().booleanValue();
            i++;
        }
        return zArr;
    }

    public static final <T, C extends Collection<? super T>> C y0(Iterable<? extends T> iterable, C c) {
        wh.p.g(iterable, "<this>");
        wh.p.g(c, "destination");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            c.add(it.next());
        }
        return c;
    }

    public static final <T> HashSet<T> z0(Iterable<? extends T> iterable) {
        wh.p.g(iterable, "<this>");
        return (HashSet) y0(iterable, new HashSet(k0.e(t.r(iterable, 12))));
    }
}
