package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Multisets {

    public static class ImmutableEntry<E> extends a<E> implements Serializable {
        private static final long serialVersionUID = 0;
        private final int count;
        private final E element;

        public ImmutableEntry<E> nextInBucket() {
            return null;
        }

        public final int getCount() {
            return this.count;
        }

        public final E getElement() {
            return this.element;
        }

        public ImmutableEntry(E e, int i) {
            this.element = e;
            this.count = i;
            j1.b(i, "count");
        }
    }

    public static abstract class a<E> implements b2.a<E> {
        public boolean equals(Object obj) {
            if (!(obj instanceof b2.a)) {
                return false;
            }
            b2.a aVar = (b2.a) obj;
            return getCount() == aVar.getCount() && k5.i.a(getElement(), aVar.getElement());
        }

        public int hashCode() {
            int iHashCode;
            Object element = getElement();
            if (element == null) {
                iHashCode = 0;
            } else {
                iHashCode = element.hashCode();
            }
            return iHashCode ^ getCount();
        }

        public String toString() {
            String strValueOf = String.valueOf(getElement());
            int count = getCount();
            if (count != 1) {
                return strValueOf + " x " + count;
            }
            return strValueOf;
        }
    }

    public static abstract class c<E> extends Sets.d<b2.a<E>> {
        public abstract b2<E> c();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof b2.a)) {
                return false;
            }
            b2.a aVar = (b2.a) obj;
            return aVar.getCount() > 0 && c().count(aVar.getElement()) == aVar.getCount();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (obj instanceof b2.a) {
                b2.a aVar = (b2.a) obj;
                Object element = aVar.getElement();
                int count = aVar.getCount();
                if (count != 0) {
                    return c().setCount(element, count, 0);
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            c().clear();
        }
    }

    public static final class d<E> implements Iterator<E> {
        public final b2<E> a;
        public final Iterator<b2.a<E>> b;
        public b2.a<E> c;
        public int d;
        public int e;
        public boolean f;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.d > 0 || this.b.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            j1.e(this.f);
            if (this.e == 1) {
                this.b.remove();
            } else {
                b2<E> b2Var = this.a;
                b2.a<E> aVar = this.c;
                Objects.requireNonNull(aVar);
                b2Var.remove(aVar.getElement());
            }
            this.e--;
            this.f = false;
        }

        public d(b2<E> b2Var, Iterator<b2.a<E>> it) {
            this.a = b2Var;
            this.b = it;
        }

        @Override // java.util.Iterator
        public E next() {
            if (hasNext()) {
                if (this.d == 0) {
                    b2.a<E> next = this.b.next();
                    this.c = next;
                    int count = next.getCount();
                    this.d = count;
                    this.e = count;
                }
                this.d--;
                this.f = true;
                b2.a<E> aVar = this.c;
                Objects.requireNonNull(aVar);
                return (E) aVar.getElement();
            }
            throw new NoSuchElementException();
        }
    }

    public static boolean e(b2<?> b2Var, Object obj) {
        if (obj == b2Var) {
            return true;
        }
        if (obj instanceof b2) {
            b2 b2Var2 = (b2) obj;
            if (b2Var.size() == b2Var2.size() && b2Var.entrySet().size() == b2Var2.entrySet().size()) {
                for (b2.a aVar : b2Var2.entrySet()) {
                    if (b2Var.count(aVar.getElement()) != aVar.getCount()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static abstract class b<E> extends Sets.d<E> {
        public abstract b2<E> c();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            c().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return c().contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return c().containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return c().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (c().remove(obj, Integer.MAX_VALUE) > 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return c().entrySet().size();
        }
    }

    public static <E> boolean b(b2<E> b2Var, b2<? extends E> b2Var2) {
        if (b2Var2 instanceof AbstractMapBasedMultiset) {
            return a(b2Var, (AbstractMapBasedMultiset) b2Var2);
        }
        if (b2Var2.isEmpty()) {
            return false;
        }
        for (b2.a aVar : b2Var2.entrySet()) {
            b2Var.add(aVar.getElement(), aVar.getCount());
        }
        return true;
    }

    public static <T> b2<T> d(Iterable<T> iterable) {
        return (b2) iterable;
    }

    public static <E> b2.a<E> f(E e, int i) {
        return new ImmutableEntry(e, i);
    }

    public static int g(Iterable<?> iterable) {
        if (iterable instanceof b2) {
            return ((b2) iterable).elementSet().size();
        }
        return 11;
    }

    public static <E> Iterator<E> h(b2<E> b2Var) {
        return new d(b2Var, b2Var.entrySet().iterator());
    }

    public static boolean i(b2<?> b2Var, Collection<?> collection) {
        if (collection instanceof b2) {
            collection = ((b2) collection).elementSet();
        }
        return b2Var.elementSet().removeAll(collection);
    }

    public static <E> int k(b2<E> b2Var, E e, int i) {
        j1.b(i, "count");
        int iCount = b2Var.count(e);
        int i2 = i - iCount;
        if (i2 > 0) {
            b2Var.add(e, i2);
        } else if (i2 < 0) {
            b2Var.remove(e, -i2);
        }
        return iCount;
    }

    public static <E> boolean l(b2<E> b2Var, E e, int i, int i2) {
        j1.b(i, "oldCount");
        j1.b(i2, "newCount");
        if (b2Var.count(e) != i) {
            return false;
        }
        b2Var.setCount(e, i2);
        return true;
    }

    public static <E> boolean a(b2<E> b2Var, AbstractMapBasedMultiset<? extends E> abstractMapBasedMultiset) {
        if (abstractMapBasedMultiset.isEmpty()) {
            return false;
        }
        abstractMapBasedMultiset.addTo(b2Var);
        return true;
    }

    public static <E> boolean c(b2<E> b2Var, Collection<? extends E> collection) {
        k5.l.m(b2Var);
        k5.l.m(collection);
        if (collection instanceof b2) {
            return b(b2Var, d(collection));
        }
        if (collection.isEmpty()) {
            return false;
        }
        return Iterators.a(b2Var, collection.iterator());
    }

    public static boolean j(b2<?> b2Var, Collection<?> collection) {
        k5.l.m(collection);
        if (collection instanceof b2) {
            collection = ((b2) collection).elementSet();
        }
        return b2Var.elementSet().retainAll(collection);
    }
}
