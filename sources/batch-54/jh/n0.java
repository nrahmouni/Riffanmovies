package jh;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: SlidingWindow.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class n0<T> extends d<T> implements RandomAccess {
    public final Object[] a;
    public final int b;
    public int c;
    public int d;

    /* JADX INFO: compiled from: SlidingWindow.kt */
    public static final class a extends c<T> {
        public int c;
        public int d;
        public final /* synthetic */ n0<T> e;

        public a(n0<T> n0Var) {
            this.e = n0Var;
            this.c = n0Var.size();
            this.d = n0Var.c;
        }

        public void a() {
            if (this.c == 0) {
                b();
                return;
            }
            d(this.e.a[this.d]);
            this.d = (this.d + 1) % this.e.b;
            this.c--;
        }
    }

    public n0(Object[] objArr, int i) {
        wh.p.g(objArr, "buffer");
        this.a = objArr;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("ring buffer filled size should not be negative but it is " + i).toString());
        }
        if (i <= objArr.length) {
            this.b = objArr.length;
            this.d = i;
            return;
        }
        throw new IllegalArgumentException(("ring buffer filled size: " + i + " cannot be larger than the buffer size: " + objArr.length).toString());
    }

    public final void m(int i) {
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("n shouldn't be negative but it is " + i).toString());
        }
        if (!(i <= size())) {
            throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = " + i + ", size = " + size()).toString());
        }
        if (i > 0) {
            int i2 = this.c;
            int i3 = (i2 + i) % this.b;
            if (i2 > i3) {
                l.l(this.a, null, i2, this.b);
                l.l(this.a, null, 0, i3);
            } else {
                l.l(this.a, null, i2, i3);
            }
            this.c = i3;
            this.d = size() - i;
        }
    }

    @Override // java.util.Collection, java.util.List
    public <T> T[] toArray(T[] tArr) {
        wh.p.g(tArr, "array");
        int length = tArr.length;
        Object[] objArr = tArr;
        if (length < size()) {
            Object[] objArr2 = (T[]) Arrays.copyOf(tArr, size());
            wh.p.f(objArr2, "copyOf(...)");
            objArr = objArr2;
        }
        int size = size();
        int i = 0;
        int i2 = 0;
        for (int i3 = this.c; i2 < size && i3 < this.b; i3++) {
            objArr[i2] = this.a[i3];
            i2++;
        }
        while (i2 < size) {
            objArr[i2] = this.a[i];
            i2++;
            i++;
        }
        return (T[]) r.c(size, objArr);
    }

    @Override // java.util.List
    public T get(int i) {
        d.Companion.b(i, size());
        return (T) this.a[(this.c + i) % this.b];
    }

    public int getSize() {
        return this.d;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<T> iterator() {
        return new a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final n0<T> j(int i) {
        Object[] array;
        int i2 = this.b;
        int iD = ci.i.d(i2 + (i2 >> 1) + 1, i);
        if (this.c == 0) {
            array = Arrays.copyOf(this.a, iD);
            wh.p.f(array, "copyOf(...)");
        } else {
            array = toArray(new Object[iD]);
        }
        return new n0<>(array, size());
    }

    public final void i(T t) {
        if (!l()) {
            this.a[(this.c + size()) % this.b] = t;
            this.d = size() + 1;
            return;
        }
        throw new IllegalStateException("ring buffer is full");
    }

    public final boolean l() {
        if (size() == this.b) {
            return true;
        }
        return false;
    }

    public n0(int i) {
        this(new Object[i], 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
