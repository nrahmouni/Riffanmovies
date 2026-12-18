package mi;

import java.lang.Comparable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import mi.j0;

/* JADX INFO: compiled from: ThreadSafeHeap.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class i0<T extends j0 & Comparable<? super T>> {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(i0.class, "_size");
    private volatile int _size;
    public T[] a;

    public final T e() {
        T t;
        synchronized (this) {
            t = (T) b();
        }
        return t;
    }

    public final boolean g(T t) {
        boolean z;
        synchronized (this) {
            if (t.d() == null) {
                z = false;
            } else {
                h(t.getIndex());
                z = true;
            }
        }
        return z;
    }

    public final T i() {
        T t;
        synchronized (this) {
            t = c() > 0 ? (T) h(0) : null;
        }
        return t;
    }

    public final T b() {
        T[] tArr = this.a;
        if (tArr != null) {
            return tArr[0];
        }
        return null;
    }

    public final int c() {
        return b.get(this);
    }

    public final T[] f() {
        T[] tArr = this.a;
        if (tArr == null) {
            T[] tArr2 = (T[]) new j0[4];
            this.a = tArr2;
            return tArr2;
        }
        if (c() < tArr.length) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, c() * 2);
        wh.p.f(objArrCopyOf, "copyOf(this, newSize)");
        T[] tArr3 = (T[]) ((j0[]) objArrCopyOf);
        this.a = tArr3;
        return tArr3;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003a */
    public final T h(int i) {
        T[] tArr = this.a;
        wh.p.d(tArr);
        j(c() - 1);
        if (i < c()) {
            m(i, c());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                T t = tArr[i];
                wh.p.d(t);
                T t2 = tArr[i2];
                wh.p.d(t2);
                if (((Comparable) t).compareTo(t2) < 0) {
                    m(i, i2);
                    l(i2);
                } else {
                    k(i);
                }
            } else {
                k(i);
            }
        }
        T t3 = tArr[c()];
        wh.p.d(t3);
        t3.c(null);
        t3.setIndex(-1);
        tArr[c()] = null;
        return t3;
    }

    public final void j(int i) {
        b.set(this, i);
    }

    public final void k(int i) {
        while (true) {
            int i2 = (i * 2) + 1;
            if (i2 >= c()) {
                return;
            }
            T[] tArr = this.a;
            wh.p.d(tArr);
            int i3 = i2 + 1;
            if (i3 < c()) {
                T t = tArr[i3];
                wh.p.d(t);
                T t2 = tArr[i2];
                wh.p.d(t2);
                if (((Comparable) t).compareTo(t2) < 0) {
                    i2 = i3;
                }
            }
            T t3 = tArr[i];
            wh.p.d(t3);
            T t4 = tArr[i2];
            wh.p.d(t4);
            if (((Comparable) t3).compareTo(t4) <= 0) {
                return;
            }
            m(i, i2);
            i = i2;
        }
    }

    public final void l(int i) {
        while (i > 0) {
            T[] tArr = this.a;
            wh.p.d(tArr);
            int i2 = (i - 1) / 2;
            T t = tArr[i2];
            wh.p.d(t);
            T t2 = tArr[i];
            wh.p.d(t2);
            if (((Comparable) t).compareTo(t2) <= 0) {
                return;
            }
            m(i, i2);
            i = i2;
        }
    }

    public final void m(int i, int i2) {
        T[] tArr = this.a;
        wh.p.d(tArr);
        T t = tArr[i2];
        wh.p.d(t);
        T t2 = tArr[i];
        wh.p.d(t2);
        tArr[i] = t;
        tArr[i2] = t2;
        t.setIndex(i);
        t2.setIndex(i2);
    }

    public final void a(T t) {
        t.c(this);
        j0[] j0VarArrF = f();
        int iC = c();
        j(iC + 1);
        j0VarArrF[iC] = t;
        t.setIndex(iC);
        l(iC);
    }

    public final boolean d() {
        if (c() == 0) {
            return true;
        }
        return false;
    }
}
