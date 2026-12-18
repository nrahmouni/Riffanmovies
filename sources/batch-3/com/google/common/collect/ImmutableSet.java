package com.google.common.collect;

import com.google.j2objc.annotations.RetainedWith;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.stream.Collector;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ImmutableSet<E> extends ImmutableCollection<E> implements Set<E> {
    public static final int MAX_TABLE_SIZE = 1073741824;
    private static final long serialVersionUID = 912559;

    @RetainedWith
    public transient ImmutableList<E> b;

    public static class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        public final Object[] elements;

        public Object readResolve() {
            return ImmutableSet.copyOf(this.elements);
        }

        public SerializedForm(Object[] objArr) {
            this.elements = objArr;
        }
    }

    public static class a<E> extends ImmutableCollection.a<E> {
        public Object[] d;
        public int e;

        public a() {
            super(4);
        }

        public a(int i) {
            super(i);
            this.d = new Object[ImmutableSet.chooseTableSize(i)];
        }

        public a<E> j(E... eArr) {
            if (this.d != null) {
                for (E e : eArr) {
                    a(e);
                }
            } else {
                super.b(eArr);
            }
            return this;
        }

        public final void m(E e) {
            Objects.requireNonNull(this.d);
            int length = this.d.length - 1;
            int iHashCode = e.hashCode();
            int iB = v1.b(iHashCode);
            while (true) {
                int i = iB & length;
                Object[] objArr = this.d;
                Object obj = objArr[i];
                if (obj == null) {
                    objArr[i] = e;
                    this.e += iHashCode;
                    super.f(e);
                    return;
                } else if (obj.equals(e)) {
                    return;
                } else {
                    iB = i + 1;
                }
            }
        }

        public ImmutableSet<E> n() {
            ImmutableSet<E> immutableSetC;
            int i = ((ImmutableCollection.a) this).b;
            if (i == 0) {
                return ImmutableSet.of();
            }
            if (i == 1) {
                Object obj = ((ImmutableCollection.a) this).a[0];
                Objects.requireNonNull(obj);
                return ImmutableSet.of(obj);
            }
            if (this.d == null || ImmutableSet.chooseTableSize(i) != this.d.length) {
                immutableSetC = ImmutableSet.c(((ImmutableCollection.a) this).b, ((ImmutableCollection.a) this).a);
                ((ImmutableCollection.a) this).b = immutableSetC.size();
            } else {
                Object[] objArrCopyOf = ImmutableSet.e(((ImmutableCollection.a) this).b, ((ImmutableCollection.a) this).a.length) ? Arrays.copyOf(((ImmutableCollection.a) this).a, ((ImmutableCollection.a) this).b) : ((ImmutableCollection.a) this).a;
                int i2 = this.e;
                Object[] objArr = this.d;
                immutableSetC = new RegularImmutableSet<>(objArrCopyOf, i2, objArr, objArr.length - 1, ((ImmutableCollection.a) this).b);
            }
            ((ImmutableCollection.a) this).c = true;
            this.d = null;
            return immutableSetC;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a<E> o(a<E> aVar) {
            if (this.d != null) {
                for (int i = 0; i < ((ImmutableCollection.a) aVar).b; i++) {
                    Object obj = ((ImmutableCollection.a) aVar).a[i];
                    Objects.requireNonNull(obj);
                    a(obj);
                }
            } else {
                g(((ImmutableCollection.a) aVar).a, ((ImmutableCollection.a) aVar).b);
            }
            return this;
        }

        /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
        public a<E> a(E e) {
            k5.l.m(e);
            if (this.d != null && ImmutableSet.chooseTableSize(((ImmutableCollection.a) this).b) <= this.d.length) {
                m(e);
                return this;
            }
            this.d = null;
            super.f(e);
            return this;
        }

        public a<E> k(Iterable<? extends E> iterable) {
            k5.l.m(iterable);
            if (this.d != null) {
                Iterator<? extends E> it = iterable.iterator();
                while (it.hasNext()) {
                    a(it.next());
                }
            } else {
                super.c(iterable);
            }
            return this;
        }

        public a<E> l(Iterator<? extends E> it) {
            k5.l.m(it);
            while (it.hasNext()) {
                a(it.next());
            }
            return this;
        }
    }

    public static int chooseTableSize(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            k5.l.e(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    public static <E> ImmutableSet<E> copyOf(Collection<? extends E> collection) {
        if ((collection instanceof ImmutableSet) && !(collection instanceof SortedSet)) {
            ImmutableSet<E> immutableSet = (ImmutableSet) collection;
            if (!immutableSet.isPartialView()) {
                return immutableSet;
            }
        }
        Object[] array = collection.toArray();
        return c(array.length, array);
    }

    public static boolean e(int i, int i2) {
        return i < (i2 >> 1) + (i2 >> 2);
    }

    public static <E> ImmutableSet<E> of() {
        return RegularImmutableSet.EMPTY;
    }

    public boolean isHashCodeFast() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public abstract r2<E> iterator();

    public static <E> a<E> builder() {
        return new a<>();
    }

    public static <E> a<E> builderWithExpectedSize(int i) {
        j1.b(i, "expectedSize");
        return new a<>(i);
    }

    public static <E> ImmutableSet<E> c(int i, Object... objArr) {
        if (i == 0) {
            return of();
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return of(obj);
        }
        int iChooseTableSize = chooseTableSize(i);
        Object[] objArr2 = new Object[iChooseTableSize];
        int i2 = iChooseTableSize - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object objA = d2.a(objArr[i5], i5);
            int iHashCode = objA.hashCode();
            int iB = v1.b(iHashCode);
            while (true) {
                int i6 = iB & i2;
                Object obj2 = objArr2[i6];
                if (obj2 == null) {
                    objArr[i4] = objA;
                    objArr2[i6] = objA;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj2.equals(objA)) {
                    break;
                }
                iB++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return new SingletonImmutableSet(obj3);
        }
        if (chooseTableSize(i4) < iChooseTableSize / 2) {
            return c(i4, objArr);
        }
        if (e(i4, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new RegularImmutableSet(objArr, i3, objArr2, i2, i4);
    }

    public static <E> ImmutableSet<E> of(E e) {
        return new SingletonImmutableSet(e);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public ImmutableList<E> asList() {
        ImmutableList<E> immutableList = this.b;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList<E> immutableListCreateAsList = createAsList();
        this.b = immutableListCreateAsList;
        return immutableListCreateAsList;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof ImmutableSet) && isHashCodeFast() && ((ImmutableSet) obj).isHashCodeFast() && hashCode() != obj.hashCode()) {
            return false;
        }
        return Sets.a(this, obj);
    }

    Object writeReplace() {
        return new SerializedForm(toArray());
    }

    public static <E> ImmutableSet<E> of(E e, E e2) {
        return c(2, e, e2);
    }

    public static <E> Collector<E, ?, ImmutableSet<E>> toImmutableSet() {
        return i1.P();
    }

    public ImmutableList<E> createAsList() {
        return ImmutableList.asImmutableList(toArray());
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return Sets.d(this);
    }

    public static <E> ImmutableSet<E> of(E e, E e2, E e3) {
        return c(3, e, e2, e3);
    }

    public static <E> ImmutableSet<E> of(E e, E e2, E e3, E e4) {
        return c(4, e, e2, e3, e4);
    }

    public static <E> ImmutableSet<E> copyOf(Iterable<? extends E> iterable) {
        if (iterable instanceof Collection) {
            return copyOf((Collection) iterable);
        }
        return copyOf(iterable.iterator());
    }

    public static <E> ImmutableSet<E> of(E e, E e2, E e3, E e4, E e5) {
        return c(5, e, e2, e3, e4, e5);
    }

    @SafeVarargs
    public static <E> ImmutableSet<E> of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        k5.l.e(eArr.length <= 2147483641, "the total number of elements must fit in an int");
        int length = eArr.length + 6;
        Object[] objArr = new Object[length];
        objArr[0] = e;
        objArr[1] = e2;
        objArr[2] = e3;
        objArr[3] = e4;
        objArr[4] = e5;
        objArr[5] = e6;
        System.arraycopy(eArr, 0, objArr, 6, eArr.length);
        return c(length, objArr);
    }

    public static <E> ImmutableSet<E> copyOf(Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return of();
        }
        E next = it.next();
        if (!it.hasNext()) {
            return of((Object) next);
        }
        return new a().a(next).l(it).n();
    }

    public static <E> ImmutableSet<E> copyOf(E[] eArr) {
        int length = eArr.length;
        if (length == 0) {
            return of();
        }
        if (length != 1) {
            return c(eArr.length, (Object[]) eArr.clone());
        }
        return of((Object) eArr[0]);
    }
}
