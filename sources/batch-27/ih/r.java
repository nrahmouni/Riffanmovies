package ih;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: UShortArray.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class r implements Collection<q>, xh.a {
    public final short[] a;

    /* JADX INFO: compiled from: UShortArray.kt */
    public static final class a implements Iterator<q>, xh.a {
        public final short[] a;
        public int b;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public a(short[] sArr) {
            wh.p.g(sArr, "array");
            this.a = sArr;
        }

        public short a() {
            int i = this.b;
            short[] sArr = this.a;
            if (i >= sArr.length) {
                throw new NoSuchElementException(String.valueOf(this.b));
            }
            this.b = i + 1;
            return q.b(sArr[i]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b < this.a.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ q next() {
            return q.a(a());
        }
    }

    public static final /* synthetic */ r e(short[] sArr) {
        return new r(sArr);
    }

    public static short[] g(short[] sArr) {
        wh.p.g(sArr, "storage");
        return sArr;
    }

    public static boolean l(short[] sArr, Object obj) {
        return (obj instanceof r) && wh.p.b(sArr, ((r) obj).u());
    }

    public static int o(short[] sArr) {
        return sArr.length;
    }

    public static int p(short[] sArr) {
        return Arrays.hashCode(sArr);
    }

    public static boolean q(short[] sArr) {
        return sArr.length == 0;
    }

    public static String t(short[] sArr) {
        return "UShortArray(storage=" + Arrays.toString(sArr) + ')';
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(q qVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends q> collection) {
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

    public final /* synthetic */ short[] u() {
        return this.a;
    }

    public static short[] f(int i) {
        return g(new short[i]);
    }

    public static boolean j(short[] sArr, Collection<q> collection) {
        wh.p.g(collection, "elements");
        if (!collection.isEmpty()) {
            for (Object obj : collection) {
                if (!((obj instanceof q) && jh.n.w(sArr, ((q) obj).f()))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final short m(short[] sArr, int i) {
        return q.b(sArr[i]);
    }

    public static Iterator<q> r(short[] sArr) {
        return new a(sArr);
    }

    public static final void s(short[] sArr, int i, short s) {
        sArr[i] = s;
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof q) {
            return h(((q) obj).f());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<? extends Object> collection) {
        wh.p.g(collection, "elements");
        return j(this.a, collection);
    }

    public boolean h(short s) {
        return i(this.a, s);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return q(this.a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<q> iterator() {
        return r(this.a);
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: n, reason: from bridge method before code generation */
    public int size() {
        return o(this.a);
    }

    public /* synthetic */ r(short[] sArr) {
        this.a = sArr;
    }

    public static boolean i(short[] sArr, short s) {
        return jh.n.w(sArr, s);
    }
}
