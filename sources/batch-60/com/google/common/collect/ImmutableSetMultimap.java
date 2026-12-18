package com.google.common.collect;

import com.google.j2objc.annotations.RetainedWith;
import com.google.j2objc.annotations.Weak;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Stream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ImmutableSetMultimap<K, V> extends ImmutableMultimap<K, V> implements k2<K, V> {
    private static final long serialVersionUID = 0;
    public final transient ImmutableSet<V> f;

    @RetainedWith
    public transient ImmutableSetMultimap<V, K> g;

    @RetainedWith
    public transient ImmutableSet<Map.Entry<K, V>> h;

    public static final class EntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {

        @Weak
        public final transient ImmutableSetMultimap<K, V> c;

        public boolean isPartialView() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.c.containsEntry(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public r2<Map.Entry<K, V>> iterator() {
            return this.c.entryIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.c.size();
        }

        public EntrySet(ImmutableSetMultimap<K, V> immutableSetMultimap) {
            this.c = immutableSetMultimap;
        }

        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public static final class a<K, V> extends ImmutableMultimap.c<K, V> {
        public ImmutableSetMultimap<K, V> h() {
            Collection collectionEntrySet = ((ImmutableMultimap.c) this).a.entrySet();
            Comparator comparator = ((ImmutableMultimap.c) this).b;
            if (comparator != null) {
                collectionEntrySet = Ordering.from(comparator).onKeys().immutableSortedCopy(collectionEntrySet);
            }
            return ImmutableSetMultimap.fromMapEntries(collectionEntrySet, ((ImmutableMultimap.c) this).c);
        }

        public Collection<V> c() {
            return h2.f();
        }

        public a<K, V> i(ImmutableMultimap.c<K, V> cVar) {
            super.b(cVar);
            return this;
        }

        /* JADX INFO: renamed from: j, reason: from bridge method before code generation */
        public a<K, V> d(K k, V v) {
            super.d(k, v);
            return this;
        }

        /* JADX INFO: renamed from: k, reason: from bridge method before code generation */
        public a<K, V> e(Map.Entry<? extends K, ? extends V> entry) {
            super.e(entry);
            return this;
        }

        public a<K, V> l(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            super.f(iterable);
            return this;
        }

        /* JADX INFO: renamed from: m, reason: from bridge method before code generation */
        public a<K, V> g(K k, Iterable<? extends V> iterable) {
            super.g(k, iterable);
            return this;
        }
    }

    public static final class b {
        public static final j2.b<ImmutableSetMultimap> a = j2.a(ImmutableSetMultimap.class, "emptySet");
    }

    public static <K, V> ImmutableSetMultimap<K, V> copyOf(a2<? extends K, ? extends V> a2Var) {
        return a(a2Var, null);
    }

    public static <K, V> ImmutableSetMultimap<K, V> of() {
        return EmptyImmutableSetMultimap.INSTANCE;
    }

    public static <V> ImmutableSet<V> b(Comparator<? super V> comparator) {
        return comparator == null ? ImmutableSet.of() : ImmutableSortedSet.emptySet(comparator);
    }

    public static <K, V> a<K, V> builder() {
        return new a<>();
    }

    public static <K, V> ImmutableSetMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        return new a().l(iterable).h();
    }

    public static <V> ImmutableSet<V> d(Comparator<? super V> comparator, Collection<? extends V> collection) {
        return comparator == null ? ImmutableSet.copyOf((Collection) collection) : ImmutableSortedSet.copyOf(comparator, collection);
    }

    public static <V> ImmutableSet.a<V> e(Comparator<? super V> comparator) {
        return comparator == null ? new ImmutableSet.a<>() : new ImmutableSortedSet.a(comparator);
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v) {
        a aVarBuilder = builder();
        aVarBuilder.d(k, v);
        return aVarBuilder.h();
    }

    public ImmutableSetMultimap<V, K> inverse() {
        ImmutableSetMultimap<V, K> immutableSetMultimap = this.g;
        if (immutableSetMultimap != null) {
            return immutableSetMultimap;
        }
        ImmutableSetMultimap<V, K> immutableSetMultimapC = c();
        this.g = immutableSetMultimapC;
        return immutableSetMultimapC;
    }

    public Comparator<? super V> valueComparator() {
        ImmutableSet<V> immutableSet = this.f;
        if (immutableSet instanceof ImmutableSortedSet) {
            return ((ImmutableSortedSet) immutableSet).comparator();
        }
        return null;
    }

    public ImmutableSetMultimap(ImmutableMap<K, ImmutableSet<V>> immutableMap, int i, Comparator<? super V> comparator) {
        super(immutableMap, i);
        this.f = b(comparator);
    }

    public static <K, V> ImmutableSetMultimap<K, V> a(a2<? extends K, ? extends V> a2Var, Comparator<? super V> comparator) {
        k5.l.m(a2Var);
        if (a2Var.isEmpty() && comparator == null) {
            return of();
        }
        if (a2Var instanceof ImmutableSetMultimap) {
            ImmutableSetMultimap<K, V> immutableSetMultimap = (ImmutableSetMultimap) a2Var;
            if (!immutableSetMultimap.isPartialView()) {
                return immutableSetMultimap;
            }
        }
        return fromMapEntries(a2Var.asMap().entrySet(), comparator);
    }

    public static <T, K, V> Collector<T, ?, ImmutableSetMultimap<K, V>> flatteningToImmutableSetMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends Stream<? extends V>> function2) {
        return i1.r(function, function2);
    }

    public static <K, V> ImmutableSetMultimap<K, V> fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        ImmutableMap.b bVar = new ImmutableMap.b(collection.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            ImmutableSet immutableSetD = d(comparator, entry.getValue());
            if (!immutableSetD.isEmpty()) {
                bVar.g(key, immutableSetD);
                size += immutableSetD.size();
            }
        }
        return new ImmutableSetMultimap<>(bVar.c(), size, comparator);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Comparator comparator = (Comparator) objectInputStream.readObject();
        int i = objectInputStream.readInt();
        if (i >= 0) {
            ImmutableMap.b bVarBuilder = ImmutableMap.builder();
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object object = objectInputStream.readObject();
                Objects.requireNonNull(object);
                int i4 = objectInputStream.readInt();
                if (i4 > 0) {
                    ImmutableSet.a aVarE = e(comparator);
                    for (int i5 = 0; i5 < i4; i5++) {
                        Object object2 = objectInputStream.readObject();
                        Objects.requireNonNull(object2);
                        aVarE.i(object2);
                    }
                    ImmutableSet immutableSetN = aVarE.n();
                    if (immutableSetN.size() == i4) {
                        bVarBuilder.g(object, immutableSetN);
                        i2 += i4;
                    } else {
                        throw new InvalidObjectException("Duplicate key-value pairs exist for key " + object);
                    }
                } else {
                    throw new InvalidObjectException("Invalid value count " + i4);
                }
            }
            try {
                ImmutableMultimap.d.a.b(this, bVarBuilder.c());
                ImmutableMultimap.d.b.a(this, i2);
                b.a.b(this, b(comparator));
                return;
            } catch (IllegalArgumentException e) {
                throw ((InvalidObjectException) new InvalidObjectException(e.getMessage()).initCause(e));
            }
        }
        throw new InvalidObjectException("Invalid key count " + i);
    }

    public static <T, K, V> Collector<T, ?, ImmutableSetMultimap<K, V>> toImmutableSetMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        return i1.Q(function, function2);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(valueComparator());
        j2.e(this, objectOutputStream);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ImmutableSetMultimap<V, K> c() {
        a aVarBuilder = builder();
        r2 it = m2entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            aVarBuilder.d(entry.getValue(), entry.getKey());
        }
        ImmutableSetMultimap<V, K> immutableSetMultimapH = aVarBuilder.h();
        immutableSetMultimapH.g = this;
        return immutableSetMultimapH;
    }

    /* JADX INFO: renamed from: entries, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ImmutableSet<Map.Entry<K, V>> m2entries() {
        ImmutableSet<Map.Entry<K, V>> immutableSet = this.h;
        if (immutableSet != null) {
            return immutableSet;
        }
        EntrySet entrySet = new EntrySet(this);
        this.h = entrySet;
        return entrySet;
    }

    /* JADX INFO: renamed from: get, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ImmutableSet<V> m5get(K k) {
        return (ImmutableSet) k5.g.a((ImmutableSet) ((ImmutableMultimap) this).map.get(k), this.f);
    }

    @Deprecated
    /* JADX INFO: renamed from: removeAll, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final ImmutableSet<V> m9removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    /* JADX INFO: renamed from: replaceValues, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final ImmutableSet<V> m12replaceValues(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v, K k2, V v2) {
        a aVarBuilder = builder();
        aVarBuilder.d(k, v);
        aVarBuilder.d(k2, v2);
        return aVarBuilder.h();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3) {
        a aVarBuilder = builder();
        aVarBuilder.d(k, v);
        aVarBuilder.d(k2, v2);
        aVarBuilder.d(k3, v3);
        return aVarBuilder.h();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        a aVarBuilder = builder();
        aVarBuilder.d(k, v);
        aVarBuilder.d(k2, v2);
        aVarBuilder.d(k3, v3);
        aVarBuilder.d(k4, v4);
        return aVarBuilder.h();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        a aVarBuilder = builder();
        aVarBuilder.d(k, v);
        aVarBuilder.d(k2, v2);
        aVarBuilder.d(k3, v3);
        aVarBuilder.d(k4, v4);
        aVarBuilder.d(k5, v5);
        return aVarBuilder.h();
    }
}
