package wg;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import og.g;
import yg.j;

/* JADX INFO: compiled from: SpscLinkedArrayQueue.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class a<T> implements g<T> {
    public static final int i = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();
    public static final Object j = new Object();
    public int b;
    public long c;
    public final int d;
    public AtomicReferenceArray<Object> e;
    public final int f;
    public AtomicReferenceArray<Object> g;
    public final AtomicLong a = new AtomicLong();
    public final AtomicLong h = new AtomicLong();

    public static int b(int i2) {
        return i2;
    }

    public static int c(long j2, int i2) {
        return b(((int) j2) & i2);
    }

    public final void a(int i2) {
        this.b = Math.min(i2 / 4, i);
    }

    public final long d() {
        return this.h.get();
    }

    public final long e() {
        return this.a.get();
    }

    public final long f() {
        return this.h.get();
    }

    public final long i() {
        return this.a.get();
    }

    public final T j(AtomicReferenceArray<Object> atomicReferenceArray, long j2, int i2) {
        this.g = atomicReferenceArray;
        return (T) g(atomicReferenceArray, c(j2, i2));
    }

    public final T k(AtomicReferenceArray<Object> atomicReferenceArray, long j2, int i2) {
        this.g = atomicReferenceArray;
        int iC = c(j2, i2);
        T t = (T) g(atomicReferenceArray, iC);
        if (t != null) {
            q(atomicReferenceArray, iC, null);
            p(j2 + 1);
        }
        return t;
    }

    public boolean l(T t, T t2) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.e;
        long jI = i();
        int i2 = this.d;
        long j2 = 2 + jI;
        if (g(atomicReferenceArray, c(j2, i2)) == null) {
            int iC = c(jI, i2);
            q(atomicReferenceArray, iC + 1, t2);
            q(atomicReferenceArray, iC, t);
            s(j2);
            return true;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.e = atomicReferenceArray2;
        int iC2 = c(jI, i2);
        q(atomicReferenceArray2, iC2 + 1, t2);
        q(atomicReferenceArray2, iC2, t);
        r(atomicReferenceArray, atomicReferenceArray2);
        q(atomicReferenceArray, iC2, j);
        s(j2);
        return true;
    }

    public T m() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.g;
        long jD = d();
        int i2 = this.f;
        T t = (T) g(atomicReferenceArray, c(jD, i2));
        return t == j ? j(h(atomicReferenceArray, i2 + 1), jD, i2) : t;
    }

    public boolean offer(T t) {
        if (t == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray<Object> atomicReferenceArray = this.e;
        long jE = e();
        int i2 = this.d;
        int iC = c(jE, i2);
        if (jE < this.c) {
            return t(atomicReferenceArray, t, jE, iC);
        }
        long j2 = ((long) this.b) + jE;
        if (g(atomicReferenceArray, c(j2, i2)) == null) {
            this.c = j2 - 1;
            return t(atomicReferenceArray, t, jE, iC);
        }
        if (g(atomicReferenceArray, c(1 + jE, i2)) == null) {
            return t(atomicReferenceArray, t, jE, iC);
        }
        n(atomicReferenceArray, jE, iC, t, i2);
        return true;
    }

    public final void p(long j2) {
        this.h.lazySet(j2);
    }

    public T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.g;
        long jD = d();
        int i2 = this.f;
        int iC = c(jD, i2);
        T t = (T) g(atomicReferenceArray, iC);
        boolean z = t == j;
        if (t == null || z) {
            if (z) {
                return k(h(atomicReferenceArray, i2 + 1), jD, i2);
            }
            return null;
        }
        q(atomicReferenceArray, iC, null);
        p(jD + 1);
        return t;
    }

    public final void s(long j2) {
        this.a.lazySet(j2);
    }

    public a(int i2) {
        int iA = j.a(Math.max(8, i2));
        int i3 = iA - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(iA + 1);
        this.e = atomicReferenceArray;
        this.d = i3;
        a(iA);
        this.g = atomicReferenceArray;
        this.f = i3;
        this.c = i3 - 1;
        s(0L);
    }

    public static <E> Object g(AtomicReferenceArray<Object> atomicReferenceArray, int i2) {
        return atomicReferenceArray.get(i2);
    }

    public static void q(AtomicReferenceArray<Object> atomicReferenceArray, int i2, Object obj) {
        atomicReferenceArray.lazySet(i2, obj);
    }

    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    public final AtomicReferenceArray<Object> h(AtomicReferenceArray<Object> atomicReferenceArray, int i2) {
        int iB = b(i2);
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) g(atomicReferenceArray, iB);
        q(atomicReferenceArray, iB, null);
        return atomicReferenceArray2;
    }

    public boolean isEmpty() {
        if (i() == f()) {
            return true;
        }
        return false;
    }

    public final void n(AtomicReferenceArray<Object> atomicReferenceArray, long j2, int i2, T t, long j3) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.e = atomicReferenceArray2;
        this.c = (j3 + j2) - 1;
        q(atomicReferenceArray2, i2, t);
        r(atomicReferenceArray, atomicReferenceArray2);
        q(atomicReferenceArray, i2, j);
        s(j2 + 1);
    }

    public int o() {
        long jF = f();
        while (true) {
            long jI = i();
            long jF2 = f();
            if (jF == jF2) {
                return (int) (jI - jF2);
            }
            jF = jF2;
        }
    }

    public final void r(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        q(atomicReferenceArray, b(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    public final boolean t(AtomicReferenceArray<Object> atomicReferenceArray, T t, long j2, int i2) {
        q(atomicReferenceArray, i2, t);
        s(j2 + 1);
        return true;
    }
}
