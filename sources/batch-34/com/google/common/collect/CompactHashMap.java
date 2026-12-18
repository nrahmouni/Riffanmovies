package com.google.common.collect;

import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
class CompactHashMap<K, V> extends AbstractMap<K, V> implements Serializable {
    public static final double HASH_FLOODING_FPP = 0.001d;
    public static final Object g = new Object();
    public transient Object a;
    public transient int b;
    public transient int c;
    public transient Set<K> d;
    public transient Set<Map.Entry<K, V>> e;
    public transient int[] entries;
    public transient Collection<V> f;
    public transient Object[] keys;
    public transient Object[] values;

    public class a extends CompactHashMap<K, V>.e<K> {
        public a() {
            super(CompactHashMap.this, null);
        }

        @Override // com.google.common.collect.CompactHashMap.e
        public K b(int i) {
            return (K) CompactHashMap.this.e(i);
        }
    }

    public class b extends CompactHashMap<K, V>.e<Map.Entry<K, V>> {
        public b() {
            super(CompactHashMap.this, null);
        }

        @Override // com.google.common.collect.CompactHashMap.e
        /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
        public Map.Entry<K, V> b(int i) {
            return new g(i);
        }
    }

    public class c extends CompactHashMap<K, V>.e<V> {
        public c() {
            super(CompactHashMap.this, null);
        }

        @Override // com.google.common.collect.CompactHashMap.e
        public V b(int i) {
            return (V) CompactHashMap.this.q(i);
        }
    }

    public class d extends AbstractSet<Map.Entry<K, V>> {
        public d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map<K, V> mapDelegateOrNull = CompactHashMap.this.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return mapDelegateOrNull.entrySet().contains(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int iD = CompactHashMap.this.d(entry.getKey());
            return iD != -1 && k5.i.a(CompactHashMap.this.q(iD), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return CompactHashMap.this.entrySetIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map<K, V> mapDelegateOrNull = CompactHashMap.this.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return mapDelegateOrNull.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (CompactHashMap.this.needsAllocArrays()) {
                return false;
            }
            int iB = CompactHashMap.this.b();
            int iF = l1.f(entry.getKey(), entry.getValue(), iB, CompactHashMap.this.i(), CompactHashMap.this.g(), CompactHashMap.this.h(), CompactHashMap.this.j());
            if (iF == -1) {
                return false;
            }
            CompactHashMap.this.moveLastEntry(iF, iB);
            CompactHashMap.access$1210(CompactHashMap.this);
            CompactHashMap.this.incrementModCount();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return CompactHashMap.this.size();
        }
    }

    public abstract class e<T> implements Iterator<T> {
        public int a;
        public int b;
        public int c;

        public e() {
            this.a = CompactHashMap.this.b;
            this.b = CompactHashMap.this.firstEntryIndex();
            this.c = -1;
        }

        public abstract T b(int i);

        public final void a() {
            if (CompactHashMap.this.b != this.a) {
                throw new ConcurrentModificationException();
            }
        }

        public void c() {
            this.a += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b >= 0;
        }

        @Override // java.util.Iterator
        public T next() {
            a();
            if (hasNext()) {
                int i = this.b;
                this.c = i;
                T tB = b(i);
                this.b = CompactHashMap.this.getSuccessor(this.b);
                return tB;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            boolean z;
            a();
            if (this.c >= 0) {
                z = true;
            } else {
                z = false;
            }
            j1.e(z);
            c();
            CompactHashMap compactHashMap = CompactHashMap.this;
            compactHashMap.remove(compactHashMap.e(this.c));
            this.b = CompactHashMap.this.adjustAfterRemove(this.b, this.c);
            this.c = -1;
        }

        public /* synthetic */ e(CompactHashMap compactHashMap, a aVar) {
            this();
        }
    }

    public class f extends AbstractSet<K> {
        public f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return CompactHashMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return CompactHashMap.this.keySetIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map<K, V> mapDelegateOrNull = CompactHashMap.this.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return mapDelegateOrNull.keySet().remove(obj);
            }
            return CompactHashMap.this.f(obj) != CompactHashMap.g;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return CompactHashMap.this.size();
        }
    }

    public final class g extends com.google.common.collect.b<K, V> {
        public final K a;
        public int b;

        public g(int i) {
            this.a = (K) CompactHashMap.this.e(i);
            this.b = i;
        }

        public final void a() {
            int i = this.b;
            if (i == -1 || i >= CompactHashMap.this.size() || !k5.i.a(this.a, CompactHashMap.this.e(this.b))) {
                this.b = CompactHashMap.this.d(this.a);
            }
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            Map<K, V> mapDelegateOrNull = CompactHashMap.this.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return (V) c2.a(mapDelegateOrNull.get(this.a));
            }
            a();
            int i = this.b;
            return i == -1 ? (V) c2.b() : (V) CompactHashMap.this.q(i);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            Map<K, V> mapDelegateOrNull = CompactHashMap.this.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return (V) c2.a(mapDelegateOrNull.put(this.a, v));
            }
            a();
            int i = this.b;
            if (i == -1) {
                CompactHashMap.this.put(this.a, v);
                return (V) c2.b();
            }
            V v2 = (V) CompactHashMap.this.q(i);
            CompactHashMap.this.p(this.b, v);
            return v2;
        }
    }

    public class h extends AbstractCollection<V> {
        public h() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return CompactHashMap.this.valuesIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return CompactHashMap.this.size();
        }
    }

    public CompactHashMap() {
        init(3);
    }

    public void accessEntry(int i) {
    }

    public int adjustAfterRemove(int i, int i2) {
        return i - 1;
    }

    public void init(int i) {
        k5.l.e(i >= 0, "Expected size must be >= 0");
        this.b = Ints.f(i, 1, 1073741823);
    }

    public void insertEntry(int i, K k, V v, int i2, int i3) {
        m(i, l1.d(i2, 0, i3));
        o(i, k);
        p(i, v);
    }

    public static /* synthetic */ int access$1210(CompactHashMap compactHashMap) {
        int i = compactHashMap.c;
        compactHashMap.c = i - 1;
        return i;
    }

    public static <K, V> CompactHashMap<K, V> create() {
        return new CompactHashMap<>();
    }

    public static <K, V> CompactHashMap<K, V> createWithExpectedSize(int i) {
        return new CompactHashMap<>(i);
    }

    public final int b() {
        return (1 << (this.b & 31)) - 1;
    }

    public Set<Map.Entry<K, V>> createEntrySet() {
        return new d();
    }

    public Map<K, V> createHashFloodingResistantDelegate(int i) {
        return new LinkedHashMap(i, 1.0f);
    }

    public Set<K> createKeySet() {
        return new f();
    }

    public Collection<V> createValues() {
        return new h();
    }

    public Map<K, V> delegateOrNull() {
        Object obj = this.a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.e;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<K, V>> setCreateEntrySet = createEntrySet();
        this.e = setCreateEntrySet;
        return setCreateEntrySet;
    }

    public final int[] g() {
        int[] iArr = this.entries;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public int getSuccessor(int i) {
        int i2 = i + 1;
        if (i2 < this.c) {
            return i2;
        }
        return -1;
    }

    public final Object[] h() {
        Object[] objArr = this.keys;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object i() {
        Object obj = this.a;
        Objects.requireNonNull(obj);
        return obj;
    }

    public void incrementModCount() {
        this.b += 32;
    }

    public final Object[] j() {
        Object[] objArr = this.values;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.d;
        if (set != null) {
            return set;
        }
        Set<K> setCreateKeySet = createKeySet();
        this.d = setCreateKeySet;
        return setCreateKeySet;
    }

    public boolean needsAllocArrays() {
        return this.a == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionCreateValues = createValues();
        this.f = collectionCreateValues;
        return collectionCreateValues;
    }

    public CompactHashMap(int i) {
        init(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i >= 0) {
            init(i);
            for (int i2 = 0; i2 < i; i2++) {
                put(objectInputStream.readObject(), objectInputStream.readObject());
            }
            return;
        }
        throw new InvalidObjectException("Invalid size: " + i);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<Map.Entry<K, V>> itEntrySetIterator = entrySetIterator();
        while (itEntrySetIterator.hasNext()) {
            Map.Entry<K, V> next = itEntrySetIterator.next();
            objectOutputStream.writeObject(next.getKey());
            objectOutputStream.writeObject(next.getValue());
        }
    }

    public final int a(int i) {
        return g()[i];
    }

    public int allocArrays() {
        k5.l.s(needsAllocArrays(), "Arrays already allocated");
        int i = this.b;
        int iJ = l1.j(i);
        this.a = l1.a(iJ);
        n(iJ - 1);
        this.entries = new int[i];
        this.keys = new Object[i];
        this.values = new Object[i];
        return i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        incrementModCount();
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            this.b = Ints.f(size(), 3, 1073741823);
            mapDelegateOrNull.clear();
            this.a = null;
            this.c = 0;
            return;
        }
        Arrays.fill(h(), 0, this.c, (Object) null);
        Arrays.fill(j(), 0, this.c, (Object) null);
        l1.g(i());
        Arrays.fill(g(), 0, this.c, 0);
        this.c = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.containsKey(obj);
        }
        if (d(obj) != -1) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.containsValue(obj);
        }
        for (int i = 0; i < this.c; i++) {
            if (k5.i.a(obj, q(i))) {
                return true;
            }
        }
        return false;
    }

    public Map<K, V> convertToHashFloodingResistantImplementation() {
        Map<K, V> mapCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(b() + 1);
        int iFirstEntryIndex = firstEntryIndex();
        while (iFirstEntryIndex >= 0) {
            mapCreateHashFloodingResistantDelegate.put(e(iFirstEntryIndex), q(iFirstEntryIndex));
            iFirstEntryIndex = getSuccessor(iFirstEntryIndex);
        }
        this.a = mapCreateHashFloodingResistantDelegate;
        this.entries = null;
        this.keys = null;
        this.values = null;
        incrementModCount();
        return mapCreateHashFloodingResistantDelegate;
    }

    public final int d(Object obj) {
        if (needsAllocArrays()) {
            return -1;
        }
        int iC = v1.c(obj);
        int iB = b();
        int iH = l1.h(i(), iC & iB);
        if (iH == 0) {
            return -1;
        }
        int iB2 = l1.b(iC, iB);
        do {
            int i = iH - 1;
            int iA = a(i);
            if (l1.b(iA, iB) == iB2 && k5.i.a(obj, e(i))) {
                return i;
            }
            iH = l1.c(iA, iB);
        } while (iH != 0);
        return -1;
    }

    public final K e(int i) {
        return (K) h()[i];
    }

    public Iterator<Map.Entry<K, V>> entrySetIterator() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.entrySet().iterator();
        }
        return new b();
    }

    public final Object f(Object obj) {
        if (needsAllocArrays()) {
            return g;
        }
        int iB = b();
        int iF = l1.f(obj, null, iB, i(), g(), h(), null);
        if (iF == -1) {
            return g;
        }
        V vQ = q(iF);
        moveLastEntry(iF, iB);
        this.c--;
        incrementModCount();
        return vQ;
    }

    public int firstEntryIndex() {
        if (isEmpty()) {
            return -1;
        }
        return 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.get(obj);
        }
        int iD = d(obj);
        if (iD == -1) {
            return null;
        }
        accessEntry(iD);
        return q(iD);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    public final void k(int i) {
        int iMin;
        int length = g().length;
        if (i > length && (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            resizeEntries(iMin);
        }
    }

    public Iterator<K> keySetIterator() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.keySet().iterator();
        }
        return new a();
    }

    public final int l(int i, int i2, int i3, int i4) {
        Object objA = l1.a(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            l1.i(objA, i3 & i5, i4 + 1);
        }
        Object objI = i();
        int[] iArrG = g();
        for (int i6 = 0; i6 <= i; i6++) {
            int iH = l1.h(objI, i6);
            while (iH != 0) {
                int i7 = iH - 1;
                int i9 = iArrG[i7];
                int iB = l1.b(i9, i) | i6;
                int i10 = iB & i5;
                int iH2 = l1.h(objA, i10);
                l1.i(objA, i10, iH);
                iArrG[i7] = l1.d(iB, iH2, i5);
                iH = l1.c(i9, i);
            }
        }
        this.a = objA;
        n(i5);
        return i5;
    }

    public final void m(int i, int i2) {
        g()[i] = i2;
    }

    public void moveLastEntry(int i, int i2) {
        Object objI = i();
        int[] iArrG = g();
        Object[] objArrH = h();
        Object[] objArrJ = j();
        int size = size() - 1;
        if (i < size) {
            Object obj = objArrH[size];
            objArrH[i] = obj;
            objArrJ[i] = objArrJ[size];
            objArrH[size] = null;
            objArrJ[size] = null;
            iArrG[i] = iArrG[size];
            iArrG[size] = 0;
            int iC = v1.c(obj) & i2;
            int iH = l1.h(objI, iC);
            int i3 = size + 1;
            if (iH == i3) {
                l1.i(objI, iC, i + 1);
                return;
            }
            while (true) {
                int i4 = iH - 1;
                int i5 = iArrG[i4];
                int iC2 = l1.c(i5, i2);
                if (iC2 == i3) {
                    iArrG[i4] = l1.d(i5, i + 1, i2);
                    return;
                }
                iH = iC2;
            }
        } else {
            objArrH[i] = null;
            objArrJ[i] = null;
            iArrG[i] = 0;
        }
    }

    public final void n(int i) {
        this.b = l1.d(this.b, 32 - Integer.numberOfLeadingZeros(i), 31);
    }

    public final void o(int i, K k) {
        h()[i] = k;
    }

    public final void p(int i, V v) {
        j()[i] = v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        int iL;
        int i;
        if (needsAllocArrays()) {
            allocArrays();
        }
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.put(k, v);
        }
        int[] iArrG = g();
        Object[] objArrH = h();
        Object[] objArrJ = j();
        int i2 = this.c;
        int i3 = i2 + 1;
        int iC = v1.c(k);
        int iB = b();
        int i4 = iC & iB;
        int iH = l1.h(i(), i4);
        if (iH == 0) {
            if (i3 > iB) {
                iL = l(iB, l1.e(iB), iC, i2);
                i = iL;
            } else {
                l1.i(i(), i4, i3);
                i = iB;
            }
        } else {
            int iB2 = l1.b(iC, iB);
            int i5 = 0;
            while (true) {
                int i6 = iH - 1;
                int i7 = iArrG[i6];
                if (l1.b(i7, iB) == iB2 && k5.i.a(k, objArrH[i6])) {
                    V v2 = (V) objArrJ[i6];
                    objArrJ[i6] = v;
                    accessEntry(i6);
                    return v2;
                }
                int iC2 = l1.c(i7, iB);
                i5++;
                if (iC2 == 0) {
                    if (i5 >= 9) {
                        return convertToHashFloodingResistantImplementation().put(k, v);
                    }
                    if (i3 > iB) {
                        iL = l(iB, l1.e(iB), iC, i2);
                        i = iL;
                    } else {
                        iArrG[i6] = l1.d(i7, i3, iB);
                        i = iB;
                    }
                } else {
                    iH = iC2;
                }
            }
        }
        k(i3);
        insertEntry(i2, k, v, iC, i);
        this.c = i3;
        incrementModCount();
        return null;
    }

    public final V q(int i) {
        return (V) j()[i];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.remove(obj);
        }
        V v = (V) f(obj);
        if (v == g) {
            return null;
        }
        return v;
    }

    public void resizeEntries(int i) {
        this.entries = Arrays.copyOf(g(), i);
        this.keys = Arrays.copyOf(h(), i);
        this.values = Arrays.copyOf(j(), i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.size();
        }
        return this.c;
    }

    public void trimToSize() {
        if (needsAllocArrays()) {
            return;
        }
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            Map<K, V> mapCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(size());
            mapCreateHashFloodingResistantDelegate.putAll(mapDelegateOrNull);
            this.a = mapCreateHashFloodingResistantDelegate;
            return;
        }
        int i = this.c;
        if (i < g().length) {
            resizeEntries(i);
        }
        int iJ = l1.j(i);
        int iB = b();
        if (iJ < iB) {
            l(iB, iJ, 0, 0);
        }
    }

    public Iterator<V> valuesIterator() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.values().iterator();
        }
        return new c();
    }
}
