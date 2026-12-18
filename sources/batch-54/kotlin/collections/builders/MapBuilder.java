package kotlin.collections.builders;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: MapBuilder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class MapBuilder<K, V> implements Map<K, V>, Serializable, xh.d {
    public static final a Companion = new a(null);
    public static final MapBuilder a;
    private kotlin.collections.builders.a<K, V> entriesView;
    private int[] hashArray;
    private int hashShift;
    private boolean isReadOnly;
    private K[] keysArray;
    private kotlin.collections.builders.b<K> keysView;
    private int length;
    private int maxProbeDistance;
    private int modCount;
    private int[] presenceArray;
    private int size;
    private V[] valuesArray;
    private kotlin.collections.builders.c<V> valuesView;

    /* JADX INFO: compiled from: MapBuilder.kt */
    public static final class b<K, V> extends d<K, V> implements Iterator<Map.Entry<K, V>>, xh.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(MapBuilder<K, V> mapBuilder) {
            super(mapBuilder);
            p.g(mapBuilder, "map");
        }

        public final void j(StringBuilder sb) {
            p.g(sb, "sb");
            if (b() >= ((MapBuilder) e()).length) {
                throw new NoSuchElementException();
            }
            int iB = b();
            g(iB + 1);
            h(iB);
            Object obj = ((MapBuilder) e()).keysArray[d()];
            if (obj == e()) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = ((MapBuilder) e()).valuesArray;
            p.d(objArr);
            Object obj2 = objArr[d()];
            if (obj2 == e()) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            f();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
        public c<K, V> next() {
            a();
            if (b() < ((MapBuilder) e()).length) {
                int iB = b();
                g(iB + 1);
                h(iB);
                c<K, V> cVar = new c<>(e(), d());
                f();
                return cVar;
            }
            throw new NoSuchElementException();
        }

        public final int k() {
            int iHashCode;
            if (b() < ((MapBuilder) e()).length) {
                int iB = b();
                g(iB + 1);
                h(iB);
                Object obj = ((MapBuilder) e()).keysArray[d()];
                int iHashCode2 = 0;
                if (obj != null) {
                    iHashCode = obj.hashCode();
                } else {
                    iHashCode = 0;
                }
                Object[] objArr = ((MapBuilder) e()).valuesArray;
                p.d(objArr);
                Object obj2 = objArr[d()];
                if (obj2 != null) {
                    iHashCode2 = obj2.hashCode();
                }
                int i = iHashCode ^ iHashCode2;
                f();
                return i;
            }
            throw new NoSuchElementException();
        }
    }

    /* JADX INFO: compiled from: MapBuilder.kt */
    public static final class c<K, V> implements Map.Entry<K, V>, xh.a {
        public final MapBuilder<K, V> a;
        public final int b;
        public final int c;

        public c(MapBuilder<K, V> mapBuilder, int i) {
            p.g(mapBuilder, "map");
            this.a = mapBuilder;
            this.b = i;
            this.c = ((MapBuilder) mapBuilder).modCount;
        }

        public final void a() {
            if (((MapBuilder) this.a).modCount != this.c) {
                throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
            }
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                if (p.b(entry.getKey(), getKey()) && p.b(entry.getValue(), getValue())) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(getKey());
            sb.append('=');
            sb.append(getValue());
            return sb.toString();
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            a();
            return (K) ((MapBuilder) this.a).keysArray[this.b];
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            a();
            Object[] objArr = ((MapBuilder) this.a).valuesArray;
            p.d(objArr);
            return (V) objArr[this.b];
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            int iHashCode;
            K key = getKey();
            int iHashCode2 = 0;
            if (key != null) {
                iHashCode = key.hashCode();
            } else {
                iHashCode = 0;
            }
            V value = getValue();
            if (value != null) {
                iHashCode2 = value.hashCode();
            }
            return iHashCode ^ iHashCode2;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            a();
            this.a.checkIsMutable$kotlin_stdlib();
            Object[] objArrA = this.a.a();
            int i = this.b;
            V v2 = (V) objArrA[i];
            objArrA[i] = v;
            return v2;
        }
    }

    /* JADX INFO: compiled from: MapBuilder.kt */
    public static class d<K, V> {
        public final MapBuilder<K, V> a;
        public int b;
        public int c;
        public int d;

        public d(MapBuilder<K, V> mapBuilder) {
            p.g(mapBuilder, "map");
            this.a = mapBuilder;
            this.c = -1;
            this.d = ((MapBuilder) mapBuilder).modCount;
            f();
        }

        public final void a() {
            if (((MapBuilder) this.a).modCount != this.d) {
                throw new ConcurrentModificationException();
            }
        }

        public final int b() {
            return this.b;
        }

        public final int d() {
            return this.c;
        }

        public final MapBuilder<K, V> e() {
            return this.a;
        }

        public final void f() {
            while (this.b < ((MapBuilder) this.a).length) {
                int[] iArr = ((MapBuilder) this.a).presenceArray;
                int i = this.b;
                if (iArr[i] >= 0) {
                    return;
                } else {
                    this.b = i + 1;
                }
            }
        }

        public final void g(int i) {
            this.b = i;
        }

        public final void h(int i) {
            this.c = i;
        }

        public final boolean hasNext() {
            return this.b < ((MapBuilder) this.a).length;
        }

        public final void remove() {
            boolean z;
            a();
            if (this.c != -1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.a.checkIsMutable$kotlin_stdlib();
                this.a.p(this.c);
                this.c = -1;
                this.d = ((MapBuilder) this.a).modCount;
                return;
            }
            throw new IllegalStateException("Call next() before removing element from the iterator.".toString());
        }
    }

    /* JADX INFO: compiled from: MapBuilder.kt */
    public static final class e<K, V> extends d<K, V> implements Iterator<K>, xh.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(MapBuilder<K, V> mapBuilder) {
            super(mapBuilder);
            p.g(mapBuilder, "map");
        }

        @Override // java.util.Iterator
        public K next() {
            a();
            if (b() < ((MapBuilder) e()).length) {
                int iB = b();
                g(iB + 1);
                h(iB);
                K k = (K) ((MapBuilder) e()).keysArray[d()];
                f();
                return k;
            }
            throw new NoSuchElementException();
        }
    }

    /* JADX INFO: compiled from: MapBuilder.kt */
    public static final class f<K, V> extends d<K, V> implements Iterator<V>, xh.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(MapBuilder<K, V> mapBuilder) {
            super(mapBuilder);
            p.g(mapBuilder, "map");
        }

        @Override // java.util.Iterator
        public V next() {
            a();
            if (b() < ((MapBuilder) e()).length) {
                int iB = b();
                g(iB + 1);
                h(iB);
                Object[] objArr = ((MapBuilder) e()).valuesArray;
                p.d(objArr);
                V v = (V) objArr[d()];
                f();
                return v;
            }
            throw new NoSuchElementException();
        }
    }

    public MapBuilder(K[] kArr, V[] vArr, int[] iArr, int[] iArr2, int i, int i2) {
        this.keysArray = kArr;
        this.valuesArray = vArr;
        this.presenceArray = iArr;
        this.hashArray = iArr2;
        this.maxProbeDistance = i;
        this.length = i2;
        this.hashShift = Companion.d(i());
    }

    /* JADX INFO: compiled from: MapBuilder.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(i iVar) {
            this();
        }

        public final int c(int i) {
            return Integer.highestOneBit(ci.i.b(i, 1) * 3);
        }

        public final int d(int i) {
            return Integer.numberOfLeadingZeros(i) + 1;
        }
    }

    static {
        MapBuilder mapBuilder = new MapBuilder(0);
        mapBuilder.isReadOnly = true;
        a = mapBuilder;
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.isReadOnly) {
            return new SerializedMap(this);
        }
        throw new NotSerializableException("The map cannot be serialized while it is being built.");
    }

    public final V[] a() {
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            return vArr;
        }
        V[] vArr2 = (V[]) kh.b.a(getCapacity$kotlin_stdlib());
        this.valuesArray = vArr2;
        return vArr2;
    }

    public final void b(boolean z) {
        int i;
        V[] vArr = this.valuesArray;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.length;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.presenceArray;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                K[] kArr = this.keysArray;
                kArr[i3] = kArr[i2];
                if (vArr != null) {
                    vArr[i3] = vArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.hashArray[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        kh.b.d(this.keysArray, i3, i);
        if (vArr != null) {
            kh.b.d(vArr, i3, this.length);
        }
        this.length = i3;
    }

    public final void checkIsMutable$kotlin_stdlib() {
        if (this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }

    public final boolean containsAllEntries$kotlin_stdlib(Collection<?> collection) {
        p.g(collection, "m");
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!containsEntry$kotlin_stdlib((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean containsEntry$kotlin_stdlib(Map.Entry<? extends K, ? extends V> entry) {
        p.g(entry, "entry");
        int iG = g(entry.getKey());
        if (iG < 0) {
            return false;
        }
        V[] vArr = this.valuesArray;
        p.d(vArr);
        return p.b(vArr[iG], entry.getValue());
    }

    public final void e(int i) {
        if (i < 0) {
            throw new OutOfMemoryError();
        }
        if (i > getCapacity$kotlin_stdlib()) {
            int iE = jh.d.Companion.e(getCapacity$kotlin_stdlib(), i);
            this.keysArray = (K[]) kh.b.b(this.keysArray, iE);
            V[] vArr = this.valuesArray;
            this.valuesArray = vArr != null ? (V[]) kh.b.b(vArr, iE) : null;
            int[] iArrCopyOf = Arrays.copyOf(this.presenceArray, iE);
            p.f(iArrCopyOf, "copyOf(...)");
            this.presenceArray = iArrCopyOf;
            int iC = Companion.c(iE);
            if (iC > i()) {
                o(iC);
            }
        }
    }

    public final b<K, V> entriesIterator$kotlin_stdlib() {
        return new b<>(this);
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof Map) && d((Map) obj));
    }

    public final int getCapacity$kotlin_stdlib() {
        return this.keysArray.length;
    }

    public Set<Map.Entry<K, V>> getEntries() {
        kotlin.collections.builders.a<K, V> aVar = this.entriesView;
        if (aVar != null) {
            return aVar;
        }
        kotlin.collections.builders.a<K, V> aVar2 = new kotlin.collections.builders.a<>(this);
        this.entriesView = aVar2;
        return aVar2;
    }

    public Set<K> getKeys() {
        kotlin.collections.builders.b<K> bVar = this.keysView;
        if (bVar != null) {
            return bVar;
        }
        kotlin.collections.builders.b<K> bVar2 = new kotlin.collections.builders.b<>(this);
        this.keysView = bVar2;
        return bVar2;
    }

    public int getSize() {
        return this.size;
    }

    public Collection<V> getValues() {
        kotlin.collections.builders.c<V> cVar = this.valuesView;
        if (cVar != null) {
            return cVar;
        }
        kotlin.collections.builders.c<V> cVar2 = new kotlin.collections.builders.c<>(this);
        this.valuesView = cVar2;
        return cVar2;
    }

    public final int h(V v) {
        int i = this.length;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.presenceArray[i] >= 0) {
                V[] vArr = this.valuesArray;
                p.d(vArr);
                if (p.b(vArr[i], v)) {
                    return i;
                }
            }
        }
    }

    public final int i() {
        return this.hashArray.length;
    }

    public final boolean isReadOnly$kotlin_stdlib() {
        return this.isReadOnly;
    }

    public final int j(K k) {
        return ((k != null ? k.hashCode() : 0) * (-1640531527)) >>> this.hashShift;
    }

    public final e<K, V> keysIterator$kotlin_stdlib() {
        return new e<>(this);
    }

    public final boolean m(int i) {
        int iJ = j(this.keysArray[i]);
        int i2 = this.maxProbeDistance;
        while (true) {
            int[] iArr = this.hashArray;
            if (iArr[iJ] == 0) {
                iArr[iJ] = i + 1;
                this.presenceArray[i] = iJ;
                return true;
            }
            i2--;
            if (i2 < 0) {
                return false;
            }
            iJ = iJ == 0 ? i() - 1 : iJ - 1;
        }
    }

    public final void n() {
        this.modCount++;
    }

    public final void p(int i) {
        kh.b.c(this.keysArray, i);
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            kh.b.c(vArr, i);
        }
        q(this.presenceArray[i]);
        this.presenceArray[i] = -1;
        this.size = size() - 1;
        n();
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        p.g(map, "from");
        checkIsMutable$kotlin_stdlib();
        k(map.entrySet());
    }

    public final void q(int i) {
        int iD = ci.i.d(this.maxProbeDistance * 2, i() / 2);
        int i2 = 0;
        int i3 = i;
        do {
            i = i == 0 ? i() - 1 : i - 1;
            i2++;
            if (i2 > this.maxProbeDistance) {
                this.hashArray[i3] = 0;
                return;
            }
            int[] iArr = this.hashArray;
            int i4 = iArr[i];
            if (i4 == 0) {
                iArr[i3] = 0;
                return;
            }
            if (i4 < 0) {
                iArr[i3] = -1;
            } else {
                int i5 = i4 - 1;
                if (((j(this.keysArray[i5]) - i) & (i() - 1)) >= i2) {
                    this.hashArray[i3] = i4;
                    this.presenceArray[i5] = i3;
                }
                iD--;
            }
            i3 = i;
            i2 = 0;
            iD--;
        } while (iD >= 0);
        this.hashArray[i3] = -1;
    }

    public final boolean removeEntry$kotlin_stdlib(Map.Entry<? extends K, ? extends V> entry) {
        p.g(entry, "entry");
        checkIsMutable$kotlin_stdlib();
        int iG = g(entry.getKey());
        if (iG < 0) {
            return false;
        }
        V[] vArr = this.valuesArray;
        p.d(vArr);
        if (!p.b(vArr[iG], entry.getValue())) {
            return false;
        }
        p(iG);
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((size() * 3) + 2);
        sb.append("{");
        b<K, V> bVarEntriesIterator$kotlin_stdlib = entriesIterator$kotlin_stdlib();
        int i = 0;
        while (bVarEntriesIterator$kotlin_stdlib.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            bVarEntriesIterator$kotlin_stdlib.j(sb);
            i++;
        }
        sb.append("}");
        String string = sb.toString();
        p.f(string, "toString(...)");
        return string;
    }

    public final f<K, V> valuesIterator$kotlin_stdlib() {
        return new f<>(this);
    }

    public final int addKey$kotlin_stdlib(K k) {
        checkIsMutable$kotlin_stdlib();
        while (true) {
            int iJ = j(k);
            int iD = ci.i.d(this.maxProbeDistance * 2, i() / 2);
            int i = 0;
            while (true) {
                int i2 = this.hashArray[iJ];
                if (i2 <= 0) {
                    if (this.length >= getCapacity$kotlin_stdlib()) {
                        f(1);
                        break;
                    }
                    int i3 = this.length;
                    int i4 = i3 + 1;
                    this.length = i4;
                    this.keysArray[i3] = k;
                    this.presenceArray[i3] = iJ;
                    this.hashArray[iJ] = i4;
                    this.size = size() + 1;
                    n();
                    if (i > this.maxProbeDistance) {
                        this.maxProbeDistance = i;
                    }
                    return i3;
                }
                if (p.b(this.keysArray[i2 - 1], k)) {
                    return -i2;
                }
                i++;
                if (i > iD) {
                    o(i() * 2);
                    break;
                }
                int i5 = iJ - 1;
                if (iJ == 0) {
                    iJ = i() - 1;
                } else {
                    iJ = i5;
                }
            }
        }
    }

    public final Map<K, V> build() {
        checkIsMutable$kotlin_stdlib();
        this.isReadOnly = true;
        if (size() > 0) {
            return this;
        }
        MapBuilder mapBuilder = a;
        p.e(mapBuilder, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return mapBuilder;
    }

    @Override // java.util.Map
    public void clear() {
        checkIsMutable$kotlin_stdlib();
        int i = this.length - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.presenceArray;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.hashArray[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        kh.b.d(this.keysArray, 0, this.length);
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            kh.b.d(vArr, 0, this.length);
        }
        this.size = 0;
        this.length = 0;
        n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        if (g(obj) >= 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        if (h(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean d(Map<?, ?> map) {
        if (size() == map.size() && containsAllEntries$kotlin_stdlib(map.entrySet())) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return getEntries();
    }

    public final void f(int i) {
        if (r(i)) {
            b(true);
        } else {
            e(this.length + i);
        }
    }

    public final int g(K k) {
        int iJ = j(k);
        int i = this.maxProbeDistance;
        while (true) {
            int i2 = this.hashArray[iJ];
            if (i2 == 0) {
                return -1;
            }
            if (i2 > 0) {
                int i3 = i2 - 1;
                if (p.b(this.keysArray[i3], k)) {
                    return i3;
                }
            }
            i--;
            if (i < 0) {
                return -1;
            }
            int i4 = iJ - 1;
            if (iJ == 0) {
                iJ = i() - 1;
            } else {
                iJ = i4;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public V get(Object obj) {
        int iG = g(obj);
        if (iG < 0) {
            return null;
        }
        V[] vArr = this.valuesArray;
        p.d(vArr);
        return vArr[iG];
    }

    @Override // java.util.Map
    public int hashCode() {
        b<K, V> bVarEntriesIterator$kotlin_stdlib = entriesIterator$kotlin_stdlib();
        int iK = 0;
        while (bVarEntriesIterator$kotlin_stdlib.hasNext()) {
            iK += bVarEntriesIterator$kotlin_stdlib.k();
        }
        return iK;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    public final boolean k(Collection<? extends Map.Entry<? extends K, ? extends V>> collection) {
        boolean z = false;
        if (collection.isEmpty()) {
            return false;
        }
        f(collection.size());
        Iterator<? extends Map.Entry<? extends K, ? extends V>> it = collection.iterator();
        while (it.hasNext()) {
            if (l(it.next())) {
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return getKeys();
    }

    public final boolean l(Map.Entry<? extends K, ? extends V> entry) {
        int iAddKey$kotlin_stdlib = addKey$kotlin_stdlib(entry.getKey());
        V[] vArrA = a();
        if (iAddKey$kotlin_stdlib >= 0) {
            vArrA[iAddKey$kotlin_stdlib] = entry.getValue();
            return true;
        }
        int i = (-iAddKey$kotlin_stdlib) - 1;
        if (!p.b(entry.getValue(), vArrA[i])) {
            vArrA[i] = entry.getValue();
            return true;
        }
        return false;
    }

    public final void o(int i) {
        n();
        int i2 = 0;
        if (this.length > size()) {
            b(false);
        }
        this.hashArray = new int[i];
        this.hashShift = Companion.d(i);
        while (i2 < this.length) {
            int i3 = i2 + 1;
            if (m(i2)) {
                i2 = i3;
            } else {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
        }
    }

    @Override // java.util.Map
    public V put(K k, V v) {
        checkIsMutable$kotlin_stdlib();
        int iAddKey$kotlin_stdlib = addKey$kotlin_stdlib(k);
        V[] vArrA = a();
        if (iAddKey$kotlin_stdlib < 0) {
            int i = (-iAddKey$kotlin_stdlib) - 1;
            V v2 = vArrA[i];
            vArrA[i] = v;
            return v2;
        }
        vArrA[iAddKey$kotlin_stdlib] = v;
        return null;
    }

    public final boolean r(int i) {
        int capacity$kotlin_stdlib = getCapacity$kotlin_stdlib();
        int i2 = this.length;
        int i3 = capacity$kotlin_stdlib - i2;
        int size = i2 - size();
        if (i3 < i && i3 + size >= i && size >= getCapacity$kotlin_stdlib() / 4) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public V remove(Object obj) {
        checkIsMutable$kotlin_stdlib();
        int iG = g(obj);
        if (iG < 0) {
            return null;
        }
        V[] vArr = this.valuesArray;
        p.d(vArr);
        V v = vArr[iG];
        p(iG);
        return v;
    }

    public final boolean removeKey$kotlin_stdlib(K k) {
        checkIsMutable$kotlin_stdlib();
        int iG = g(k);
        if (iG < 0) {
            return false;
        }
        p(iG);
        return true;
    }

    public final boolean removeValue$kotlin_stdlib(V v) {
        checkIsMutable$kotlin_stdlib();
        int iH = h(v);
        if (iH < 0) {
            return false;
        }
        p(iH);
        return true;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return getValues();
    }

    public MapBuilder() {
        this(8);
    }

    public MapBuilder(int i) {
        this(kh.b.a(i), null, new int[i], new int[Companion.c(i)], 2, 0);
    }
}
