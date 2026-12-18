package com.google.common.collect;

import com.google.common.primitives.Ints;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class Iterators {

    public enum EmptyModifiableIterator implements Iterator<Object> {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            j1.e(false);
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> extends r2<T> {
        public final /* synthetic */ Iterator a;

        public a(Iterator it) {
            this.a = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            return (T) this.a.next();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class b<T> extends AbstractIterator<T> {
        public final /* synthetic */ Iterator c;
        public final /* synthetic */ k5.m d;

        public b(Iterator it, k5.m mVar) {
            this.c = it;
            this.d = mVar;
        }

        public T a() {
            while (this.c.hasNext()) {
                T t = (T) this.c.next();
                if (this.d.apply(t)) {
                    return t;
                }
            }
            return (T) b();
        }
    }

    public static final class c<T> extends com.google.common.collect.a<T> {
        public static final s2<Object> d = new c(new Object[0], 0);
        public final T[] c;

        public c(T[] tArr, int i) {
            super(tArr.length, i);
            this.c = tArr;
        }

        public T a(int i) {
            return this.c[i];
        }
    }

    public static class d<T> implements Iterator<T> {
        public Iterator<? extends T> a;
        public Iterator<? extends T> b = Iterators.g();
        public Iterator<? extends Iterator<? extends T>> c;
        public Deque<Iterator<? extends Iterator<? extends T>>> d;

        public final Iterator<? extends Iterator<? extends T>> a() {
            while (true) {
                Iterator<? extends Iterator<? extends T>> it = this.c;
                if (it != null && it.hasNext()) {
                    return this.c;
                }
                Deque<Iterator<? extends Iterator<? extends T>>> deque = this.d;
                if (deque == null || deque.isEmpty()) {
                    return null;
                }
                this.c = this.d.removeFirst();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (!((Iterator) k5.l.m(this.b)).hasNext()) {
                Iterator<? extends Iterator<? extends T>> itA = a();
                this.c = itA;
                if (itA == null) {
                    return false;
                }
                Iterator<? extends T> next = itA.next();
                this.b = next;
                if (next instanceof d) {
                    d dVar = (d) next;
                    this.b = dVar.b;
                    if (this.d == null) {
                        this.d = new ArrayDeque();
                    }
                    this.d.addFirst(this.c);
                    if (dVar.d != null) {
                        while (!dVar.d.isEmpty()) {
                            this.d.addFirst(dVar.d.removeLast());
                        }
                    }
                    this.c = dVar.c;
                }
            }
            return true;
        }

        @Override // java.util.Iterator
        public void remove() {
            Iterator<? extends T> it = this.a;
            if (it == null) {
                throw new IllegalStateException("no calls to next() since the last call to remove()");
            }
            it.remove();
            this.a = null;
        }

        public d(Iterator<? extends Iterator<? extends T>> it) {
            this.c = (Iterator) k5.l.m(it);
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                Iterator<? extends T> it = this.b;
                this.a = it;
                return it.next();
            }
            throw new NoSuchElementException();
        }
    }

    public static class e<E> implements g2<E> {
        public final Iterator<? extends E> a;
        public boolean b;
        public E c;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b || this.a.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            if (!this.b) {
                return this.a.next();
            }
            E e = (E) c2.a(this.c);
            this.b = false;
            this.c = null;
            return e;
        }

        public E peek() {
            if (!this.b) {
                this.c = this.a.next();
                this.b = true;
            }
            return (E) c2.a(this.c);
        }

        @Override // java.util.Iterator
        public void remove() {
            k5.l.s(!this.b, "Can't remove after you've peeked at next");
            this.a.remove();
        }

        public e(Iterator<? extends E> it) {
            this.a = (Iterator) k5.l.m(it);
        }
    }

    public static final class f<T> extends r2<T> {
        public static final Object b = new Object();
        public Object a;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a != b;
        }

        @Override // java.util.Iterator
        public T next() {
            T t = (T) this.a;
            Object obj = b;
            if (t == obj) {
                throw new NoSuchElementException();
            }
            this.a = obj;
            return t;
        }

        public f(T t) {
            this.a = t;
        }
    }

    public static boolean e(Iterator<?> it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static <T> Iterator<T> d(Iterator<? extends Iterator<? extends T>> it) {
        return new d(it);
    }

    public static <T> s2<T> h() {
        return (s2<T>) c.d;
    }

    public static <T> Iterator<T> i() {
        return EmptyModifiableIterator.INSTANCE;
    }

    public static <T> int p(Iterator<T> it, k5.m<? super T> mVar) {
        k5.l.n(mVar, "predicate");
        int i = 0;
        while (it.hasNext()) {
            if (mVar.apply(it.next())) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static <T> g2<T> q(Iterator<? extends T> it) {
        return it instanceof e ? (e) it : new e(it);
    }

    public static <T> r2<T> v(T t) {
        return new f(t);
    }

    public static int w(Iterator<?> it) {
        long j = 0;
        while (it.hasNext()) {
            it.next();
            j++;
        }
        return Ints.m(j);
    }

    public static String x(Iterator<?> it) {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        boolean z = true;
        while (it.hasNext()) {
            if (!z) {
                sb.append(", ");
            }
            z = false;
            sb.append(it.next());
        }
        sb.append(']');
        return sb.toString();
    }

    public static <T> boolean a(Collection<T> collection, Iterator<? extends T> it) {
        k5.l.m(collection);
        k5.l.m(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    public static <T> boolean b(Iterator<T> it, k5.m<? super T> mVar) {
        if (p(it, mVar) != -1) {
            return true;
        }
        return false;
    }

    public static void c(Iterator<?> it) {
        k5.l.m(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    public static boolean f(Iterator<?> it, Iterator<?> it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !k5.i.a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    public static <T> r2<T> g() {
        return h();
    }

    public static <T> r2<T> j(Iterator<T> it, k5.m<? super T> mVar) {
        k5.l.m(it);
        k5.l.m(mVar);
        return new b(it, mVar);
    }

    public static <T> T k(Iterator<T> it, k5.m<? super T> mVar) {
        k5.l.m(it);
        k5.l.m(mVar);
        while (it.hasNext()) {
            T next = it.next();
            if (mVar.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    public static <T> T l(Iterator<T> it) {
        T next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static <T> T m(Iterator<? extends T> it, T t) {
        if (it.hasNext()) {
            return (T) l(it);
        }
        return t;
    }

    public static <T> T n(Iterator<? extends T> it, T t) {
        if (it.hasNext()) {
            return it.next();
        }
        return t;
    }

    public static <T> T o(Iterator<T> it) {
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("expected one element but was: <");
        sb.append(next);
        for (int i = 0; i < 4 && it.hasNext(); i++) {
            sb.append(", ");
            sb.append(it.next());
        }
        if (it.hasNext()) {
            sb.append(", ...");
        }
        sb.append('>');
        throw new IllegalArgumentException(sb.toString());
    }

    public static <T> T r(Iterator<T> it) {
        if (it.hasNext()) {
            T next = it.next();
            it.remove();
            return next;
        }
        return null;
    }

    public static boolean s(Iterator<?> it, Collection<?> collection) {
        k5.l.m(collection);
        boolean z = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static <T> boolean t(Iterator<T> it, k5.m<? super T> mVar) {
        k5.l.m(mVar);
        boolean z = false;
        while (it.hasNext()) {
            if (mVar.apply(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static boolean u(Iterator<?> it, Collection<?> collection) {
        k5.l.m(collection);
        boolean z = false;
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static <T> r2<T> y(Iterator<? extends T> it) {
        k5.l.m(it);
        if (it instanceof r2) {
            return (r2) it;
        }
        return new a(it);
    }
}
