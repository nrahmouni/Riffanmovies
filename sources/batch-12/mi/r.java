package mi;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: LockFreeTaskQueue.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class r<E> {
    public static final a e = new a(null);
    public static final AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(r.class, Object.class, "_next");
    public static final AtomicLongFieldUpdater g = AtomicLongFieldUpdater.newUpdater(r.class, "_state");
    public static final d0 h = new d0("REMOVE_FROZEN");
    private volatile Object _next;
    private volatile long _state;
    public final int a;
    public final boolean b;
    public final int c;
    public final AtomicReferenceArray d;

    /* JADX INFO: compiled from: LockFreeTaskQueue.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final int a(long j2) {
            return (j2 & 2305843009213693952L) != 0 ? 2 : 1;
        }

        public final long d(long j2, long j3) {
            return j2 & (~j3);
        }

        public final long b(long j2, int i) {
            return d(j2, 1073741823L) | (((long) i) << 0);
        }

        public final long c(long j2, int i) {
            return d(j2, 1152921503533105152L) | (((long) i) << 30);
        }
    }

    /* JADX INFO: compiled from: LockFreeTaskQueue.kt */
    public static final class b {
        public final int a;

        public b(int i) {
            this.a = i;
        }
    }

    public final int a(E e2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = g;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j2) != 0) {
                return e.a(j2);
            }
            int i = (int) ((1073741823 & j2) >> 0);
            int i2 = (int) ((1152921503533105152L & j2) >> 30);
            int i3 = this.c;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            if (!this.b && this.d.get(i2 & i3) != null) {
                int i4 = this.a;
                if (i4 < 1024 || ((i2 - i) & 1073741823) > (i4 >> 1)) {
                    return 1;
                }
            } else if (g.compareAndSet(this, j2, e.c(j2, (i2 + 1) & 1073741823))) {
                this.d.set(i2 & i3, e2);
                r<E> rVarE = this;
                while ((g.get(rVarE) & 1152921504606846976L) != 0 && (rVarE = rVarE.i().e(i2, e2)) != null) {
                }
                return 0;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final r<E> b(long j2) {
        r<E> rVar = new r<>(this.a * 2, this.b);
        int i = (int) ((1073741823 & j2) >> 0);
        int i2 = (int) ((1152921503533105152L & j2) >> 30);
        while (true) {
            int i3 = this.c;
            if ((i & i3) == (i2 & i3)) {
                g.set(rVar, e.d(j2, 1152921504606846976L));
                return rVar;
            }
            Object bVar = this.d.get(i3 & i);
            if (bVar == null) {
                bVar = new b(i);
            }
            rVar.d.set(rVar.c & i, bVar);
            i++;
        }
    }

    public final r<E> c(long j2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
        while (true) {
            r<E> rVar = (r) atomicReferenceFieldUpdater.get(this);
            if (rVar != null) {
                return rVar;
            }
            androidx.concurrent.futures.a.a(f, this, null, b(j2));
        }
    }

    public final boolean d() {
        long j2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = g;
        do {
            j2 = atomicLongFieldUpdater.get(this);
            if ((j2 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j2) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j2, j2 | 2305843009213693952L));
        return true;
    }

    public final r<E> e(int i, E e2) {
        Object obj = this.d.get(this.c & i);
        if (!(obj instanceof b) || ((b) obj).a != i) {
            return null;
        }
        this.d.set(i & this.c, e2);
        return this;
    }

    public final int f() {
        long j2 = g.get(this);
        return (((int) ((j2 & 1152921503533105152L) >> 30)) - ((int) ((1073741823 & j2) >> 0))) & 1073741823;
    }

    public final boolean g() {
        long j2 = g.get(this);
        return ((int) ((1073741823 & j2) >> 0)) == ((int) ((j2 & 1152921503533105152L) >> 30));
    }

    public final long h() {
        long j2;
        long j3;
        AtomicLongFieldUpdater atomicLongFieldUpdater = g;
        do {
            j2 = atomicLongFieldUpdater.get(this);
            if ((j2 & 1152921504606846976L) != 0) {
                return j2;
            }
            j3 = j2 | 1152921504606846976L;
        } while (!atomicLongFieldUpdater.compareAndSet(this, j2, j3));
        return j3;
    }

    public final Object j() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = g;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            if ((1152921504606846976L & j2) != 0) {
                return h;
            }
            int i = (int) ((1073741823 & j2) >> 0);
            int i2 = this.c;
            if ((((int) ((1152921503533105152L & j2) >> 30)) & i2) == (i & i2)) {
                return null;
            }
            Object obj = this.d.get(i2 & i);
            if (obj == null) {
                if (this.b) {
                    return null;
                }
            } else {
                if (obj instanceof b) {
                    return null;
                }
                int i3 = (i + 1) & 1073741823;
                if (g.compareAndSet(this, j2, e.b(j2, i3))) {
                    this.d.set(this.c & i, null);
                    return obj;
                }
                if (this.b) {
                    r<E> rVarK = this;
                    do {
                        rVarK = rVarK.k(i, i3);
                    } while (rVarK != null);
                    return obj;
                }
            }
        }
    }

    public final r<E> k(int i, int i2) {
        long j2;
        int i3;
        AtomicLongFieldUpdater atomicLongFieldUpdater = g;
        do {
            j2 = atomicLongFieldUpdater.get(this);
            i3 = (int) ((1073741823 & j2) >> 0);
            if ((1152921504606846976L & j2) != 0) {
                return i();
            }
        } while (!g.compareAndSet(this, j2, e.b(j2, i2)));
        this.d.set(this.c & i3, null);
        return null;
    }

    public r(int i, boolean z) {
        boolean z2;
        this.a = i;
        this.b = z;
        int i2 = i - 1;
        this.c = i2;
        this.d = new AtomicReferenceArray(i);
        if (i2 <= 1073741823) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if ((i & i2) == 0) {
                return;
            } else {
                throw new IllegalStateException("Check failed.".toString());
            }
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final r<E> i() {
        return c(h());
    }
}
