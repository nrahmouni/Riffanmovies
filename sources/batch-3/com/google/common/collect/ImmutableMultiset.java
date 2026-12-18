package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ImmutableMultiset<E> extends ImmutableMultisetGwtSerializationDependencies<E> implements b2<E> {
    private static final long serialVersionUID = 912559;
    public transient ImmutableList<E> b;
    public transient ImmutableSet<b2.a<E>> c;

    public final class EntrySet extends IndexedImmutableSet<b2.a<E>> {
        private static final long serialVersionUID = 0;

        public EntrySet() {
        }

        public /* synthetic */ EntrySet(ImmutableMultiset immutableMultiset, a aVar) {
            this();
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use EntrySetSerializedForm");
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof b2.a)) {
                return false;
            }
            b2.a aVar = (b2.a) obj;
            return aVar.getCount() > 0 && ImmutableMultiset.this.count(aVar.getElement()) == aVar.getCount();
        }

        /* JADX INFO: renamed from: get, reason: from bridge method before code generation */
        public b2.a<E> m4get(int i) {
            return ImmutableMultiset.this.getEntry(i);
        }

        @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return ImmutableMultiset.this.hashCode();
        }

        public boolean isPartialView() {
            return ImmutableMultiset.this.isPartialView();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return ImmutableMultiset.this.m2elementSet().size();
        }

        @Override // com.google.common.collect.ImmutableSet
        public Object writeReplace() {
            return new EntrySetSerializedForm(ImmutableMultiset.this);
        }
    }

    public static class EntrySetSerializedForm<E> implements Serializable {
        public final ImmutableMultiset<E> multiset;

        public Object readResolve() {
            return this.multiset.m3entrySet();
        }

        public EntrySetSerializedForm(ImmutableMultiset<E> immutableMultiset) {
            this.multiset = immutableMultiset;
        }
    }

    public class a extends r2<E> {
        public int a;
        public E b;
        public final /* synthetic */ Iterator c;

        public a(ImmutableMultiset immutableMultiset, Iterator it) {
            this.c = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a > 0 || this.c.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            if (this.a <= 0) {
                b2.a aVar = (b2.a) this.c.next();
                this.b = (E) aVar.getElement();
                this.a = aVar.getCount();
            }
            this.a--;
            E e = this.b;
            Objects.requireNonNull(e);
            return e;
        }
    }

    public static class b<E> extends ImmutableCollection.b<E> {
        public e2<E> a;
        public boolean b;
        public boolean c;

        public b() {
            this(4);
        }

        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public b<E> a(E e) {
            return j(e, 1);
        }

        public b(int i) {
            this.b = false;
            this.c = false;
            this.a = e2.c(i);
        }

        public static <T> e2<T> l(Iterable<T> iterable) {
            if (iterable instanceof RegularImmutableMultiset) {
                return ((RegularImmutableMultiset) iterable).contents;
            }
            if (iterable instanceof AbstractMapBasedMultiset) {
                return ((AbstractMapBasedMultiset) iterable).backingMap;
            }
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b<E> h(Iterable<? extends E> iterable) {
            Objects.requireNonNull(this.a);
            if (iterable instanceof b2) {
                b2 b2VarD = Multisets.d(iterable);
                e2 e2VarL = l(b2VarD);
                if (e2VarL != null) {
                    e2<E> e2Var = this.a;
                    e2Var.d(Math.max(e2Var.C(), e2VarL.C()));
                    for (int iE = e2VarL.e(); iE >= 0; iE = e2VarL.s(iE)) {
                        j(e2VarL.i(iE), e2VarL.k(iE));
                    }
                } else {
                    Set setEntrySet = b2VarD.entrySet();
                    e2<E> e2Var2 = this.a;
                    e2Var2.d(Math.max(e2Var2.C(), setEntrySet.size()));
                    for (b2.a aVar : b2VarD.entrySet()) {
                        j(aVar.getElement(), aVar.getCount());
                    }
                }
            } else {
                super.c(iterable);
            }
            return this;
        }

        public b<E> j(E e, int i) {
            Objects.requireNonNull(this.a);
            if (i == 0) {
                return this;
            }
            if (this.b) {
                this.a = new e2<>(this.a);
                this.c = false;
            }
            this.b = false;
            k5.l.m(e);
            e2<E> e2Var = this.a;
            e2Var.u(e, i + e2Var.f(e));
            return this;
        }

        public ImmutableMultiset<E> k() {
            Objects.requireNonNull(this.a);
            if (this.a.C() == 0) {
                return ImmutableMultiset.of();
            }
            if (this.c) {
                this.a = new e2<>(this.a);
                this.c = false;
            }
            this.b = true;
            return new RegularImmutableMultiset(this.a);
        }

        public b<E> g(E... eArr) {
            super.b(eArr);
            return this;
        }

        public b<E> i(Iterator<? extends E> it) {
            super.d(it);
            return this;
        }
    }

    public static <E> ImmutableMultiset<E> copyOf(E[] eArr) {
        return e(eArr);
    }

    public static /* synthetic */ int g(Object obj) {
        return 1;
    }

    public static <E> ImmutableMultiset<E> of() {
        return RegularImmutableMultiset.EMPTY;
    }

    public static <E> Collector<E, ?, ImmutableMultiset<E>> toImmutableMultiset() {
        return i1.N(Function.identity(), new w1());
    }

    public abstract /* synthetic */ int count(Object obj);

    /* JADX INFO: renamed from: elementSet, reason: from bridge method before code generation */
    public abstract ImmutableSet<E> m2elementSet();

    public abstract b2.a<E> getEntry(int i);

    @Deprecated
    public final int setCount(E e, int i) {
        throw new UnsupportedOperationException();
    }

    abstract Object writeReplace();

    public static <E> b<E> builder() {
        return new b<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> ImmutableMultiset<E> copyFromEntries(Collection<? extends b2.a<? extends E>> collection) {
        b bVar = new b(collection.size());
        for (b2.a<? extends E> aVar : collection) {
            bVar.j(aVar.getElement(), aVar.getCount());
        }
        return bVar.k();
    }

    public static <E> ImmutableMultiset<E> copyOf(Iterable<? extends E> iterable) {
        if (iterable instanceof ImmutableMultiset) {
            ImmutableMultiset<E> immutableMultiset = (ImmutableMultiset) iterable;
            if (!immutableMultiset.isPartialView()) {
                return immutableMultiset;
            }
        }
        b bVar = new b(Multisets.g(iterable));
        bVar.h(iterable);
        return bVar.k();
    }

    public static <E> ImmutableMultiset<E> e(E... eArr) {
        return new b().g(eArr).k();
    }

    public static <E> ImmutableMultiset<E> of(E e) {
        return e(e);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <T, E> Collector<T, ?, ImmutableMultiset<E>> toImmutableMultiset(Function<? super T, ? extends E> function, ToIntFunction<? super T> toIntFunction) {
        return i1.N(function, toIntFunction);
    }

    @Deprecated
    public final int add(E e, int i) {
        throw new UnsupportedOperationException();
    }

    public ImmutableList<E> asList() {
        ImmutableList<E> immutableList = this.b;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList<E> immutableListAsList = super.asList();
        this.b = immutableListAsList;
        return immutableListAsList;
    }

    /* JADX INFO: renamed from: entrySet, reason: from bridge method before code generation */
    public ImmutableSet<b2.a<E>> m3entrySet() {
        ImmutableSet<b2.a<E>> immutableSet = this.c;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet<b2.a<E>> immutableSetF = f();
        this.c = immutableSetF;
        return immutableSetF;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public r2<E> iterator() {
        return new a(this, m3entrySet().iterator());
    }

    @Deprecated
    public final int remove(Object obj, int i) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final boolean setCount(E e, int i, int i2) {
        throw new UnsupportedOperationException();
    }

    private ImmutableSet<b2.a<E>> f() {
        if (isEmpty()) {
            return ImmutableSet.of();
        }
        return new EntrySet(this, null);
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2) {
        return e(e, e2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        if (count(obj) > 0) {
            return true;
        }
        return false;
    }

    public int copyIntoArray(Object[] objArr, int i) {
        r2<b2.a<E>> it = m3entrySet().iterator();
        while (it.hasNext()) {
            b2.a aVar = (b2.a) it.next();
            Arrays.fill(objArr, i, aVar.getCount() + i, aVar.getElement());
            i += aVar.getCount();
        }
        return i;
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return Multisets.e(this, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return Sets.d(m3entrySet());
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return m3entrySet().toString();
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3) {
        return e(e, e2, e3);
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3, E e4) {
        return e(e, e2, e3, e4);
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3, E e4, E e5) {
        return e(e, e2, e3, e4, e5);
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        return new b().a(e).a(e2).a(e3).a(e4).a(e5).a(e6).g(eArr).k();
    }

    public static <E> ImmutableMultiset<E> copyOf(Iterator<? extends E> it) {
        return new b().i(it).k();
    }
}
