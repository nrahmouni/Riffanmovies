package kotlinx.coroutines;

import hi.a2;
import hi.c1;
import hi.k2;
import hi.n;
import hi.q;
import hi.w0;
import ih.s;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import mi.i0;
import mi.j0;
import mi.r;
import wh.p;

/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class e extends f implements kotlinx.coroutines.d {
    public static final AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_queue");
    public static final AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_delayed");
    public static final AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(e.class, "_isCompleted");
    private volatile Object _delayed;
    private volatile int _isCompleted = 0;
    private volatile Object _queue;

    /* JADX INFO: compiled from: EventLoop.common.kt */
    public final class a extends c {
        public final n<s> c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(long j4, n<? super s> nVar) {
            super(j4);
            this.c = nVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.I(e.this, s.a);
        }

        @Override // kotlinx.coroutines.e.c
        public String toString() {
            return super.toString() + this.c;
        }
    }

    /* JADX INFO: compiled from: EventLoop.common.kt */
    public static final class b extends c {
        public final Runnable c;

        @Override // java.lang.Runnable
        public void run() {
            this.c.run();
        }

        @Override // kotlinx.coroutines.e.c
        public String toString() {
            return super.toString() + this.c;
        }

        public b(long j4, Runnable runnable) {
            super(j4);
            this.c = runnable;
        }
    }

    /* JADX INFO: compiled from: EventLoop.common.kt */
    public static abstract class c implements Runnable, Comparable<c>, w0, j0 {
        private volatile Object _heap;
        public long a;
        public int b = -1;

        public final void dispose() {
            synchronized (this) {
                Object obj = this._heap;
                if (obj == c1.b()) {
                    return;
                }
                d dVar = obj instanceof d ? (d) obj : null;
                if (dVar != null) {
                    dVar.g(this);
                }
                this._heap = c1.b();
                s sVar = s.a;
            }
        }

        public final int f(long j4, d dVar, e eVar) {
            synchronized (this) {
                if (this._heap == c1.b()) {
                    return 2;
                }
                synchronized (dVar) {
                    c cVar = (c) dVar.b();
                    if (eVar.d()) {
                        return 1;
                    }
                    if (cVar == null) {
                        dVar.c = j4;
                    } else {
                        long j5 = cVar.a;
                        if (j5 - j4 < 0) {
                            j4 = j5;
                        }
                        if (j4 - dVar.c > 0) {
                            dVar.c = j4;
                        }
                    }
                    long j6 = this.a;
                    long j8 = dVar.c;
                    if (j6 - j8 < 0) {
                        this.a = j8;
                    }
                    dVar.a(this);
                    return 0;
                }
            }
        }

        public void c(i0<?> i0Var) {
            if (!(this._heap != c1.b())) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            this._heap = i0Var;
        }

        public i0<?> d() {
            Object obj = this._heap;
            if (obj instanceof i0) {
                return (i0) obj;
            }
            return null;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public int compareTo(c cVar) {
            long j4 = this.a - cVar.a;
            if (j4 > 0) {
                return 1;
            }
            return j4 < 0 ? -1 : 0;
        }

        public final boolean g(long j4) {
            return j4 - this.a >= 0;
        }

        public int getIndex() {
            return this.b;
        }

        public void setIndex(int i) {
            this.b = i;
        }

        public String toString() {
            return "Delayed[nanos=" + this.a + ']';
        }

        public c(long j4) {
            this.a = j4;
        }
    }

    /* JADX INFO: compiled from: EventLoop.common.kt */
    public static final class d extends i0<c> {
        public long c;

        public d(long j4) {
            this.c = j4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean d() {
        return f.get(this) != 0;
    }

    public final void P() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (androidx.concurrent.futures.a.a(d, this, null, c1.a())) {
                    return;
                }
            } else if (obj instanceof r) {
                ((r) obj).d();
                return;
            } else {
                if (obj == c1.a()) {
                    return;
                }
                r rVar = new r(8, true);
                p.e(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                rVar.a((Runnable) obj);
                if (androidx.concurrent.futures.a.a(d, this, obj, rVar)) {
                    return;
                }
            }
        }
    }

    public final Runnable Q() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof r) {
                p.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
                r rVar = (r) obj;
                Object objJ = rVar.j();
                if (objJ != r.h) {
                    return (Runnable) objJ;
                }
                androidx.concurrent.futures.a.a(d, this, obj, rVar.i());
            } else {
                if (obj == c1.a()) {
                    return null;
                }
                if (androidx.concurrent.futures.a.a(d, this, obj, null)) {
                    p.e(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                    return (Runnable) obj;
                }
            }
        }
    }

    public final boolean S(Runnable runnable) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (d()) {
                return false;
            }
            if (obj == null) {
                if (androidx.concurrent.futures.a.a(d, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof r) {
                p.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
                r rVar = (r) obj;
                int iA = rVar.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    androidx.concurrent.futures.a.a(d, this, obj, rVar.i());
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (obj == c1.a()) {
                    return false;
                }
                r rVar2 = new r(8, true);
                p.e(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                rVar2.a((Runnable) obj);
                rVar2.a(runnable);
                if (androidx.concurrent.futures.a.a(d, this, obj, rVar2)) {
                    return true;
                }
            }
        }
    }

    public final void V() {
        d.set(this, null);
        e.set(this, null);
    }

    public final void Z(boolean z) {
        f.set(this, z ? 1 : 0);
    }

    public final boolean a0(c cVar) {
        d dVar = (d) e.get(this);
        return (dVar != null ? (c) dVar.e() : null) == cVar;
    }

    public void shutdown() {
        k2.a.c();
        Z(true);
        P();
        while (F() <= 0) {
        }
        U();
    }

    public long F() {
        j0 j0VarH;
        boolean zS;
        if (I()) {
            return 0L;
        }
        d dVar = (d) e.get(this);
        if (dVar != null && !dVar.d()) {
            hi.c.a();
            long jNanoTime = System.nanoTime();
            do {
                synchronized (dVar) {
                    j0 j0VarB = dVar.b();
                    j0VarH = null;
                    if (j0VarB != null) {
                        c cVar = (c) j0VarB;
                        if (cVar.g(jNanoTime)) {
                            zS = S(cVar);
                        } else {
                            zS = false;
                        }
                        if (zS) {
                            j0VarH = dVar.h(0);
                        }
                    }
                }
            } while (((c) j0VarH) != null);
        }
        Runnable runnableQ = Q();
        if (runnableQ != null) {
            runnableQ.run();
            return 0L;
        }
        return y();
    }

    public void R(Runnable runnable) {
        if (S(runnable)) {
            N();
        } else {
            kotlinx.coroutines.c.g.R(runnable);
        }
    }

    public boolean T() {
        if (!E()) {
            return false;
        }
        d dVar = (d) e.get(this);
        if (dVar != null && !dVar.d()) {
            return false;
        }
        Object obj = d.get(this);
        if (obj != null) {
            if (obj instanceof r) {
                return ((r) obj).g();
            }
            if (obj != c1.a()) {
                return false;
            }
        }
        return true;
    }

    public final void U() {
        c cVar;
        hi.c.a();
        long jNanoTime = System.nanoTime();
        while (true) {
            d dVar = (d) e.get(this);
            if (dVar != null && (cVar = (c) dVar.i()) != null) {
                M(jNanoTime, cVar);
            } else {
                return;
            }
        }
    }

    public final void W(long j4, c cVar) {
        int iX = X(j4, cVar);
        if (iX != 0) {
            if (iX != 1) {
                if (iX != 2) {
                    throw new IllegalStateException("unexpected result".toString());
                }
                return;
            } else {
                M(j4, cVar);
                return;
            }
        }
        if (a0(cVar)) {
            N();
        }
    }

    public final int X(long j4, c cVar) {
        if (d()) {
            return 1;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
        d dVar = (d) atomicReferenceFieldUpdater.get(this);
        if (dVar == null) {
            androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, null, new d(j4));
            Object obj = atomicReferenceFieldUpdater.get(this);
            p.d(obj);
            dVar = (d) obj;
        }
        return cVar.f(j4, dVar, this);
    }

    public final w0 Y(long j4, Runnable runnable) {
        long jC = c1.c(j4);
        if (jC < 4611686018427387903L) {
            hi.c.a();
            long jNanoTime = System.nanoTime();
            b bVar = new b(jC + jNanoTime, runnable);
            W(jNanoTime, bVar);
            return bVar;
        }
        return a2.a;
    }

    public final void dispatch(kotlin.coroutines.d dVar, Runnable runnable) {
        R(runnable);
    }

    public w0 o(long j4, Runnable runnable, kotlin.coroutines.d dVar) {
        return kotlinx.coroutines.d.a.a(this, j4, runnable, dVar);
    }

    public void p(long j4, n<? super s> nVar) {
        long jC = c1.c(j4);
        if (jC < 4611686018427387903L) {
            hi.c.a();
            long jNanoTime = System.nanoTime();
            a aVar = new a(jC + jNanoTime, nVar);
            W(jNanoTime, aVar);
            q.a(nVar, aVar);
        }
    }

    public long y() {
        c cVar;
        if (super.y() == 0) {
            return 0L;
        }
        Object obj = d.get(this);
        if (obj != null) {
            if (obj instanceof r) {
                if (!((r) obj).g()) {
                    return 0L;
                }
            } else {
                if (obj != c1.a()) {
                    return 0L;
                }
                return Long.MAX_VALUE;
            }
        }
        d dVar = (d) e.get(this);
        if (dVar == null || (cVar = (c) dVar.e()) == null) {
            return Long.MAX_VALUE;
        }
        long j4 = cVar.a;
        hi.c.a();
        return ci.i.c(j4 - System.nanoTime(), 0L);
    }
}
