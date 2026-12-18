package com.google.common.collect;

import com.google.j2objc.annotations.Weak;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class Multimaps {

    public static class CustomListMultimap<K, V> extends AbstractListMultimap<K, V> {
        private static final long serialVersionUID = 0;
        public transient k5.p<? extends List<V>> factory;

        public List<V> createCollection() {
            return (List) this.factory.get();
        }

        public CustomListMultimap(Map<K, Collection<V>> map, k5.p<? extends List<V>> pVar) {
            super(map);
            this.factory = (k5.p) k5.l.m(pVar);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            this.factory = (k5.p) object;
            Object object2 = objectInputStream.readObject();
            Objects.requireNonNull(object2);
            setMap((Map) object2);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.factory);
            objectOutputStream.writeObject(backingMap());
        }

        public Map<K, Collection<V>> createAsMap() {
            return createMaybeNavigableAsMap();
        }

        public Set<K> createKeySet() {
            return createMaybeNavigableKeySet();
        }
    }

    public static class CustomSetMultimap<K, V> extends AbstractSetMultimap<K, V> {
        private static final long serialVersionUID = 0;
        public transient k5.p<? extends Set<V>> factory;

        public Set<V> createCollection() {
            return (Set) this.factory.get();
        }

        public <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> collection) {
            if (collection instanceof NavigableSet) {
                return Sets.k((NavigableSet) collection);
            }
            return collection instanceof SortedSet ? Collections.unmodifiableSortedSet((SortedSet) collection) : Collections.unmodifiableSet((Set) collection);
        }

        public Collection<V> wrapCollection(K k, Collection<V> collection) {
            if (collection instanceof NavigableSet) {
                return new AbstractMapBasedMultimap.m(this, k, (NavigableSet) collection, null);
            }
            return collection instanceof SortedSet ? new AbstractMapBasedMultimap.o(this, k, (SortedSet) collection, null) : new AbstractMapBasedMultimap.n(this, k, (Set) collection);
        }

        public CustomSetMultimap(Map<K, Collection<V>> map, k5.p<? extends Set<V>> pVar) {
            super(map);
            this.factory = (k5.p) k5.l.m(pVar);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            this.factory = (k5.p) object;
            Object object2 = objectInputStream.readObject();
            Objects.requireNonNull(object2);
            setMap((Map) object2);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.factory);
            objectOutputStream.writeObject(backingMap());
        }

        public Map<K, Collection<V>> createAsMap() {
            return createMaybeNavigableAsMap();
        }

        public Set<K> createKeySet() {
            return createMaybeNavigableKeySet();
        }
    }

    public static abstract class a<K, V> extends AbstractCollection<Map.Entry<K, V>> {
        public abstract a2<K, V> c();

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return c().containsEntry(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return c().remove(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            c().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return c().size();
        }
    }

    public static class b<K, V> extends d<K> {

        @Weak
        public final a2<K, V> c;

        public class a extends p2<Map.Entry<K, Collection<V>>, b2.a<K>> {

            /* JADX INFO: renamed from: com.google.common.collect.Multimaps$b$a$a, reason: collision with other inner class name */
            public class C0000a extends Multisets.a<K> {
                public final /* synthetic */ Map.Entry a;

                public C0000a(a aVar, Map.Entry entry) {
                    this.a = entry;
                }

                public int getCount() {
                    return ((Collection) this.a.getValue()).size();
                }

                public K getElement() {
                    return (K) this.a.getKey();
                }
            }

            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public b2.a<K> a(Map.Entry<K, Collection<V>> entry) {
                return new C0000a(this, entry);
            }

            public a(b bVar, Iterator it) {
                super(it);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.c.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.c.containsKey(obj);
        }

        public int count(Object obj) {
            Collection collection = (Collection) Maps.n(this.c.asMap(), obj);
            if (collection == null) {
                return 0;
            }
            return collection.size();
        }

        public int distinctElements() {
            return this.c.asMap().size();
        }

        public Iterator<K> elementIterator() {
            throw new AssertionError("should never be called");
        }

        public Set<K> elementSet() {
            return this.c.keySet();
        }

        public Iterator<b2.a<K>> entryIterator() {
            return new a(this, this.c.asMap().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return Maps.h(this.c.entries().iterator());
        }

        public int remove(Object obj, int i) {
            j1.b(i, "occurrences");
            if (i == 0) {
                return count(obj);
            }
            Collection collection = (Collection) Maps.n(this.c.asMap(), obj);
            if (collection == null) {
                return 0;
            }
            int size = collection.size();
            if (i >= size) {
                collection.clear();
            } else {
                Iterator it = collection.iterator();
                for (int i2 = 0; i2 < i; i2++) {
                    it.next();
                    it.remove();
                }
            }
            return size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.c.size();
        }

        public b(a2<K, V> a2Var) {
            this.c = a2Var;
        }
    }

    public static boolean a(a2<?, ?> a2Var, Object obj) {
        if (obj == a2Var) {
            return true;
        }
        if (obj instanceof a2) {
            return a2Var.asMap().equals(((a2) obj).asMap());
        }
        return false;
    }

    public static <K, V> z1<K, V> b(Map<K, Collection<V>> map, k5.p<? extends List<V>> pVar) {
        return new CustomListMultimap(map, pVar);
    }

    public static <K, V> k2<K, V> c(Map<K, Collection<V>> map, k5.p<? extends Set<V>> pVar) {
        return new CustomSetMultimap(map, pVar);
    }
}
