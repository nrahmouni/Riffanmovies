package com.google.common.collect;

import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
abstract class AbstractMapBasedMultiset<E> extends d<E> implements Serializable {
    private static final long serialVersionUID = 0;
    public transient e2<E> backingMap;
    public transient long size;

    public class a extends AbstractMapBasedMultiset<E>.c<E> {
        public a() {
            super();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultiset.c
        public E b(int i) {
            return (E) AbstractMapBasedMultiset.this.backingMap.i(i);
        }
    }

    public class b extends AbstractMapBasedMultiset<E>.c<b2.a<E>> {
        public b() {
            super();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultiset.c
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public b2.a<E> b(int i) {
            return AbstractMapBasedMultiset.this.backingMap.g(i);
        }
    }

    public abstract class c<T> implements Iterator<T> {
        public int a;
        public int b = -1;
        public int c;

        public abstract T b(int i);

        public c() {
            this.a = AbstractMapBasedMultiset.this.backingMap.e();
            this.c = AbstractMapBasedMultiset.this.backingMap.d;
        }

        public final void a() {
            if (AbstractMapBasedMultiset.this.backingMap.d != this.c) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            if (this.a >= 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                T tB = b(this.a);
                int i = this.a;
                this.b = i;
                this.a = AbstractMapBasedMultiset.this.backingMap.s(i);
                return tB;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            boolean z;
            a();
            if (this.b != -1) {
                z = true;
            } else {
                z = false;
            }
            j1.e(z);
            AbstractMapBasedMultiset abstractMapBasedMultiset = AbstractMapBasedMultiset.this;
            abstractMapBasedMultiset.size -= (long) abstractMapBasedMultiset.backingMap.x(this.b);
            this.a = AbstractMapBasedMultiset.this.backingMap.t(this.a, this.b);
            this.b = -1;
            this.c = AbstractMapBasedMultiset.this.backingMap.d;
        }
    }

    public abstract e2<E> newBackingMap(int i);

    public final int setCount(E e, int i) {
        j1.b(i, "count");
        e2<E> e2Var = this.backingMap;
        int iV = i == 0 ? e2Var.v(e) : e2Var.u(e, i);
        this.size += (long) (i - iV);
        return iV;
    }

    public final int add(E e, int i) {
        if (i == 0) {
            return count(e);
        }
        k5.l.f(i > 0, "occurrences cannot be negative: %s", i);
        int iM = this.backingMap.m(e);
        if (iM == -1) {
            this.backingMap.u(e, i);
            this.size += (long) i;
            return 0;
        }
        int iK = this.backingMap.k(iM);
        long j = i;
        long j2 = ((long) iK) + j;
        k5.l.h(j2 <= 2147483647L, "too many occurrences: %s", j2);
        this.backingMap.B(iM, (int) j2);
        this.size += j;
        return iK;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.backingMap.a();
        this.size = 0L;
    }

    public final int count(Object obj) {
        return this.backingMap.f(obj);
    }

    public final int distinctElements() {
        return this.backingMap.C();
    }

    public final Iterator<E> elementIterator() {
        return new a();
    }

    public final Iterator<b2.a<E>> entryIterator() {
        return new b();
    }

    public final int remove(Object obj, int i) {
        if (i == 0) {
            return count(obj);
        }
        k5.l.f(i > 0, "occurrences cannot be negative: %s", i);
        int iM = this.backingMap.m(obj);
        if (iM == -1) {
            return 0;
        }
        int iK = this.backingMap.k(iM);
        if (iK > i) {
            this.backingMap.B(iM, iK - i);
        } else {
            this.backingMap.x(iM);
            i = iK;
        }
        this.size -= (long) i;
        return iK;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return Ints.m(this.size);
    }

    public AbstractMapBasedMultiset(int i) {
        this.backingMap = newBackingMap(i);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int iD = j2.d(objectInputStream);
        this.backingMap = newBackingMap(3);
        j2.c(this, objectInputStream, iD);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        j2.f(this, objectOutputStream);
    }

    public void addTo(b2<? super E> b2Var) {
        k5.l.m(b2Var);
        int iE = this.backingMap.e();
        while (iE >= 0) {
            b2Var.add(this.backingMap.i(iE), this.backingMap.k(iE));
            iE = this.backingMap.s(iE);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        return Multisets.h(this);
    }

    public final boolean setCount(E e, int i, int i2) {
        j1.b(i, "oldCount");
        j1.b(i2, "newCount");
        int iM = this.backingMap.m(e);
        if (iM == -1) {
            if (i != 0) {
                return false;
            }
            if (i2 > 0) {
                this.backingMap.u(e, i2);
                this.size += (long) i2;
            }
            return true;
        }
        if (this.backingMap.k(iM) != i) {
            return false;
        }
        if (i2 == 0) {
            this.backingMap.x(iM);
            this.size -= (long) i;
        } else {
            this.backingMap.B(iM, i2);
            this.size += (long) (i2 - i);
        }
        return true;
    }
}
