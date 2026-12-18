package ih;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: UIntArray.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class m implements Collection<l>, xh.a {
    public final int[] a;

    /* JADX INFO: compiled from: UIntArray.kt */
    public static final class a implements Iterator<l>, xh.a {
        public final int[] a;
        public int b;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public a(int[] iArr) {
            wh.p.g(iArr, "array");
            this.a = iArr;
        }

        public int a() {
            int i = this.b;
            int[] iArr = this.a;
            if (i >= iArr.length) {
                throw new NoSuchElementException(String.valueOf(this.b));
            }
            this.b = i + 1;
            return l.b(iArr[i]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b < this.a.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ l next() {
            return l.a(a());
        }
    }

    public static final /* synthetic */ m e(int[] iArr) {
        return new m(iArr);
    }

    public static int[] g(int[] iArr) {
        wh.p.g(iArr, "storage");
        return iArr;
    }

    public static boolean l(int[] iArr, Object obj) {
        return (obj instanceof m) && wh.p.b(iArr, ((m) obj).u());
    }

    public static int o(int[] iArr) {
        return iArr.length;
    }

    public static int p(int[] iArr) {
        return Arrays.hashCode(iArr);
    }

    public static boolean q(int[] iArr) {
        return iArr.length == 0;
    }

    public static String t(int[] iArr) {
        return "UIntArray(storage=" + Arrays.toString(iArr) + ')';
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(l lVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends l> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return l(this.a, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return p(this.a);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return wh.h.a(this);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        wh.p.g(tArr, "array");
        return (T[]) wh.h.b(this, tArr);
    }

    public String toString() {
        return t(this.a);
    }

    public final /* synthetic */ int[] u() {
        return this.a;
    }

    public static int[] f(int i) {
        return g(new int[i]);
    }

    public static boolean j(int[] iArr, Collection<l> collection) {
        wh.p.g(collection, "elements");
        if (!collection.isEmpty()) {
            for (Object obj : collection) {
                if (!((obj instanceof l) && jh.n.t(iArr, ((l) obj).f()))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final int m(int[] iArr, int i) {
        return l.b(iArr[i]);
    }

    public static Iterator<l> r(int[] iArr) {
        return new a(iArr);
    }

    public static final void s(int[] iArr, int i, int i2) {
        iArr[i] = i2;
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof l) {
            return h(((l) obj).f());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<? extends Object> collection) {
        wh.p.g(collection, "elements");
        return j(this.a, collection);
    }

    public boolean h(int i) {
        return i(this.a, i);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return q(this.a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<l> iterator() {
        return r(this.a);
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: n, reason: from bridge method before code generation */
    public int size() {
        return o(this.a);
    }

    public /* synthetic */ m(int[] iArr) {
        this.a = iArr;
    }

    public static boolean i(int[] iArr, int i) {
        return jh.n.t(iArr, i);
    }
}
