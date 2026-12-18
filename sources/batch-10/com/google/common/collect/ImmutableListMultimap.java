package com.google.common.collect;

import com.google.j2objc.annotations.RetainedWith;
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

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ImmutableListMultimap<K, V> extends ImmutableMultimap<K, V> implements z1<K, V> {
    private static final long serialVersionUID = 0;

    @RetainedWith
    public transient ImmutableListMultimap<V, K> f;

    public static <K, V> ImmutableListMultimap<K, V> copyOf(a2<? extends K, ? extends V> a2Var) {
        if (a2Var.isEmpty()) {
            return of();
        }
        if (a2Var instanceof ImmutableListMultimap) {
            ImmutableListMultimap<K, V> immutableListMultimap = (ImmutableListMultimap) a2Var;
            if (!immutableListMultimap.isPartialView()) {
                return immutableListMultimap;
            }
        }
        return fromMapEntries(a2Var.asMap().entrySet(), null);
    }

    public static <K, V> ImmutableListMultimap<K, V> of() {
        return EmptyImmutableListMultimap.INSTANCE;
    }

    public static final class a<K, V> extends ImmutableMultimap.c<K, V> {
        public ImmutableListMultimap<K, V> h() {
            return (ImmutableListMultimap) super.a();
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

    public static <K, V> a<K, V> builder() {
        return new a<>();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v) {
        a aVarBuilder = builder();
        aVarBuilder.d(k, v);
        return aVarBuilder.h();
    }

    /* JADX INFO: renamed from: inverse, reason: from bridge method before code generation */
    public ImmutableListMultimap<V, K> m4inverse() {
        ImmutableListMultimap<V, K> immutableListMultimap = this.f;
        if (immutableListMultimap != null) {
            return immutableListMultimap;
        }
        ImmutableListMultimap<V, K> immutableListMultimapA = a();
        this.f = immutableListMultimapA;
        return immutableListMultimapA;
    }

    public ImmutableListMultimap(ImmutableMap<K, ImmutableList<V>> immutableMap, int i) {
        super(immutableMap, i);
    }

    public static <T, K, V> Collector<T, ?, ImmutableListMultimap<K, V>> flatteningToImmutableListMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends Stream<? extends V>> function2) {
        return i1.q(function, function2);
    }

    public static <K, V> ImmutableListMultimap<K, V> fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, Comparator<? super V> comparator) {
        ImmutableList immutableListSortedCopyOf;
        if (collection.isEmpty()) {
            return of();
        }
        ImmutableMap.b bVar = new ImmutableMap.b(collection.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            if (comparator == null) {
                immutableListSortedCopyOf = ImmutableList.copyOf((Collection) value);
            } else {
                immutableListSortedCopyOf = ImmutableList.sortedCopyOf(comparator, value);
            }
            if (!immutableListSortedCopyOf.isEmpty()) {
                bVar.g(key, immutableListSortedCopyOf);
                size += immutableListSortedCopyOf.size();
            }
        }
        return new ImmutableListMultimap<>(bVar.c(), size);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i >= 0) {
            ImmutableMap.b bVarBuilder = ImmutableMap.builder();
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object object = objectInputStream.readObject();
                Objects.requireNonNull(object);
                int i4 = objectInputStream.readInt();
                if (i4 > 0) {
                    ImmutableList.a aVarBuilder = ImmutableList.builder();
                    for (int i5 = 0; i5 < i4; i5++) {
                        Object object2 = objectInputStream.readObject();
                        Objects.requireNonNull(object2);
                        aVarBuilder.i(object2);
                    }
                    bVarBuilder.g(object, aVarBuilder.m());
                    i2 += i4;
                } else {
                    throw new InvalidObjectException("Invalid value count " + i4);
                }
            }
            try {
                ImmutableMultimap.d.a.b(this, bVarBuilder.c());
                ImmutableMultimap.d.b.a(this, i2);
                return;
            } catch (IllegalArgumentException e) {
                throw ((InvalidObjectException) new InvalidObjectException(e.getMessage()).initCause(e));
            }
        }
        throw new InvalidObjectException("Invalid key count " + i);
    }

    public static <T, K, V> Collector<T, ?, ImmutableListMultimap<K, V>> toImmutableListMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        return i1.K(function, function2);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        j2.e(this, objectOutputStream);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ImmutableListMultimap<V, K> a() {
        a aVarBuilder = builder();
        r2 it = entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            aVarBuilder.d(entry.getValue(), entry.getKey());
        }
        ImmutableListMultimap<V, K> immutableListMultimapH = aVarBuilder.h();
        immutableListMultimapH.f = this;
        return immutableListMultimapH;
    }

    /* JADX INFO: renamed from: get, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ImmutableList<V> m3get(K k) {
        ImmutableList<V> immutableList = (ImmutableList) ((ImmutableMultimap) this).map.get(k);
        return immutableList == null ? ImmutableList.of() : immutableList;
    }

    @Deprecated
    /* JADX INFO: renamed from: removeAll, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final ImmutableList<V> m7removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    /* JADX INFO: renamed from: replaceValues, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final ImmutableList<V> m10replaceValues(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2) {
        a aVarBuilder = builder();
        aVarBuilder.d(k, v);
        aVarBuilder.d(k2, v2);
        return aVarBuilder.h();
    }

    public static <K, V> ImmutableListMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        return new a().l(iterable).h();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3) {
        a aVarBuilder = builder();
        aVarBuilder.d(k, v);
        aVarBuilder.d(k2, v2);
        aVarBuilder.d(k3, v3);
        return aVarBuilder.h();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        a aVarBuilder = builder();
        aVarBuilder.d(k, v);
        aVarBuilder.d(k2, v2);
        aVarBuilder.d(k3, v3);
        aVarBuilder.d(k4, v4);
        return aVarBuilder.h();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        a aVarBuilder = builder();
        aVarBuilder.d(k, v);
        aVarBuilder.d(k2, v2);
        aVarBuilder.d(k3, v3);
        aVarBuilder.d(k4, v4);
        aVarBuilder.d(k5, v5);
        return aVarBuilder.h();
    }
}
