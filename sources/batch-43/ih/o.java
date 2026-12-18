package ih;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ULongArray.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class o implements Collection<n>, xh.a {
    public final long[] a;

    /* JADX INFO: compiled from: ULongArray.kt */
    public static final class a implements Iterator<n>, xh.a {
        public final long[] a;
        public int b;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public a(long[] jArr) {
            wh.p.g(jArr, "array");
            this.a = jArr;
        }

        public long a() {
            int i = this.b;
            long[] jArr = this.a;
            if (i >= jArr.length) {
                throw new NoSuchElementException(String.valueOf(this.b));
            }
            this.b = i + 1;
            return n.b(jArr[i]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b < this.a.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ n next() {
            return n.a(a());
        }
    }

    public static final /* synthetic */ o e(long[] jArr) {
        return new o(jArr);
    }

    public static long[] g(long[] jArr) {
        wh.p.g(jArr, "storage");
        return jArr;
    }

    public static boolean l(long[] jArr, Object obj) {
        return (obj instanceof o) && wh.p.b(jArr, ((o) obj).u());
    }

    public static int o(long[] jArr) {
        return jArr.length;
    }

    public static int p(long[] jArr) {
        return Arrays.hashCode(jArr);
    }

    public static boolean q(long[] jArr) {
        return jArr.length == 0;
    }

    public static String t(long[] jArr) {
        return "ULongArray(storage=" + Arrays.toString(jArr) + ')';
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(n nVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends n> collection) {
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

    public final /* synthetic */ long[] u() {
        return this.a;
    }

    public static long[] f(int i) {
        return g(new long[i]);
    }

    public static boolean j(long[] jArr, Collection<n> collection) {
        wh.p.g(collection, "elements");
        if (!collection.isEmpty()) {
            for (Object obj : collection) {
                if (!((obj instanceof n) && jh.n.u(jArr, ((n) obj).f()))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final long m(long[] jArr, int i) {
        return n.b(jArr[i]);
    }

    public static Iterator<n> r(long[] jArr) {
        return new a(jArr);
    }

    public static final void s(long[] jArr, int i, long j) {
        jArr[i] = j;
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof n) {
            return h(((n) obj).f());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<? extends Object> collection) {
        wh.p.g(collection, "elements");
        return j(this.a, collection);
    }

    public boolean h(long j) {
        return i(this.a, j);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return q(this.a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<n> iterator() {
        return r(this.a);
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: n, reason: from bridge method before code generation */
    public int size() {
        return o(this.a);
    }

    public /* synthetic */ o(long[] jArr) {
        this.a = jArr;
    }

    public static boolean i(long[] jArr, long j) {
        return jh.n.u(jArr, j);
    }
}
