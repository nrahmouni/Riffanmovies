package ih;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: UByteArray.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class k implements Collection<j>, xh.a {
    public final byte[] a;

    /* JADX INFO: compiled from: UByteArray.kt */
    public static final class a implements Iterator<j>, xh.a {
        public final byte[] a;
        public int b;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public a(byte[] bArr) {
            wh.p.g(bArr, "array");
            this.a = bArr;
        }

        public byte a() {
            int i = this.b;
            byte[] bArr = this.a;
            if (i >= bArr.length) {
                throw new NoSuchElementException(String.valueOf(this.b));
            }
            this.b = i + 1;
            return j.b(bArr[i]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b < this.a.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ j next() {
            return j.a(a());
        }
    }

    public static final /* synthetic */ k e(byte[] bArr) {
        return new k(bArr);
    }

    public static byte[] g(byte[] bArr) {
        wh.p.g(bArr, "storage");
        return bArr;
    }

    public static boolean l(byte[] bArr, Object obj) {
        return (obj instanceof k) && wh.p.b(bArr, ((k) obj).u());
    }

    public static int o(byte[] bArr) {
        return bArr.length;
    }

    public static int p(byte[] bArr) {
        return Arrays.hashCode(bArr);
    }

    public static boolean q(byte[] bArr) {
        return bArr.length == 0;
    }

    public static String t(byte[] bArr) {
        return "UByteArray(storage=" + Arrays.toString(bArr) + ')';
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(j jVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends j> collection) {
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

    public final /* synthetic */ byte[] u() {
        return this.a;
    }

    public static byte[] f(int i) {
        return g(new byte[i]);
    }

    public static boolean j(byte[] bArr, Collection<j> collection) {
        wh.p.g(collection, "elements");
        if (!collection.isEmpty()) {
            for (Object obj : collection) {
                if (!((obj instanceof j) && jh.n.r(bArr, ((j) obj).f()))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final byte m(byte[] bArr, int i) {
        return j.b(bArr[i]);
    }

    public static Iterator<j> r(byte[] bArr) {
        return new a(bArr);
    }

    public static final void s(byte[] bArr, int i, byte b) {
        bArr[i] = b;
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof j) {
            return h(((j) obj).f());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<? extends Object> collection) {
        wh.p.g(collection, "elements");
        return j(this.a, collection);
    }

    public boolean h(byte b) {
        return i(this.a, b);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return q(this.a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<j> iterator() {
        return r(this.a);
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: n, reason: from bridge method before code generation */
    public int size() {
        return o(this.a);
    }

    public /* synthetic */ k(byte[] bArr) {
        this.a = bArr;
    }

    public static boolean i(byte[] bArr, byte b) {
        return jh.n.r(bArr, b);
    }
}
